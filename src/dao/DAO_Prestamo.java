/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.CONEXIONPG;
import modelo.Prestamo;
import modelo.Rol;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author fabri
 */
public class DAO_Prestamo implements Crud_Generico<Prestamo>{
    private Connection conexion;

    public DAO_Prestamo() {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }
    

    @Override
    public void crearDato(Prestamo obj) {
         String sql ="INSERT INTO PRESTAMOS (id_usuario,fecha_limite,fecha_regreso,activo) VALUES(?,?,?,?)";
         int idGenerado=0;
        try (PreparedStatement ps = conexion.prepareStatement(sql))
        {
            ps.setInt(1, obj.getUsuario().getId_usuario());
            ps.setDate(2,Date.valueOf(obj.getFecha_limite()));
            
            if(obj.getFecha_regreso() != null){
              ps.setDate(3, Date.valueOf(obj.getFecha_regreso()));
            }else{
              ps.setNull(3, java.sql.Types.DATE);
            }
            ps.setBoolean(4,obj.isActivo());
            
            ps.executeUpdate();
            
           
        }catch(SQLException e){
                e.printStackTrace();
       }
    }
    

    @Override
    public void actualizarDato(Prestamo obj) {
      
        
        String sql="""
                   UPDATE PRESTAMOS SET fecha_regreso = ? 
                   WHERE id_prestamo = ?
                   """;
        
        try(PreparedStatement ps= conexion.prepareStatement(sql)) {
            
            if(obj.getFecha_regreso() != null){
               ps.setDate(1, Date.valueOf(obj.getFecha_regreso()));
            }else{
               ps.setNull(1, java.sql.Types.DATE);
            }
            
            ps.setInt(2,obj.getId_prestamos());
            
            ps.executeUpdate();
           
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarDato(int id) {
        String sql= """
                   UPDATE PRESTAMOS SET activo = FALSE 
                   WHERE id_prestamo = ?
                   """;
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Prestamo> listarDatos() {
        List<Prestamo> lista = new LinkedList<>();
        String sql =  """
                       SELECT 
                       R.id_rol,
                       R.tipo_rol, 
                       U.id_usuario,
                       U.nombre,
                       U.apellido,
                       U.edad,
                       U.telefono,
                       U.email,
                       U.clave,
                       U.activo AS Uactivo,
                       P.id_prestamo,
                       P.fecha_inicio,
                       P.fecha_limite,
                       P.fecha_regreso,
                       P.activo AS Pactivo
                       FROM PRESTAMOS P
                       INNER JOIN USUARIOS U ON P.id_usuario = U.id_usuario
                       INNER JOIN ROLES R ON U.id_rol = R.id_rol
                       """;
        
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)){       
             
            while (rs.next()){
                Rol r = new Rol(rs.getInt("id_rol"),
                        rs.getString("tipo_rol"));
                Usuario u = new Usuario(
                        rs.getInt("id_usuario"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getInt("edad"), 
                        rs.getString("telefono"), 
                        rs.getString("email"),
                        rs.getString("clave"),
                        rs.getBoolean("Uactivo"),
                        r);
                
                LocalDate fechaRegreso = null;
                
                if(rs.getDate("fecha_regreso") != null){
                   fechaRegreso = rs.getDate("fecha_regreso").toLocalDate();
                }
                
                Prestamo p = new Prestamo(rs.getInt("id_prestamo"),
                         rs.getDate("fecha_inicio").toLocalDate(),
                        rs.getDate("fecha_limite").toLocalDate(),
                        fechaRegreso,rs.getBoolean("Pactivo"),
                        u);
                        
              
            lista.add(p);
        }
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }
    

    @Override
    public Prestamo buscarporID(int id) {
     
         Prestamo p = null;
         String sql =  """
                       SELECT 
                       R.id_rol,
                       R.tipo_rol, 
                       U.id_usuario,
                       U.nombre,
                       U.apellido,
                       U.edad,
                       U.telefono,
                       U.email,
                       U.clave ,
                       U.activo AS Uactivo,
                       P.id_prestamo,
                       P.fecha_inicio,
                       P.fecha_limite,
                       P.fecha_regreso,
                       P.activo AS Pactivo
                       FROM PRESTAMOS P
                       INNER JOIN USUARIOS U ON P.id_usuario = U.id_usuario
                       INNER JOIN ROLES R ON U.id_rol = R.id_rol
                       WHERE P.id_prestamo = ?
                       """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                Rol r = new Rol(rs.getInt("id_rol"),
                        rs.getString("tipo_rol"));
                Usuario u = new Usuario(
                        rs.getInt("id_usuario"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getInt("edad"), 
                        rs.getString("telefono"), 
                        rs.getString("email"),
                        rs.getString("clave"),
                        rs.getBoolean("Uactivo"),
                        r);
                LocalDate fechaRegreso = null;
                
                if(rs.getDate("fecha_regreso") != null){
                   fechaRegreso = rs.getDate("fecha_regreso").toLocalDate();
                }
                
                 p = new Prestamo(rs.getInt("id_prestamo"),
                         rs.getDate("fecha_inicio").toLocalDate(),
                        rs.getDate("fecha_limite").toLocalDate(),
                        fechaRegreso,rs.getBoolean("Pactivo") ,
                        u);
                        
            }  
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
    
    public int obtenerUltimoIdPrestamo() {
    String sql = "SELECT currval(pg_get_serial_sequence('prestamos', 'id_prestamo'))";
    try (Statement st = conexion.createStatement();
         ResultSet rs = st.executeQuery(sql)) {
        if (rs.next()) {
            return rs.getInt(1);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0;
    }

    
}
