/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proxy_Login;

import java.sql.Connection;
import conexion.CONEXIONPG;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Usuario;
/**
 *
 * @author fabri
 */
public class AutenticadorReal implements IAutenticador{
    private Connection conexion;
    
    public AutenticadorReal() {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }

    @Override
    public String autenticar(String email, String clave) {
        String sql = "SELECT email FROM USUARIOS WHERE email = ? AND clave = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, clave);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getString("email"); // Retorna solo el email
            }
        }
        } catch (SQLException e) { e.printStackTrace(); }
        return null; // Retorna null si no coincide
    }

   

    
        
}
