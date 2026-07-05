package dao;

import modelo.DetallePrestamo;
import conexion.CONEXIONPG;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import modelo.*;
import java.time.LocalDate;

public class DAO_DetallePrestamo implements Crud_Generico<DetallePrestamo>{

    private Connection conexion;

    public DAO_DetallePrestamo() {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }

    @Override
    public void crearDato(DetallePrestamo obj) {

        String sql = """
                     INSERT INTO DETALLE_PRESTAMO(id_libro,id_prestamo)
                     VALUES(?,?)
                     """;

        try(PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setInt(1, obj.getLibro().getId_libros());
            ps.setInt(2, obj.getPrestamo().getId_prestamos());

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void actualizarDato(DetallePrestamo obj) {

        String sql = """
                     UPDATE DETALLE_PRESTAMO
                     SET id_libro = ?, id_prestamo = ?
                     WHERE id_detapres = ?
                     """;

        try(PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setInt(1, obj.getLibro().getId_libros());
            ps.setInt(2, obj.getPrestamo().getId_prestamos());
            ps.setInt(3, obj.getId_detapres());

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarDato(int id) {

        String sql = """
                     DELETE FROM DETALLE_PRESTAMO
                     WHERE id_detapres = ?
                     """;

        try(PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setInt(1, id);

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<DetallePrestamo> listarDatos() {
        List<DetallePrestamo> lista = new LinkedList<>();

    // Usamos LEFT JOIN en Autores para que el préstamo aparezca 
    // aunque el libro no tenga un autor registrado.
    String sql = """
                 SELECT 
                     DP.id_detapres,
                     P.id_prestamo, P.fecha_inicio, P.fecha_limite,P.activo as Pactivo,
                     U.id_usuario, U.nombre AS nombre_usuario,
                     L.id_libro, L.titulo, L.ISBN,
                     C.id_categoria, C.nombre_categoria
                 FROM DETALLE_PRESTAMO DP
                 INNER JOIN PRESTAMOS P ON DP.id_prestamo = P.id_prestamo
                 INNER JOIN USUARIOS U ON P.id_usuario = U.id_usuario
                 INNER JOIN LIBROS L ON DP.id_libro = L.id_libro
                 INNER JOIN CATEGORIAS C ON L.id_categoria = C.id_categoria
                 """;

    try (Statement st = conexion.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            // Reconstrucción de objetos (Ajusta según tus constructores)
            Usuario u = new Usuario(); // O busca cómo obtenerlo del ResultSet
            u.setId_usuario(rs.getInt("id_usuario"));
            u.setNombre(rs.getString("nombre_usuario"));

            Categoria c = new Categoria(rs.getInt("id_categoria"), rs.getString("nombre_categoria"), true);
            
            Libro l = new Libro(); 
            l.setId_libros(rs.getInt("id_libro"));
            l.setTitulo(rs.getString("titulo"));
            l.setCategoria(c);

            Prestamo p = new Prestamo();
            p.setId_prestamos(rs.getInt("id_prestamo"));
            p.setActivo(rs.getBoolean("Pactivo"));
            java.sql.Date fechaSql = rs.getDate("fecha_limite");
            if (fechaSql != null) {
                LocalDate fechaLimite = fechaSql.toLocalDate();
                // Ahora puedes usar 'fechaLimite' en tu objeto Prestamo
                p.setFecha_limite(fechaLimite);
            }
            
            p.setUsuario(u);

            DetallePrestamo dp = new DetallePrestamo(
                rs.getInt("id_detapres"),
                l,
                p
            );

            lista.add(dp);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
    }

    @Override
    public DetallePrestamo buscarporID(int id) {

        return null;
    }
}