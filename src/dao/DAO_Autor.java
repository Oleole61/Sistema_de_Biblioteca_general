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
public class DAO_Autor implements Crud_Generico<Autor>{
    private Connection conexion;

    public DAO_Autor() {
        this.conexion =  CONEXIONPG.getInstancia().getConexion();
    }
    
    
    
    @Override
    public void crearDato(Autor obj) {
        String sql ="INSERT INTO AUTORES (nombre,apellido,pais) VALUES(?,?,?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql))
        {
            ps.setString(1, obj.getNombre());
            ps.setString(2,obj.getApellido());
            ps.setString(3,obj.getPais());
            
            ps.executeUpdate();
            
           
        }catch(SQLException e){
                e.printStackTrace();
       }
    }

    @Override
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

    @Override
    public void eliminarDato(int id) {
         String sql= "DELETE FROM AUTORES WHERE id_autor = ?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Autor> listarDatos() {
        List<Autor> lista = new LinkedList<>();
        String sql =  """
                       SELECT 
                            id_autor,
                            nombre,
                            apellido,
                            pais
                            FROM AUTORES 
                            """;
        
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)){       
             
            while (rs.next()){
                Autor a = new Autor(rs.getInt("id_autor"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getString("pais"));
              
            lista.add(a);
        }
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }

    @Override
    public Autor buscarporID(int id) {
        
         Autor a = null;
         String sql =  """
                       SELECT 
                       id_autor,
                       nombre,
                       apellido,
                       pais
                       FROM AUTORES 
                       WHERE id_autor = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                a = new Autor(rs.getInt("id_autor"), 
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getString("pais"));
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return a;
    }

    
}
