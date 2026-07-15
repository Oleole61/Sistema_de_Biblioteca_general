/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import VISTA.Menu_general;
import dao.DAO_DetallePrestamo;
import Servicios.PrestamoServicio;
import java.util.List;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import modelo.DetallePrestamo;
/**
 *
 * @author fabri
 */
public class PrestamoControlador {
    private Menu_general vista;
    private PrestamoServicio servicio;

    public PrestamoControlador(Menu_general vista, PrestamoServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
        
    }
    
    public void actualizarTablaPrestamo(){
        DefaultTableModel modeloPrestamo = new DefaultTableModel();
        modeloPrestamo.addColumn("Usuario");
        modeloPrestamo.addColumn("Titulo");
        modeloPrestamo.addColumn("Categoria");
        modeloPrestamo.addColumn("id_Prestamo");
        modeloPrestamo.addColumn("Fecha_limite");
        modeloPrestamo.addColumn("Prestamo");
        
        List<DetallePrestamo> prestamosActivos = servicio.obtenerPrestamosActivos();
        
        for (DetallePrestamo PA : prestamosActivos) {
            modeloPrestamo.addRow(new Object[]{
                PA.getPrestamo().getUsuario().getNombre(),
                PA.getLibro().getTitulo(),
                PA.getLibro().getCategoria(),
                PA.getPrestamo().getId_prestamos(),
                PA.getPrestamo().getFecha_limite(),
                PA.getPrestamo().getActivo()
            
            });
        }
        this.vista.gettbl_Prestamos().setModel(modeloPrestamo);
    }
    
    
}
