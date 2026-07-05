/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.CONEXIONPG;
import modelo.Autor;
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
public class DAO_Autor  {
    private Connection conexion;

    public DAO_Autor() {
        this.conexion =  CONEXIONPG.getInstancia().getConexion();
    }
    
    
    

    public void crearDato(Autor obj) {
        String sql ="INSERT INTO AUTORES (nombre,apellido,pais,activo) VALUES(?,?,?,?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql))
        {
            ps.setString(1, obj.getNombre());
            ps.setString(2,obj.getApellido());
            ps.setString(3,obj.getPais());
            ps.setBoolean(4,obj.isActivo());
            
            
            ps.executeUpdate();
            
           
        }catch(SQLException e){
                e.printStackTrace();
       }
    }


    public void actualizarDato(Autor obj) {
        
        
        String sql="""
                   UPDATE AUTORES SET nombre = ?, apellido = ?, pais = ?
                   WHERE id_autor = ?
                   """;
        try(PreparedStatement ps= conexion.prepareStatement(sql)) {
            ps.setString(1,obj.getNombre());
            ps.setString(2, obj.getApellido());
            ps.setString(3, obj.getPais());
            ps.setInt(4, obj.getId_autor());
         
            ps.executeUpdate();
           
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void eliminarDato(int id) {
         String sql= """
                      UPDATE AUTORES SET activo = FALSE
                      WHERE id_autor = ?
                   """;
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public List<Autor> listarDatos() {
        List<Autor> lista = new LinkedList<>();
        String sql =  """
                       SELECT 
                            id_autor,
                            nombre,
                            apellido,
                            pais,
                            activo
                            FROM AUTORES 
                            """;
        
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)){       
             
            while (rs.next()){
                Autor a = new Autor(rs.getInt("id_autor"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getString("pais"),
                        rs.getBoolean("activo"));
              
            lista.add(a);
        }
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }


    public int buscarID(Autor a1) {
        
         int id=0;
         String sql =  """
                       SELECT 
                       id_autor
                       FROM AUTORES 
                       WHERE nombre = ? and apellido = ? and pais = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setString(1, a1.getNombre());
            ps.setString(2, a1.getApellido());
            ps.setString(3, a1.getPais());
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                id = rs.getInt("id_autor"); 
                        
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return id;
    }
    
    public boolean verificadorExistencia(String nombre, String apellido) {
        
         Autor a = null;
         String sql =  """
                       SELECT 
                       id_autor,
                       nombre,
                       apellido,
                       pais
                       FROM AUTORES 
                       WHERE nombre = ? and apellido = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setString(1, nombre);
            ps.setString(2, apellido);
             ResultSet rs = ps.executeQuery();
             
            if(rs.next()) {  
                return true;
            }  
        } catch (SQLException e) {
            e.printStackTrace();
            
        }
        
        return false;
    }

    
}
