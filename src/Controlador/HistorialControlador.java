package Controlador;

import VISTA.Menu_general;
import Servicios.HistorialServicio;
import modelo.Multa;

import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 * @author fabri
 */
public class HistorialControlador {
    private Menu_general vista;
    private HistorialServicio servicio;
    private String rolUsuarioLogueado; 

    public HistorialControlador(Menu_general vista, HistorialServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
    }
    
    public void iniciarControlador(String rol) {
        this.rolUsuarioLogueado = rol;
        actualizarTablaHistorial(rol);
        // Quitamos el listener de aquí para evitar conflictos con NetBeans
    }
    
    public void actualizarTablaHistorial(String Rol){
        DefaultTableModel modeloHistorial = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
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
                multa.getPrestamo().isActivo() ? "Activo" : "Devuelto" 
            });
        }
        
        this.vista.getHistorial_tbl().setModel(modeloHistorial);
        this.vista.getHistorial_tbl().setRowSorter(new TableRowSorter<>(modeloHistorial));
    }

    // AHORA ES PUBLIC: Para que la vista lo pueda activar directamente
    public void ejecutarBusquedaConFiltro() {
        if (!servicio.tienePermisoBuscarHistorial(rolUsuarioLogueado)) {
            JOptionPane.showMessageDialog(this.vista, "Acceso denegado: Solo para Empleados", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        javax.swing.JTable tabla = this.vista.getHistorial_tbl();
        
        if (tabla.getRowSorter() == null) {
            tabla.setRowSorter(new TableRowSorter<>((DefaultTableModel) tabla.getModel()));
        }
        
        @SuppressWarnings("unchecked")
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) tabla.getRowSorter();

        String nombreBusqueda = this.vista.getHnombre_txt().getText().trim();
        String edadBusqueda = this.vista.getHedad_txt().getText().trim();
        String correoBusqueda = this.vista.getHcorreo_txt().getText().trim();

        List<RowFilter<Object, Object>> filtros = new ArrayList<>();

        if (!nombreBusqueda.isEmpty()) {
            filtros.add(RowFilter.regexFilter("(?i)" + nombreBusqueda, 0)); 
        }
        if (!edadBusqueda.isEmpty()) {
            filtros.add(RowFilter.regexFilter("^" + edadBusqueda + "$", 1)); 
        }
        if (!correoBusqueda.isEmpty()) {
            filtros.add(RowFilter.regexFilter("(?i)" + correoBusqueda, 2)); 
        }

        if (filtros.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.andFilter(filtros));
        }
    }

    public void limpiarCamposBusqueda() {
        this.vista.getHnombre_txt().setText("");
        this.vista.getHedad_txt().setText("");
        this.vista.getHcorreo_txt().setText("");
        
        if (this.vista.getHistorial_tbl().getRowSorter() != null) {
            @SuppressWarnings("unchecked")
            TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) this.vista.getHistorial_tbl().getRowSorter();
            sorter.setRowFilter(null);
        }
    }
}