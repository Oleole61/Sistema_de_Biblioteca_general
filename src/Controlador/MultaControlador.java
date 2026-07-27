package Controlador;

import VISTA.Menu_general;
import Servicios.MultaServicio;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Multa;

/**
 * @author fabri
 */
public class MultaControlador {
    private Menu_general vista;
    private MultaServicio servicio;
    private String rolUsuarioLogueado;

    public MultaControlador(Menu_general vista, MultaServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
    }
    
    /**
     * Inicializa el controlador en la vista.
     */
    public void iniciarControlador(String rol) {
        this.rolUsuarioLogueado = rol;
        // Cargar los datos iniciales de la tabla al arrancar el módulo
        actualizarTabla(rol);
    }
    
    public void actualizarTabla(String rol){
        DefaultTableModel modeloMulta = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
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

    /**
     * CAMBIADO A PUBLIC: Lee la selección del JTable y le ordena al servicio realizar el pago.
     */
    public void procesarPagoSeleccionado() {
        int filaSeleccionada = this.vista.gettbl_multas().getSelectedRow();
    
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this.vista, "Seleccione una fila primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Obtener el ID de la multa de forma segura
            int idMulta = (int) this.vista.gettbl_multas().getValueAt(filaSeleccionada, 2);
            
            // Previene errores si el estado se devuelve como Boolean o String
            Object valorEstado = this.vista.gettbl_multas().getValueAt(filaSeleccionada, 4);
            boolean estadoActual = false;
            
            if (valorEstado instanceof Boolean) {
                estadoActual = (Boolean) valorEstado;
            } else if (valorEstado != null) {
                String estadoStr = valorEstado.toString().trim().toLowerCase();
                estadoActual = estadoStr.equals("true") || estadoStr.equals("pagado") || estadoStr.equals("pago");
            }
            
            // Solicitar al servicio que realice el pago
            boolean exito = servicio.pagarMulta(idMulta, estadoActual);

            if (exito) {
                // Recargar la tabla con los datos actualizados y avisar al usuario
                actualizarTabla(rolUsuarioLogueado);
                JOptionPane.showMessageDialog(this.vista, "Pago registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this.vista, "Esta multa ya está pagada o no se pudo procesar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
            
        } catch (NullPointerException npe) {
            JOptionPane.showMessageDialog(this.vista, "Error: Datos nulos encontrados en la fila seleccionada.", "ERROR", JOptionPane.ERROR_MESSAGE);
        } catch (ClassCastException cce) {
            JOptionPane.showMessageDialog(this.vista, "Error de formato de datos al procesar la celda.", "ERROR", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this.vista, "Error inesperado: " + ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }
}