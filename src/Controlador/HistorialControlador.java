/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import VISTA.Menu_general;
import dao.DAO_Multa;
import modelo.Multa;
import java.util.List;
import java.util.ArrayList;
import Servicios.HistorialServicio;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author fabri
 */
public class HistorialControlador {
    private Menu_general vista;
    private HistorialServicio servicio;

    public HistorialControlador(Menu_general vista, HistorialServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
    }
    
    public void actualizarTablaHistorial(String Rol){
        DefaultTableModel modeloHistorial = new DefaultTableModel();
        modeloHistorial.addColumn("Nombre");
        modeloHistorial.addColumn("Edad");
        modeloHistorial.addColumn("Correo");
        modeloHistorial.addColumn("id_prestamo");
        modeloHistorial.addColumn("Estado");
        
        List<Multa> historialActivo = servicio.obtenerHistorial(Rol);
        
        for (Multa multa : historialActivo) {
            modeloHistorial.addRow(new Object[]{
                multa.getPrestamo().getUsuario().getNombre(),
                multa.getPrestamo().getUsuario().getEdad(),
                multa.getPrestamo().getUsuario().getEmail(),
                multa.getPrestamo().getId_prestamos(),
                multa.getPrestamo().getActivo()
            });
        }
        
        this.vista.getHistorial_tbl().setModel(modeloHistorial);
        
    }
}
