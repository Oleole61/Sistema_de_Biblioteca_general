package VISTA;

import dao.*;
import modelo.*;

import java.time.LocalDate;
import java.util.List;

public class Proyecto_FINAL_DISEÑO {

    public static void main(String[] args) {
        // ============================================================================
        // 1. INICIALIZACIÓN DE DAOs
        // ============================================================================
        DAO_Rol daoRol = new DAO_Rol();
        DAO_Usuario daoUsuario = new DAO_Usuario();
        DAO_Categoria daoCategoria = new DAO_Categoria();
        DAO_Autor daoAutor = new DAO_Autor();
        DAO_Prestamo daoPrestamo = new DAO_Prestamo();
        DAO_Multa daoMulta = new DAO_Multa();

        System.out.println("=== INICIANDO REGISTRO DE DATOS NUEVOS (NUEVO TRÁFICO) ===");

        // ============================================================================
        // 2. BUSCAR O CREAR ROL
        // ============================================================================
        // Intentamos buscar el Rol con ID 1 (que se creó en la primera ejecución)
        Rol rolBD = daoRol.buscarporID(1);

        if (rolBD == null) {
            System.out.println("[INFO] Rol ID 1 no encontrado. Creando rol de contingencia...");
            rolBD = new Rol("Invitado");
            // Si tu daoRol tiene habilitado crearDato, descomenta la siguiente línea:
            // daoRol.crearDato(rolBD);
        } else {
            System.out.println("Rol asignado para el nuevo usuario: " + rolBD.getTipo_rol());
        }

        // ============================================================================
        // 3. CREAR UN NUEVO USUARIO (DATOS TOTALMENTE CAMBIADOS)
        // ============================================================================
        // Cambiamos "Fabricio Lopez" por "Valeria Mendoza" y usamos un teléfono diferente.
        // Usamos System.currentTimeMillis() en el email para garantizar que NUNCA se repita en la BD.
        String emailUnico = "valeria.mendoza" + System.currentTimeMillis() + "@gmail.com";
        
        Usuario nuevoUsuario = new Usuario(
                "Valeria",
                "Mendoza",
                22,
                "955123456", // Teléfono cambiado
                emailUnico,   // Email dinámico anti-errores UNIQUE
                rolBD
        );

        daoUsuario.crearDato(nuevoUsuario);
        System.out.println("[OK] NUEVO USUARIO CREADO: Valeria Mendoza (" + emailUnico + ")");

        // ============================================================================
        // 4. LISTAR USUARIOS PARA VERIFICAR
        // ============================================================================
        List<Usuario> usuarios = daoUsuario.listarDatos();
        System.out.println("\n===== LISTA ACTUALIZADA DE USUARIOS =====");
        for (Usuario u : usuarios) {
            System.out.println("---------------------");
            System.out.println("ID: " + u.getId_usuario());
            System.out.println("Nombre Completo: " + u.getNombre() + " " + u.getApellido());
            System.out.println("Email: " + u.getEmail());
            System.out.println("Rol: " + (u.getRol() != null ? u.getRol().getTipo_rol() : "Sin Rol"));
        }

        // ============================================================================
        // 5. CREAR NUEVA CATEGORÍA (DATO CAMBIADO)
        // ============================================================================
        // Cambiado de "Programacion" a "Base de Datos"
        Categoria nuevaCategoria = new Categoria("Base de Datos");
        daoCategoria.crearDato(nuevaCategoria);
        System.out.println("\n[OK] NUEVA CATEGORÍA CREADA: Base de Datos");

        // ============================================================================
        // 6. CREAR NUEVO AUTOR (DATO CAMBIADO)
        // ============================================================================
        // Cambiado de "Robert Martin" a "Thomas Connolly"
        Autor nuevoAutor = new Autor(
                "Thomas",
                "Connolly",
                "Reino Unido"
        );
        daoAutor.crearDato(nuevoAutor);
        System.out.println("[OK] NUEVO AUTOR CREADO: Thomas Connolly");

        // ============================================================================
        // 7. CREAR NUEVO PRÉSTAMO
        // ============================================================================
        // Recuperamos la lista de usuarios para asociar el préstamo al último usuario que acabamos de crear
        List<Usuario> listaUsuariosBD = daoUsuario.listarDatos();
        Usuario ultimoUsuarioBD = listaUsuariosBD.get(listaUsuariosBD.size() - 1);

        // Creamos un préstamo que inicia hoy y vence en 14 días (datos de tiempo cambiados)
        Prestamo nuevoPrestamo = new Prestamo(
                LocalDate.now(),
                LocalDate.now().plusDays(14), // Cambiado a 14 días de límite
                null,
                ultimoUsuarioBD
        );

        daoPrestamo.crearDato(nuevoPrestamo);
        System.out.println("[OK] NUEVO PRÉSTAMO REGISTRADO para: " + ultimoUsuarioBD.getNombre());

        // ============================================================================
        // 8. LISTAR PRÉSTAMOS
        // ============================================================================
        List<Prestamo> prestamos = daoPrestamo.listarDatos();
        System.out.println("\n===== LISTA ACTUALIZADA DE PRÉSTAMOS =====");
        for (Prestamo p : prestamos) {
            System.out.println("---------------------");
            System.out.println("ID PRESTAMO: " + p.getId_prestamos());
            System.out.println("Usuario Asociado: " + p.getUsuario().getNombre());
            System.out.println("Fecha Límite de Entrega: " + p.getFecha_limite());
        }

        // ============================================================================
        // 9. CREAR NUEVA MULTA (DATO CAMBIADO)
        // ============================================================================
        // Recuperamos el último préstamo registrado para aplicarle la multa
        List<Prestamo> listaPrestamosBD = daoPrestamo.listarDatos();
        Prestamo ultimoPrestamoBD = listaPrestamosBD.get(listaPrestamosBD.size() - 1);

        // Cambiado el monto a 25.00 y el detalle a "Daño físico en portada"
        Multa nuevaMulta = new Multa(
                25.00,
                "Daño físico en portada",
                false, // Estado de pago: Pendiente
                null,
                ultimoPrestamoBD
        );

        daoMulta.crearDato(nuevaMulta);
        System.out.println("\n[OK] NUEVA MULTA GENERADA");

        // ============================================================================
        // 10. LISTAR MULTAS
        // ============================================================================
        List<Multa> multas = daoMulta.listarDatos();
        System.out.println("\n===== LISTA ACTUALIZADA DE MULTAS =====");
        for (Multa m : multas) {
            System.out.println("---------------------");
            System.out.println("ID MULTA: " + m.getId_multa());
            System.out.println("Monto: S/. " + m.getMonto());
            System.out.println("Motivo: " + m.getDetalle_multa());
            System.out.println("¿Está pagada?: " + (m.getEstado_pago() ? "Sí" : "No"));
            System.out.println("A nombre de: " + m.getPrestamo().getUsuario().getNombre() + " " + m.getPrestamo().getUsuario().getApellido());
        }

        System.out.println("\n=== TODO EL NUEVO FLUJO SE EJECUTÓ CORRECTAMENTE SIN ERRORES ===");
    }
}