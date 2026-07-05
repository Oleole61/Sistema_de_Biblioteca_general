/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.CONEXIONPG;
import modelo.Estudiante;
import modelo.Rol;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author fabri
 */
public class DAO_Estudiante implements Crud_Generico<Estudiante>{
    private Connection conexion;

    public DAO_Estudiante() {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }
    
    @Override
    public void crearDato(Estudiante obj) {
        String sql ="INSERT INTO ESTUDIANTES (id_usuario,codigo,carrera,ciclo) VALUES(?,?,?,?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql))
        {
            ps.setInt(1, obj.getId_usuario());
            ps.setString(2,obj.getCodigo());
            ps.setString(3,obj.getCarrera());
            ps.setInt(4,obj.getCiclo());
            
            ps.executeUpdate();
            
           
        }catch(SQLException e){
                e.printStackTrace();
       }
    }

    @Override
    public void actualizarDato(Estudiante obj) {
        
        
        String sql="""
                   UPDATE ESTUDIANTES SET carrera = ?, ciclo = ?
                   WHERE id_estudiante = ?
                   """;
        try(PreparedStatement ps= conexion.prepareStatement(sql)) {
            ps.setString(1,obj.getCarrera());
            ps.setInt(2, obj.getCiclo());
            ps.setInt(3, obj.getId_estudiante());

            ps.executeUpdate();
           
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarDato(int id) {
        String sql= "DELETE FROM ESTUDIANTES WHERE id_estudiante = ?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Estudiante> listarDatos() {
         List<Estudiante> lista = new LinkedList<>();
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
                       E.id_estudiante, 
                       E.codigo, 
                       E.carrera, 
                       E.ciclo 
                       FROM ESTUDIANTES E
                       INNER JOIN USUARIOS U ON E.id_usuario = U.id_usuario
                       INNER JOIN ROLES R ON U.id_rol = R.id_rol
                            """;
        
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)){       
             
            while (rs.next()){
                Rol r= new Rol(
                        rs.getInt("id_rol"), 
                        rs.getString("tipo_rol"));
                
                Estudiante e = new Estudiante(
                        rs.getInt("id_estudiante"), 
                        rs.getString("codigo"), 
                        rs.getString("carrera"), 
                        rs.getInt("ciclo"),
                        rs.getInt("id_usuario"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getInt("edad"), 
                        rs.getString("telefono"), 
                        rs.getString("email"), 
                        r);
                        
              
            lista.add(e);
        }
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }

    @Override
    public Estudiante buscarporID(int id) {
        
         Estudiante es = null;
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
                       E.id_estudiante, 
                       E.codigo, 
                       E.carrera, 
                       E.ciclo 
                       FROM ESTUDIANTES E
                       INNER JOIN USUARIOS U ON E.id_usuario = U.id_usuario
                       INNER JOIN ROLES R ON U.id_rol = R.id_rol
                       WHERE E.id_estudiante = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                Rol r= new Rol(
                        rs.getInt("id_rol"), 
                        rs.getString("tipo_rol"));
                
                es = new Estudiante(
                        rs.getInt("id_estudiante"), 
                        rs.getString("codigo"), 
                        rs.getString("carrera"), 
                        rs.getInt("ciclo"),
                        rs.getInt("id_usuario"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getInt("edad"), 
                        rs.getString("telefono"), 
                        rs.getString("email"), 
                        r);
            }  
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return es;
    }

    public int buscarporNombre(int id_usuario) {
      
         int id=0;
         String sql =  """
                       SELECT 
                            id_estudiante
                            FROM ESTUDIANTES
                            WHERE id_usuario = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id_usuario);
            
            
             ResultSet rs = ps.executeQuery();
             
            if(rs.next()) {  
               id = rs.getInt("id_estudiante");
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return id;
    }
    
    public int buscaridUserporCodigo(String codigo) {
      
         int id=0;
         String sql =  """
                       SELECT 
                            id_usuario 
                            FROM ESTUDIANTES
                            WHERE codigo = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setString(1, codigo);
            
            
             ResultSet rs = ps.executeQuery();
             
            if(rs.next()) {  
               id = rs.getInt("id_usuario");
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return id;
    }
  
    
}
