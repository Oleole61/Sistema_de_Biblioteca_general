package dao;

import conexion.CONEXIONPG;
import modelo.Autor;
import modelo.LibroAutor;
import modelo.Libro;
import modelo.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class DAO_LibroAutor implements Crud_Generico<LibroAutor>{

    private Connection conexion;

    public DAO_LibroAutor() {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }

    @Override
    public void crearDato(LibroAutor obj) {

        String sql = """
                     INSERT INTO LIBROS_AUTORES(id_libro,id_autor)
                     VALUES(?,?)
                     """;

        try(PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setInt(1, obj.getLibro().getId_libros());
            ps.setInt(2, obj.getAutor().getId_autor());

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void actualizarDato(LibroAutor obj) {

        String sql = """
                     UPDATE LIBROS_AUTORES
                     SET id_libro = ?, id_autor = ?
                     WHERE id_detalle = ?
                     """;

        try(PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setInt(1, obj.getLibro().getId_libros());
            ps.setInt(2, obj.getAutor().getId_autor());
            ps.setInt(3, obj.getId_detalle());

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarDato(int id) {

        String sql = "DELETE FROM LIBROS_AUTORES WHERE id_detalle = ?";

        try(PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setInt(1, id);

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<LibroAutor> listarDatos() {

        List<LibroAutor> lista = new LinkedList<>();

        String sql = """
                     SELECT
                     LA.id_detalle,

                     L.id_libro,
                     L.ISBN,
                     L.titulo,
                     L.cantidad_disponible,
                     L.activo AS Lactivo,

                     C.id_categoria,
                     C.nombre_categoria,
                     C.activo AS Cactivo,

                     A.id_autor,
                     A.nombre,
                     A.apellido,
                     A.pais,
                     A.activo AS Aactivo

                     FROM LIBROS_AUTORES LA

                     INNER JOIN LIBROS L
                     ON LA.id_libro = L.id_libro

                     INNER JOIN CATEGORIAS C
                     ON L.id_categoria = C.id_categoria

                     INNER JOIN AUTORES A
                     ON LA.id_autor = A.id_autor
                     """;

        try(Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){

                Categoria c = new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria"),
                        rs.getBoolean("Cactivo")
                );

                Libro l = new Libro(
                        rs.getInt("id_libro"),
                        rs.getString("ISBN"),
                        rs.getString("titulo"),
                        rs.getInt("cantidad_disponible"),
                        rs.getBoolean("Lactivo"),
                        c
                );

                Autor a = new Autor(
                        rs.getInt("id_autor"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("pais"),
                        rs.getBoolean("Aactivo")
                );

                LibroAutor la = new LibroAutor(
                        rs.getInt("id_detalle"),
                        l,
                        a
                );

                lista.add(la);
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public LibroAutor buscarporID(int id) {

        LibroAutor la = null;

        String sql = """
                     SELECT
                     LA.id_detalle,

                     L.id_libro,
                     L.ISBN,
                     L.titulo,
                     L.cantidad_disponible,
                     L.activo AS Lactivo,

                     C.id_categoria,
                     C.nombre_categoria,
                     C.activo AS Cactivo,

                     A.id_autor,
                     A.nombre,
                     A.apellido,
                     A.pais,
                     A.activo AS Aactivo

                     FROM LIBROS_AUTORES LA

                     INNER JOIN LIBROS L
                     ON LA.id_libro = L.id_libro

                     INNER JOIN CATEGORIAS C
                     ON L.id_categoria = C.id_categoria

                     INNER JOIN AUTORES A
                     ON LA.id_autor = A.id_autor

                     WHERE LA.id_detalle = ?
                     """;

        try(PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Categoria c = new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria"),
                        rs.getBoolean("Cactivo")
                );

                Libro l = new Libro(
                        rs.getInt("id_libro"),
                        rs.getString("ISBN"),
                        rs.getString("titulo"),
                        rs.getInt("cantidad_disponible"),
                        rs.getBoolean("Lactivo"),
                        c
                );

                Autor a = new Autor(
                        rs.getInt("id_autor"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("pais"),
                        rs.getBoolean("Aactivo")
                );

                la = new LibroAutor(
                        rs.getInt("id_detalle"),
                        l,
                        a
                );
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return la;
    }
    
    public int  buscarID(Libro l, Autor a) {

        int id = 0;

        String sql = """
                     SELECT
                     id_detalle
                     FROM LIBROS_AUTORES
                     WHERE id_libro = ? and id_autor = ?
                     """;

        try(PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setInt(1, l.getId_libros());
            ps.setInt(2, a.getId_autor());

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                id =  rs.getInt("id_detalle");

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return id;
    }
    
    
}