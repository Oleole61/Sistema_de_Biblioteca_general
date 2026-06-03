package dao;

import modelo.DetallePrestamo;
import conexion.CONEXIONPG;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

        List<DetallePrestamo> lista = new ArrayList<>();

        return lista;
    }

    @Override
    public DetallePrestamo buscarporID(int id) {

        return null;
    }
}