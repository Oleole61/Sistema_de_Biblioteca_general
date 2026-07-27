package Servicios;

import Estructura.PilaDevoluciones;
import dao.DAO_DetallePrestamo;
import dao.DAO_Estudiante; 
import dao.DAO_Usuario;
import dao.DAO_Prestamo;
import dao.DAO_Libro;
import dao.DAO_Multa;
import modelo.DetallePrestamo;
import modelo.Prestamo;
import modelo.Usuario;
import modelo.Libro;
import modelo.Multa;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class PrestamoServicio {
    private DAO_DetallePrestamo prestamoDao = new DAO_DetallePrestamo();
    private DAO_Estudiante estudianteDao = new DAO_Estudiante(); 
    private DAO_Usuario usuarioDao = new DAO_Usuario();
    private DAO_Prestamo cabeceraPrestamoDao = new DAO_Prestamo();
    private DAO_Libro libroDao = new DAO_Libro();
    private DAO_Multa multaDao = new DAO_Multa();
    
    // Instanciamos la estructura personalizada dinámicamente
    private PilaDevoluciones pilaDevoluciones = new PilaDevoluciones();
    
    public List<DetallePrestamo> obtenerPrestamosActivos(){
        List<DetallePrestamo> listaCompleta = prestamoDao.listarDatos();
        List<DetallePrestamo> listaFiltrada = new ArrayList<>();
        
        for (DetallePrestamo DP : listaCompleta) {
            if (DP.getPrestamo().isActivo()) {
                listaFiltrada.add(DP);
            }
        }
        return listaFiltrada;
    }

    public void registrarPrestamo(String codigo, String nombre, int edad, String isbn, String titulo) throws Exception {
        if (codigo == null || codigo.trim().isEmpty() ||
            nombre == null || nombre.trim().isEmpty() ||
            isbn == null || isbn.trim().isEmpty() ||
            titulo == null || titulo.trim().isEmpty()) {
            throw new Exception("Todos los campos requeridos para el préstamo deben estar llenos.");
        }

        if (edad < 13) {
            throw new Exception("El usuario debe tener al menos 13 años para realizar un préstamo.");
        }

        int idUser = estudianteDao.buscaridUserporCodigo(codigo);
        if (idUser <= 0) {
            throw new Exception("No se encontró ningún estudiante asociado al código: " + codigo);
        }
        
        // REGLA DE NEGOCIO OPTIMIZADA: Comprobación directa en BD de multas sin pagar
        if (multaDao.tieneMultasPendientes(idUser)) {
            throw new Exception("El usuario tiene multas pendientes de pago. Debe cancelarlas antes de solicitar un nuevo préstamo.");
        }
        
        Usuario usuario = usuarioDao.buscarporID(idUser);
        if (usuario == null) {
            throw new Exception("No se pudo recuperar la información del usuario de base de datos.");
        }

        int idLibro = libroDao.buscarID(isbn);
        if (idLibro <= 0) {
            throw new Exception("No se encontró ningún libro con el ISBN provisto: " + isbn);
        }
        
        Libro libro = libroDao.buscarporID(idLibro);
        if (libro == null) {
            throw new Exception("No se pudo cargar la información física del libro.");
        }
        
        if (libro.getCantidad_disponible() <= 0) {
            throw new Exception("El libro '" + libro.getTitulo() + "' no tiene copias disponibles para préstamo.");
        }

        int numeroDias = 8;
        LocalDate fechaInicio = LocalDate.now();
        LocalDate fechaLimite = fechaInicio.plusDays(numeroDias);
        
        Prestamo prestamo = new Prestamo(fechaInicio, fechaLimite, null, true, usuario);
        cabeceraPrestamoDao.crearDato(prestamo);

        int idPrestamo = cabeceraPrestamoDao.obtenerUltimoIdPrestamo();
        prestamo.setId_prestamos(idPrestamo);

        DetallePrestamo detalle = new DetallePrestamo(libro, prestamo);
        prestamoDao.crearDato(detalle);
    }
    
    public boolean devolverPrestamo(int idPrestamo, LocalDate fechaLimite) throws Exception {
        LocalDate hoy = LocalDate.now();
        boolean seGeneromulta = false;

        // 1. Buscamos el objeto Libro real asociado a este préstamo antes de eliminarlo/desactivarlo
        Libro libroDevuelto = obtenerLibroPorIdPrestamo(idPrestamo);

        // 2. Verificar si la entrega es tardía (Monto Acumulativo)
        if (hoy.isAfter(fechaLimite)) {
            // Calculamos los días exactos que han pasado de la fecha límite
            long diasRetraso = ChronoUnit.DAYS.between(fechaLimite, hoy);
            
            double tasaPorDia = 5.00; // Puedes cambiar el 5.00 por el costo diario que prefieras
            double montoMulta = diasRetraso * tasaPorDia;
            
            // Creamos la referencia del préstamo temporal
            Prestamo prestamoRef = new Prestamo();
            prestamoRef.setId_prestamos(idPrestamo);
            
            String detalleMulta = "Retraso de " + diasRetraso + " días (" + tasaPorDia + " por día)";
            
            // Creamos la multa con el valor total acumulado hasta hoy
            Multa nuevaMulta = new Multa(montoMulta, detalleMulta, false, hoy, prestamoRef);
            multaDao.crearDato(nuevaMulta);
            
            seGeneromulta = true;
        }

        // 3. Procesar la devolución (eliminar/desactivar el préstamo de la BD)
        cabeceraPrestamoDao.eliminarDato(idPrestamo);
        
        // 4. ¡Apilamos de forma segura el libro en nuestra estructura dinámica!
        if (libroDevuelto != null) {
            pilaDevoluciones.apilar(libroDevuelto);
        }
        
        return seGeneromulta; // Retornamos si se generó multa para avisar al controlador
    }

    /**
     * Verificador (Peek): Permite al controlador inspeccionar qué libro está en la cima de la pila sin sacarlo.
     */
    public Libro obtenerUltimaDevolucion() {
        return pilaDevoluciones.verTope();
    }

    /**
     * Método auxiliar interno que busca entre los detalles activos de la BD 
     * para ubicar el objeto Libro exacto correspondiente al id_prestamo.
     */
    private Libro obtenerLibroPorIdPrestamo(int idPrestamo) {
        List<DetallePrestamo> todosLosDetalles = prestamoDao.listarDatos();
        for (DetallePrestamo dp : todosLosDetalles) {
            if (dp.getPrestamo() != null && dp.getPrestamo().getId_prestamos() == idPrestamo) {
                return dp.getLibro();
            }
        }
        return null;
    }
}