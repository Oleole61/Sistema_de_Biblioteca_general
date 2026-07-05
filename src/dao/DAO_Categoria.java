/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.CONEXIONPG;
import modelo.Categoria;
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
public class DAO_Categoria implements Crud_Generico<Categoria>{
 private Connection conexion;

    public DAO_Categoria() {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }
    
    @Override
    public void crearDato(Categoria obj) {
        String sql ="INSERT INTO CATEGORIAS (nombre_categoria, activo) VALUES(?,?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql))
        {
            ps.setString(1, obj.getNombre_categoria());
            ps.setBoolean(2, obj.isActivo());
            ps.executeUpdate();
            
           
        }catch(SQLException e){
                e.printStackTrace();
       }
    }

    @Override
    public void actualizarDato(Categoria obj) {
        
        String sql="""
                   UPDATE CATEGORIAS SET nombre_categoria = ?
                   WHERE id_categoria = ?
                   """;
        try(PreparedStatement ps= conexion.prepareStatement(sql)) {
            ps.setString(1,obj.getNombre_categoria());
            ps.setInt(2, obj.getId_categoria());
           
            ps.executeUpdate();
           
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarDato(int id) {
        String sql= """
                   UPDATE CATEGORIAS SET activo = FALSE
                   WHERE id_categoria = ?
                   """;
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Categoria> listarDatos() {
        List<Categoria> lista = new LinkedList<>();
        String sql =  """
                       SELECT 
                            id_categoria,
                            nombre_categoria,
                            activo
                            FROM CATEGORIAS
                            """;
        
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)){       
             
            while (rs.next()){
                Categoria c = new Categoria(rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria"), rs.getBoolean("activo"));
                        
              
            lista.add(c);
        }
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }

    @Override
    public Categoria buscarporID(int id) {
         Categoria c = null;
         String sql =  """
                       SELECT 
                            id_categoria,
                            nombre_categoria,
                            activo
                            FROM CATEGORIAS
                            WHERE id_categoria = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                c = new Categoria(rs.getInt("id_categoria"), 
                        rs.getString("nombre_categoria"),
                        rs.getBoolean("activo"));
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }
   
    public int buscarID(Categoria c) {
         int id = 0;
         
         String sql =  """
                       SELECT 
                            id_categoria
                            FROM CATEGORIAS
                            WHERE nombre_categoria = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setString(1, c.getNombre_categoria());
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                id = rs.getInt("id_categoria");
                        
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return id;
    }
}
