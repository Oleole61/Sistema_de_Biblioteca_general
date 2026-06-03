/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;


import conexion.CONEXIONPG;
import modelo.Rol;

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
public class DAO_Rol{
    private Connection conexion;

    public DAO_Rol() {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }

    public List<Rol> listarDatos() {
        List<Rol> lista = new LinkedList<>();
        String sql =  """
                       SELECT * FROM ROLES 
                            """;
        
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)){       
             
            while (rs.next()){
                
                Rol r = new Rol(rs.getInt("id_rol"), rs.getString("tipo_rol"));
                        
              
            lista.add(r);
        }
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }


    public Rol buscarporID(int id) {
       
         Rol r = null;
         String sql =  """
                       SELECT *
                            FROM ROLES
                            WHERE id_rol = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                r= new Rol(
                        rs.getInt("id_rol"), 
                        rs.getString("tipo_rol"));
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return r;
    }
    
    

}
