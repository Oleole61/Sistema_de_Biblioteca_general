/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import VISTA.Menu_general;
import Servicios.MultaServicio;
import java.util.ArrayList;
import java.util.List;
import Servicios.MultaServicio;
import javax.swing.table.DefaultTableModel;
import modelo.Multa;
/**
 *
 * @author fabri
 */
public class MultaControlador {
    private Menu_general vista;
    private MultaServicio servicio;

    public MultaControlador(Menu_general vista, MultaServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
    }
    
    public void actualizarTabla(String rol){
        DefaultTableModel modeloMulta = new DefaultTableModel();
        modeloMulta.addColumn("Nombre");
        modeloMulta.addColumn("Correo");
        modeloMulta.addColumn("id_multa");
        modeloMulta.addColumn("Detalle");
        modeloMulta.addColumn("Pago");
        modeloMulta.addColumn("Fecha pago");
        
        List<Multa> MultasActivas = servicio.obtenerMultasActivas(rol);
        
        for (Multa MA : MultasActivas) {
            modeloMulta.addRow(new Object[]{
                MA.getPrestamo().getUsuario().getNombre(),
                MA.getPrestamo().getUsuario().getEmail(),
                MA.getId_multa(),
                MA.getDetalle_multa(),
                MA.getEstado_pago(),
                MA.getFecha_pago()
            });
        }
        
        this.vista.gettbl_multas().setModel(modeloMulta);
    }
}
