/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Usuario;
import conexion.CONEXIONPG;
import modelo.Rol;
import java.util.LinkedList;

/**
 *
 * @author fabri
 */
public class DAO_Usuario implements Crud_Generico<Usuario> {
    private Connection conexion;
    public DAO_Usuario(){
        conexion = CONEXIONPG.getInstancia().getConexion();
    }
    
    
    @Override
    public void crearDato(Usuario obj) {
        String sql = "INSERT INTO USUARIOS (id_rol, nombre, apellido, edad, telefono, email, clave, activo) VALUES(?,?,?,?,?,?,?,?)";
    
        // 🚀 1. Se añade Statement.RETURN_GENERATED_KEYS para solicitar el ID autogenerado
        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, obj.getRol().getId_rol());
            ps.setString(2, obj.getNombre());
            ps.setString(3, obj.getApellido());
            ps.setInt(4, obj.getEdad());
            ps.setString(5, obj.getTelefono());
            ps.setString(6, obj.getEmail());
            ps.setString(7, obj.getClave());
            ps.setBoolean(8, true);
        
            ps.executeUpdate();

            // 🚀 2. Obtenemos la clave generada por PostgreSQL y se la asignamos al objeto Usuario
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    obj.setId_usuario(rs.getInt(1)); // ¡Ahora el objeto ya no tiene id = 0!
                    System.out.println("✅ [DAO_Usuario] Usuario insertado en BD con ID autogenerado: " + obj.getId_usuario());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actualizarDato(Usuario obj) {
        
        
        String sql="""
                   UPDATE USUARIOS SET nombre = ?, apellido = ?, edad = ?, telefono = ?, email = ? 
                   WHERE id_usuario = ?
                   """;
        try(PreparedStatement ps= conexion.prepareStatement(sql)) {
            ps.setString(1,obj.getNombre());
            ps.setString(2, obj.getApellido());
            ps.setInt(3, obj.getEdad());
            ps.setString(4, obj.getTelefono());
            ps.setString(5, obj.getEmail());
            ps.setInt(6, obj.getId_usuario());
            int filas=ps.executeUpdate();
           
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarDato(int id) {
        String sql= """
                   UPDATE USUARIOS SET activo = FALSE 
                   WHERE id_usuario = ?
                   """;
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Usuario> listarDatos() {
        List<Usuario> lista = new LinkedList<>();
        String sql =  """
                       SELECT 
                            u.id_usuario,
                            u.nombre,
                            u.apellido,
                            u.edad,
                            u.telefono,
                            u.email,
                            u.clave,
                            u.activo,
                            r.id_rol,
                            r.tipo_rol
                            FROM USUARIOS u
                            INNER JOIN ROLES r
                            ON u.id_rol = r.id_rol
                            """;
        
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)){       
             
            while (rs.next()){
                Rol r= new Rol(
                        rs.getInt("id_rol"), 
                        rs.getString("tipo_rol"));
                
                Usuario u = new Usuario(
                        rs.getInt("id_usuario"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getInt("edad"), 
                        rs.getString("telefono"), 
                        rs.getString("email"),
                        rs.getString("clave"),
                        rs.getBoolean("activo"),
                        r);
                        
              
            lista.add(u);
        }
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }

    @Override
    public Usuario buscarporID(int id) {
      
         Usuario u = null;
         String sql =  """
                       SELECT 
                            u.id_usuario,
                            u.nombre,
                            u.apellido,
                            u.edad,
                            u.telefono,
                            u.email,
                            u.clave,
                            u.activo,
                            r.id_rol,
                            r.tipo_rol
                            FROM USUARIOS u
                            INNER JOIN ROLES r
                            ON u.id_rol = r.id_rol
                            WHERE id_usuario = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                Rol r= new Rol(
                        rs.getInt("id_rol"), 
                        rs.getString("tipo_rol"));
                
                u = new Usuario(
                        rs.getInt("id_usuario"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getInt("edad"), 
                        rs.getString("telefono"), 
                        rs.getString("email"),
                        rs.getString("clave"),
                        rs.getBoolean("activo"),
                        r);
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return u;
    }
    
    public int buscarporNombre(String nombre, String apellido) {
      
         int id=0;
         String sql =  """
                       SELECT 
                            id_usuario
                            FROM USUARIOS 
                            WHERE nombre = ? and apellido = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            
             ResultSet rs = ps.executeQuery();
             
            if(rs.next()) {  
               id = rs.getInt("id_usuario");
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return id;
    }
    
    public int buscarporCorreo(String correo) {
      
         int id=0;
         String sql =  """
                       SELECT 
                            id_usuario
                            FROM USUARIOS 
                            WHERE email = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setString(1, correo);
            
            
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
