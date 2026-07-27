package Servicios;

import dao.DAO_Libro;
import dao.DAO_LibroAutor;
import dao.DAO_Autor;
import dao.DAO_Categoria;
import modelo.Libro;
import modelo.Autor;
import modelo.Categoria;
import modelo.LibroAutor;

import java.util.ArrayList;
import java.util.List;

/**
 * @author fabri
 */
public class LibroServicio {
    private DAO_LibroAutor libroComdao = new DAO_LibroAutor();
    private DAO_Libro libroDao = new DAO_Libro();
    private DAO_Autor autorDao = new DAO_Autor();
    private DAO_Categoria categoriaDao = new DAO_Categoria();
    
   
    public List<Categoria> obtenerCategorias() {
        return categoriaDao.listarDatos();
    }
    
    public List<LibroAutor> obtenerLibroActivos(){
        List<LibroAutor> listaCompleta = libroComdao.listarDatos();
        List<LibroAutor> listaFiltrada = new ArrayList<>();
        for (LibroAutor libro : listaCompleta) {
            if (libro.getLibro().isActivo()) {
                listaFiltrada.add(libro);
            }
        }
        return listaFiltrada;
    }
    
    public void eliminarLibro(int idLibro) throws Exception {
        libroDao.eliminarDato(idLibro);
    }
    
    public void actualizarLibroConAutor(int idLibro, String isbn, String titulo, int cantidad, Categoria categoria,
                                        String nombreAutor, String apellidoAutor, String paisAutor) throws Exception {
    

        if (titulo == null || titulo.trim().isEmpty() ||
            isbn == null || isbn.trim().isEmpty() ||
            nombreAutor == null || nombreAutor.trim().isEmpty() ||
            apellidoAutor == null || apellidoAutor.trim().isEmpty() ||
            paisAutor == null || paisAutor.trim().isEmpty()) {
            throw new Exception("Ningún campo puede quedar vacío al editar.");
        }

        if (categoria == null) {
            throw new Exception("Debe seleccionar una categoría válida.");
        }

        if (cantidad < 0) {
            throw new Exception("La cantidad disponible no puede ser negativa.");
        }

      
        // 1. Actualizar los datos propios del libro
        Libro l = new Libro(idLibro, isbn, titulo, cantidad, true, categoria);
        libroDao.actualizarDato(l);

       
        // 2. Manejo seguro del Autor para evitar mutaciones accidentales
        Autor a = new Autor(nombreAutor, apellidoAutor, paisAutor, true);
        int autorId = 0;
        
        // Si el autor editado/nuevo no existe en la BD, lo registramos primero
        if (!autorDao.verificadorExistencia(nombreAutor, apellidoAutor)) {
            autorDao.crearDato(a);
        }
        
        // Recuperamos el ID del autor existente o recién creado
        autorId = autorDao.buscarID(a);
        a.setId_autor(autorId);

        
        // 3. MODIFICADO: Actualizar la relación en la tabla intermedia con el id_detalle correcto
        LibroAutor LA = new LibroAutor(l, a);
        
        // Buscamos el id_detalle actual que tiene asignado este libro en la BD
        int idDetalleExistente = libroComdao.buscarIdDetallePorLibro(idLibro);
        LA.setId_detalle(idDetalleExistente); // <-- Esto soluciona el problema del WHERE id_detalle = 0
        
        // Guardamos los cambios de la relación
        libroComdao.actualizarDato(LA);
    }

   
    public void registrarLibroConAutor(String titulo, String isbn, Categoria categoriaSeleccionada, 
                                       String nombreAutor, String apellidoAutor, String paisAutor, 
                                       int cantidad) throws Exception {
        

        if (titulo == null || titulo.trim().isEmpty() ||
            isbn == null || isbn.trim().isEmpty() ||
            nombreAutor == null || nombreAutor.trim().isEmpty() ||
            apellidoAutor == null || apellidoAutor.trim().isEmpty() ||
            paisAutor == null || paisAutor.trim().isEmpty()) {
            throw new Exception("Todos los campos de texto son obligatorios.");
        }

        if (categoriaSeleccionada == null) {
            throw new Exception("Debe seleccionar una categoría válida.");
        }

        if (cantidad < 0) {
            throw new Exception("La cantidad disponible no puede ser negativa.");
        }

        Categoria c = new Categoria(categoriaSeleccionada.getId_categoria(), categoriaSeleccionada.getNombre_categoria(), true);
        
        Libro l = new Libro(isbn, titulo, cantidad, true, c);
        libroDao.crearDato(l);
        int libroId = libroDao.buscarID(isbn);
        l.setId_libros(libroId);

        Autor a = new Autor(nombreAutor, apellidoAutor, paisAutor, true);
        int autorId = 0;
        if (!autorDao.verificadorExistencia(nombreAutor, apellidoAutor)) {
            autorDao.crearDato(a);
        }
        
        autorId = autorDao.buscarID(a);
        a.setId_autor(autorId);

        LibroAutor LA = new LibroAutor(l, a);
        libroComdao.crearDato(LA);
    }

    // =========================================================================
    // NUEVOS MÉTODOS PARA BÚSQUEDA RECURSIVA (INTEGRADOS CON MVC)
    // =========================================================================

    /**
     * Punto de entrada público que será llamado por el LibroControlador.
     * Si la búsqueda está vacía, devuelve todos los libros activos.
     */
    public List<LibroAutor> buscarLibrosPorTitulo(String busqueda) {
        // Obtenemos solo los libros activos para buscar sobre registros vigentes
        List<LibroAutor> listaActivos = obtenerLibroActivos();
        List<LibroAutor> resultados = new ArrayList<>();
        
        if (busqueda == null || busqueda.trim().isEmpty()) {
            return listaActivos; // Retorna todo si no hay palabra clave escrita
        }
        
        // Ejecutamos la recursividad usando el acumulador "resultados"
        ejecutarBusquedaRecursiva(listaActivos, busqueda.trim().toLowerCase(), 0, resultados);
        return resultados;
    }

    /**
     * Algoritmo recursivo de filtrado (mantiene tu lógica original pero adaptada a Listas)
     */
    private void ejecutarBusquedaRecursiva(List<LibroAutor> listaOriginal, String busqueda, int index, List<LibroAutor> acumulador) {
        // Caso Base: Detener cuando recorremos toda la lista
        if (index >= listaOriginal.size()) {
            return;
        }

        LibroAutor la = listaOriginal.get(index);
        String tituloLibro = la.getLibro().getTitulo().toLowerCase();

        // Evaluamos la coincidencia
        if (tituloLibro.contains(busqueda)) {
            acumulador.add(la);
        }

        // Paso Recursivo: Evaluar el siguiente elemento de la lista
        ejecutarBusquedaRecursiva(listaOriginal, busqueda, index + 1, acumulador);
    }
}