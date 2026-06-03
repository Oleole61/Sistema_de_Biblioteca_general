/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.CONEXIONPG;
import modelo.Categoria;
import modelo.Libro;
import modelo.Rol;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.Date;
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
public class DAO_Libro implements Crud_Generico<Libro>{
    private Connection conexion;

    public DAO_Libro(Connection conexion) {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }
    
    @Override
    public void crearDato(Libro obj) {
    String sql ="INSERT INTO LIRBROS (ISBN,titulo,id_categoria) VALUES(?,?,?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql))
        {
            ps.setString(1, obj.getISBN());
            ps.setString(2,obj.getTitulo());
            ps.setInt(3,obj.getCategoria().getId_categoria());
            
            ps.executeUpdate();
            
           
        }catch(SQLException e){
                e.printStackTrace();
       }
    }

    @Override
    public void actualizarDato(Libro obj) {
        
        String sql="""
                   UPDATE LIBROS SET titulo = ? 
                   WHERE id_libro = ?
                   """;
        
        try(PreparedStatement ps= conexion.prepareStatement(sql)) {
            
               ps.setString(1,obj.getTitulo() );
               ps.setInt(2,obj.getId_libros());
            
            ps.executeUpdate();
           
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarDato(int id) {
        String sql= "DELETE FROM LIBROS WHERE id_libro = ?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Libro> listarDatos() {
         List<Libro> lista = new LinkedList<>();
        String sql =  """
                      SELECT
                      C.id_categoria,
                      C.nombre_categoria,
                      L.id_libro,
                      L.id_categoria,
                      L.isbn,
                      L.titulo
                      FROM LIBROS L
                      INNER JOIN CATEGORIAS C ON L.id_categoria = C.id_categoria
                        """;
        
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)){       
             
            while (rs.next()){
                Categoria c = new Categoria(rs.getInt("id_categoria"), 
                        rs.getString("nombre_categoria"));
                
                Libro l = new Libro(rs.getInt("id_Libro"), 
                        rs.getString("isbn"), rs.getString("titulo"), c);
                        
              
            lista.add(l);
        }
            
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }

    @Override
    public Libro buscarporID(int id) {
        Libro l = null;
         String sql =  """
                       SELECT
                       C.id_categoria,
                       C.nombre_categoria,
                       L.id_libro,
                       L.id_categoria,
                       L.isbn,
                       L.titulo
                       FROM LIBROS L
                       INNER JOIN CATEGORIAS C ON L.id_categoria = C.id_categoria
                       WHERE id_libro = ?
                            """;
       
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                Categoria c = new Categoria(rs.getInt("id_categoria"), 
                        rs.getString("nombre_categoria"));
                
                l = new Libro(rs.getInt("id_libro"), 
                        rs.getString("isbn"),
                        rs.getString("titulo") ,
                        c);
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return l;
    }

   
    
}
