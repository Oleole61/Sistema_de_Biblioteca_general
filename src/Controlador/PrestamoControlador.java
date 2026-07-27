package Controlador;

import VISTA.Menu_general;
import Servicios.PrestamoServicio;
import java.time.LocalDate;
import modelo.DetallePrestamo;
import modelo.Libro;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PrestamoControlador {
    private Menu_general vista;
    private PrestamoServicio servicio;

    public PrestamoControlador(Menu_general vista, PrestamoServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
        
        // Cargar los préstamos activos apenas se abre la sección
        this.actualizarTablaPrestamo();
        
        // Enlazar el botón de generar/crear préstamo de tu vista
        if (this.vista.getPsolicitar_btn() != null) {
            this.vista.getPsolicitar_btn().addActionListener(e -> ejecutarRegistroPrestamo());
        }
        
        if (this.vista.getPdevolver_btn() != null) {
            this.vista.getPdevolver_btn().addActionListener(e -> ejecutarDevolucionPrestamo());
        }
    }
    
    private void ejecutarDevolucionPrestamo() {
        javax.swing.JTable tabla = this.vista.gettbl_Prestamos();
        int filaSeleccionada = tabla.getSelectedRow();
    
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this.vista, "Seleccione un elemento de la tabla por favor.", "ERROR", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            DefaultTableModel modeloPrestamo = (DefaultTableModel) tabla.getModel();
            int idPrestamo = (int) modeloPrestamo.getValueAt(filaSeleccionada, 3);
            
            // CASTEO SEGURO: Evita el ClassCastException si la celda es String o java.sql.Date
            Object valorFecha = modeloPrestamo.getValueAt(filaSeleccionada, 4);
            LocalDate fechaLimite;
            
            if (valorFecha instanceof LocalDate) {
                fechaLimite = (LocalDate) valorFecha;
            } else if (valorFecha instanceof java.sql.Date) {
                fechaLimite = ((java.sql.Date) valorFecha).toLocalDate();
            } else {
                fechaLimite = LocalDate.parse(valorFecha.toString());
            }

            // El servicio procesa la devolución e internamente mete el libro a la PilaDevoluciones
            boolean huboMulta = servicio.devolverPrestamo(idPrestamo, fechaLimite);
            
            // Refrescar los datos en pantalla
            this.actualizarTablaPrestamo();

            // Usamos el verificador (Peek) para mostrar la confirmación visual de la estructura de datos
            Libro ultimoApilado = servicio.obtenerUltimaDevolucion();
            String infoPila = (ultimoApilado != null) ? "\n[Pila: '" + ultimoApilado.getTitulo() + "' agregado al tope de devoluciones]" : "";

            if (huboMulta) {
                JOptionPane.showMessageDialog(this.vista, 
                    "El libro fue devuelto fuera de fecha.\nSe ha registrado automáticamente una multa de $50.00." + infoPila, 
                    "Préstamo Entregado con Retraso", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this.vista, 
                    "Libro devuelto a tiempo. ¡Muchas gracias!" + infoPila, 
                    "Devolución Exitosa", 
                    JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (ClassCastException cce) {
            JOptionPane.showMessageDialog(this.vista, "Error de formato al leer los datos de la tabla.", "ERROR", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this.vista, "Error al procesar la devolución: " + ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void ejecutarRegistroPrestamo() {
        String codigo = this.vista.getPUcodigo_txt().getText().trim();
        String nombre = this.vista.getPUnombre_txt().getText().trim();
        String isbn = this.vista.getPLisbn_txt().getText().trim();
        String titulo = this.vista.getPLtitulo_txt().getText().trim();
        String edadTexto = this.vista.getPUedad_txt().getText().trim();
        
        if (codigo.isEmpty() || nombre.isEmpty() || isbn.isEmpty() || titulo.isEmpty()) {
            JOptionPane.showMessageDialog(this.vista, "Todos los campos son obligatorios para generar un préstamo.", "Campos Incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            if (edadTexto.isEmpty()) {
                throw new NumberFormatException();
            }
            int edad = Integer.parseInt(edadTexto);
            
            servicio.registrarPrestamo(codigo, nombre, edad, isbn, titulo);
            
            this.actualizarTablaPrestamo();
            limpiarCamposFormulario();
            
            JOptionPane.showMessageDialog(this.vista, 
                    "¡Préstamo registrado exitosamente!" + 
                    "\nTiene un periodo de devolución de 8 días hábiles.", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this.vista, "Por favor, ingrese un número de edad válido.", "Error de Entrada", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this.vista, ex.getMessage(), "Error al Registrar Préstamo", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCamposFormulario() {
        this.vista.getPUcodigo_txt().setText("");
        this.vista.getPUnombre_txt().setText("");
        this.vista.getPUedad_txt().setText("");
        this.vista.getPLisbn_txt().setText("");
        this.vista.getPLtitulo_txt().setText("");
    }
    
    public void actualizarTablaPrestamo(){
        DefaultTableModel modeloPrestamo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        modeloPrestamo.addColumn("Usuario");
        modeloPrestamo.addColumn("Título");
        modeloPrestamo.addColumn("Categoría");
        modeloPrestamo.addColumn("ID Préstamo");
        modeloPrestamo.addColumn("Fecha Límite");
        modeloPrestamo.addColumn("Estado");
        
        List<DetallePrestamo> prestamosActivos = servicio.obtenerPrestamosActivos();
        
        for (DetallePrestamo PA : prestamosActivos) {
            modeloPrestamo.addRow(new Object[]{
                PA.getPrestamo().getUsuario().getNombre(),
                PA.getLibro().getTitulo(),
                PA.getLibro().getCategoria().getNombre_categoria(), 
                PA.getPrestamo().getId_prestamos(),
                PA.getPrestamo().getFecha_limite(),
                PA.getPrestamo().isActivo() ? "Activo" : "Devuelto"
            });
        }
        this.vista.gettbl_Prestamos().setModel(modeloPrestamo);
    }
}