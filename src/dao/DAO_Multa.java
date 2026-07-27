/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.CONEXIONPG;
import modelo.Multa;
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
public class DAO_Multa implements Crud_Generico<Multa>{
    private Connection conexion;

    public DAO_Multa() {
        this.conexion = CONEXIONPG.getInstancia().getConexion();
    }
    

    @Override
    public void crearDato(Multa obj) {
      String sql ="INSERT INTO MULTAS (id_prestamo,monto,detalle_multa,estado_pago,fecha_pago) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql))
        {
            ps.setInt(1, obj.getPrestamo().getId_prestamos());
            ps.setDouble(2,obj.getMonto());
            ps.setString(3,obj.getDetalle_multa());
            ps.setBoolean(4,obj.getEstado_pago());
            
            if(obj.getFecha_pago() != null){
              ps.setDate(5, Date.valueOf(obj.getFecha_pago()));
            }else{
              ps.setNull(5, java.sql.Types.DATE);
            }
            
          
            ps.executeUpdate();
            
           
        }catch(SQLException e){
                e.printStackTrace();
       }
    }

    @Override
    public void actualizarDato(Multa obj) {
     
        
        String sql="""
                   UPDATE MULTAS SET estado_pago = ?, fecha_pago = ? 
                   WHERE id_multa = ?
                   """;
        
        try(PreparedStatement ps= conexion.prepareStatement(sql)) {
            
            
            
            ps.setBoolean(1,obj.getEstado_pago());
            
            if(obj.getFecha_pago() != null){
               ps.setDate(2, Date.valueOf(obj.getFecha_pago()));
            }else{
               ps.setNull(2, java.sql.Types.DATE);
            }
            
            ps.setInt(3,obj.getId_multa());
  
            ps.executeUpdate();
           
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarDato(int id) {
         String sql= "DELETE FROM MULTAS WHERE id_multa = ?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Multa> listarDatos() {
        List<Multa> lista = new LinkedList<>();
        String sql =  """
                       SELECT 
                           R.id_rol, R.tipo_rol, U.id_usuario, U.nombre, U.apellido, 
                           U.edad, U.telefono, U.email, U.clave, U.activo AS Uactivo,
                           P.id_prestamo, P.fecha_inicio, P.fecha_limite, P.fecha_regreso, P.activo AS Pactivo,
                           M.id_multa, M.monto, M.detalle_multa, M.estado_pago, M.fecha_pago
                       FROM PRESTAMOS P
                       -- Usamos LEFT JOIN para obtener el préstamo aunque no tenga multa
                       LEFT JOIN MULTAS M ON P.id_prestamo = M.id_prestamo
                       INNER JOIN USUARIOS U ON P.id_usuario = U.id_usuario
                       INNER JOIN ROLES R ON U.id_rol = R.id_rol;
                      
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
                        fechaRegreso, rs.getBoolean("Pactivo"),
                        u);
                
                LocalDate fechapago = null;
                if(rs.getDate("fecha_pago") != null){
                   fechapago = rs.getDate("fecha_pago").toLocalDate();
                }
                
                Multa m = new Multa(rs.getInt("id_multa"), 
                        rs.getDouble("monto"), 
                        rs.getString("detalle_multa"),
                        rs.getBoolean("estado_pago"), 
                        fechapago,
                        p);
                        
              
            lista.add(m);
        }
        }catch(SQLException e){
            e.printStackTrace();
    
        }
        return lista;
    }

    @Override
    public Multa buscarporID(int id) {
     
         Multa m = null;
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
                       P.activo AS Pactivo,
                       M.id_multa,
                       M.monto,
                       M.detalle_multa,
                       M.estado_pago,
                       M.fecha_pago
                       FROM MULTAS M
                       INNER JOIN PRESTAMOS P ON M.id_prestamo = P.id_prestamo
                       INNER JOIN USUARIOS U ON P.id_usuario = U.id_usuario
                       INNER JOIN ROLES R ON U.id_rol = R.id_rol
                       WHERE M.id_multa = ?
                       """;
        
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
             ResultSet rs = ps.executeQuery();
            if(rs.next()) {  
                Rol r = new Rol(rs.getInt("id_rol"),
                        rs.getString("tipo_rol"));
                Usuario u = new Usuario(rs.getInt("id_usuario"), 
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
                        fechaRegreso, rs.getBoolean("Pactivo"),
                        u);
                
                LocalDate fechapago = null;
                 
                if(rs.getDate("fecha_pago") != null){
                   fechapago = rs.getDate("fecha_pago").toLocalDate();
                }
                
                m = new Multa(rs.getInt("id_multa"), 
                        rs.getDouble("monto"), 
                        rs.getString("detalle_multa"),
                        rs.getBoolean("estado_pago"), 
                        fechapago,
                        p);
                        
            }  
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return m;
    }

    /**
     * OPTIMIZACIÓN REGLA DE NEGOCIO:
     * Verifica directamente en la BD si el usuario tiene multas vigentes sin pagar.
     * Retorna 'true' si el estado_pago de la multa es 'false' (pendiente).
     */
    public boolean tieneMultasPendientes(int idUsuario) {
        String sql = """
                     SELECT COUNT(*) AS total 
                     FROM MULTAS M
                     INNER JOIN PRESTAMOS P ON M.id_prestamo = P.id_prestamo
                     WHERE P.id_usuario = ? AND M.estado_pago = false
                     """;
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}