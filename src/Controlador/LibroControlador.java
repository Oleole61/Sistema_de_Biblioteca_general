package Controlador;

import VISTA.Menu_general;
import Servicios.LibroServicio;
import modelo.LibroAutor;
import modelo.Categoria;
import modelo.Usuario;

import java.awt.GridLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * @author fabri
 */
public class LibroControlador {
    private Menu_general vista;
    private LibroServicio servicio;
    private Usuario usuarioLogueado; 

    public LibroControlador(Menu_general vista, LibroServicio servicio, Usuario usuarioLogueado) {
        this.vista = vista;
        this.servicio = servicio;
        this.usuarioLogueado = usuarioLogueado;
        
        if (this.vista.getLregistro_btn() != null) {
            this.vista.getLregistro_btn().addActionListener(e -> ejecutarBotonRegistroLibro());
        }
        
        if (this.vista.getLeditar_btn() != null) {
            this.vista.getLeditar_btn().addActionListener(e -> ejecutarBotonEditarLibro());
        }
        
        if (this.vista.getLeliminar() != null) {
            this.vista.getLeliminar().addActionListener(e -> ejecutarBotonEliminarLibro());
        }

        if (this.vista.getbtn_buscar() != null) {
            this.vista.getbtn_buscar().addActionListener(e -> ejecutarBotonBuscarLibro());
        }
    }
    
    private void ejecutarBotonBuscarLibro() {
        if (this.vista.gettxtTitulo() == null) {
            return;
        }

        String busqueda = this.vista.gettxtTitulo().getText().trim();

        // Llama al método del servicio
        List<LibroAutor> resultadosFiltrados = servicio.buscarLibrosPorTitulo(busqueda);

        // Actualiza la tabla con los resultados filtrados
        ActualizarTablaLibros(resultadosFiltrados);

        if (resultadosFiltrados.isEmpty()) {
            JOptionPane.showMessageDialog(
                this.vista, 
                "No se encontraron libros que coincidan con: \"" + busqueda + "\"", 
                "Sin Resultados", 
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void ejecutarBotonEliminarLibro() {
        if (usuarioLogueado == null || !usuarioLogueado.getRol().getTipo_rol().equalsIgnoreCase("Administrador")) {
            JOptionPane.showMessageDialog(this.vista, "Solo los administradores pueden eliminar libros.", "Acceso Denegado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTable tabla = this.vista.getLibros_tbl();
        int filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this.vista, "Por favor, seleccione un elemento de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DefaultTableModel modeloLibro = (DefaultTableModel) tabla.getModel();
        int idLibro = (int) modeloLibro.getValueAt(filaSeleccionada, 0);
        String tituloLibro = (String) modeloLibro.getValueAt(filaSeleccionada, 2);

        int confirmar = JOptionPane.showConfirmDialog(
                this.vista,
                "¿Está seguro de que desea eliminar el libro \"" + tituloLibro + "\"?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmar == JOptionPane.YES_OPTION) {
            try {
                servicio.eliminarLibro(idLibro);
                this.ActualizarTablaLibros();
                JOptionPane.showMessageDialog(this.vista, "Libro eliminado correctamente.", "Eliminación Exitosa", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this.vista, "Error al eliminar el libro: " + ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void ejecutarBotonEditarLibro() {
        if (usuarioLogueado == null || !usuarioLogueado.getRol().getTipo_rol().equalsIgnoreCase("Administrador")) {
            JOptionPane.showMessageDialog(this.vista, "Solo los administradores pueden editar libros.", "Acceso Denegado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTable tabla = this.vista.getLibros_tbl();
        int filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this.vista, "Por favor, seleccione un elemento de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DefaultTableModel modeloLibro = (DefaultTableModel) tabla.getModel();
        int idLibroOld = (int) modeloLibro.getValueAt(filaSeleccionada, 0);
        String isbnOld = (String) modeloLibro.getValueAt(filaSeleccionada, 1);
        String tituloOld = (String) modeloLibro.getValueAt(filaSeleccionada, 2);
    
        String autorCompleto = (String) modeloLibro.getValueAt(filaSeleccionada, 4);
        String nombreA = "";
        String apellidoA = "";
        if (autorCompleto != null && !autorCompleto.isEmpty()) {
            int primerEspacio = autorCompleto.indexOf(" ");
            if (primerEspacio != -1) {
                nombreA = autorCompleto.substring(0, primerEspacio).trim();
                apellidoA = autorCompleto.substring(primerEspacio).trim(); // CORREGIDO: ahora remueve el espacio inicial
            } else {
                nombreA = autorCompleto;
            }
        }
    
        String paisOld = (String) modeloLibro.getValueAt(filaSeleccionada, 5);
        int cantidadOld = (int) modeloLibro.getValueAt(filaSeleccionada, 6);

        JTextField txtTitulo = new JTextField(tituloOld, 15);
        JTextField txtISBN = new JTextField(isbnOld, 5);
        JTextField txtNombreA = new JTextField(nombreA, 15);
        JTextField txtApellidoA = new JTextField(apellidoA, 15);
        JTextField txtPaisA = new JTextField(paisOld, 15);
        JTextField txtCantidad = new JTextField(String.valueOf(cantidadOld), 15);

        JComboBox<Categoria> cbCategoria = new JComboBox<>();
        List<Categoria> listaCategorias = servicio.obtenerCategorias();
        for (Categoria cat : listaCategorias) {
            cbCategoria.addItem(cat);
        }

        JPanel panel = new JPanel(new GridLayout(10, 2, 5, 5));
        panel.add(new JLabel("Datos del Libro: "));
        panel.add(new JLabel(" "));
        panel.add(new JLabel("Título: "));
        panel.add(txtTitulo);
        panel.add(new JLabel("ISBN:"));
        panel.add(txtISBN);
        panel.add(new JLabel("Categoría:"));
        panel.add(cbCategoria);
        panel.add(new JLabel("Cantidad:"));
        panel.add(txtCantidad);
        panel.add(new JLabel("Datos del Autor: "));
        panel.add(new JLabel(" "));
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombreA);
        panel.add(new JLabel("Apellido:"));
        panel.add(txtApellidoA);
        panel.add(new JLabel("País:"));
        panel.add(txtPaisA);

        int resultado = JOptionPane.showConfirmDialog(
                this.vista, panel, "Editar Campos del Libro", JOptionPane.OK_CANCEL_OPTION
        );

        if (resultado == JOptionPane.OK_OPTION) {
            String nuevoTitulo = txtTitulo.getText().trim();
            String nuevoIsbn = txtISBN.getText().trim();
            Categoria nuevaCategoria = (Categoria) cbCategoria.getSelectedItem();
            String nuevoNombreA = txtNombreA.getText().trim();
            String nuevoApellidoA = txtApellidoA.getText().trim();
            String nuevoPaisA = txtPaisA.getText().trim();
            String cantidadTexto = txtCantidad.getText().trim();

            if(nuevoTitulo.isEmpty() || nuevoIsbn.isEmpty() || nuevoNombreA.isEmpty() || nuevoApellidoA.isEmpty() || cantidadTexto.isEmpty()){
                JOptionPane.showMessageDialog(this.vista, "Todos los campos (excepto país opcional) son obligatorios.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int nuevaCantidad = Integer.parseInt(cantidadTexto);
                if (nuevaCantidad < 0) {
                    JOptionPane.showMessageDialog(this.vista, "La cantidad no puede ser negativa.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                servicio.actualizarLibroConAutor(
                    idLibroOld, nuevoIsbn, nuevoTitulo, nuevaCantidad, nuevaCategoria, 
                    nuevoNombreA, nuevoApellidoA, nuevoPaisA
                );

                this.ActualizarTablaLibros();

                JOptionPane.showMessageDialog(this.vista,
                        "Datos editados correctamente" +
                        "\n\nInformación Actualizada:" +
                        "\nTítulo: " + nuevoTitulo +
                        "\nISBN: " + nuevoIsbn +
                        "\nCategoría: " + (nuevaCategoria != null ? nuevaCategoria.getNombre_categoria() : "") +
                        "\nAutor: " + nuevoNombreA + " " + nuevoApellidoA +
                        "\nPaís: " + nuevoPaisA +
                        "\nCantidad: " + nuevaCantidad,
                        "Actualización Exitosa",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this.vista, "La cantidad debe ser un número entero válido.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this.vista, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void ejecutarBotonRegistroLibro() {
        if (usuarioLogueado == null || !usuarioLogueado.getRol().getTipo_rol().equalsIgnoreCase("Administrador")) {
            JOptionPane.showMessageDialog(this.vista, "Solo los administradores pueden registrar libros.", "Acceso Denegado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextField txtTitulo = new JTextField(15);
        JTextField txtISBN = new JTextField(5);
        
        JComboBox<Categoria> cbCategoria = new JComboBox<>();
        List<Categoria> listaCategorias = servicio.obtenerCategorias();
        for (Categoria cat : listaCategorias) {
            cbCategoria.addItem(cat);
        }
        
        JTextField txtNombreA = new JTextField(15);
        JTextField txtApellidoA = new JTextField(15);
        JTextField txtPaisA = new JTextField(15);
        JTextField txtCantidad = new JTextField(15);
        
        JPanel panel = new JPanel(new GridLayout(9, 2, 5, 5));
        panel.add(new JLabel("Datos del Libro: "));
        panel.add(new JLabel(" "));
        panel.add(new JLabel("Título: "));
        panel.add(txtTitulo);
        panel.add(new JLabel("ISBN:"));
        panel.add(txtISBN);
        panel.add(new JLabel("Categoría:"));
        panel.add(cbCategoria);
        panel.add(new JLabel("Datos del Autor: "));
        panel.add(new JLabel(" "));
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombreA);
        panel.add(new JLabel("Apellido:"));
        panel.add(txtApellidoA);
        panel.add(new JLabel("País:"));
        panel.add(txtPaisA);
        panel.add(new JLabel("Cantidad:"));
        panel.add(txtCantidad);
        
        int resultado = JOptionPane.showConfirmDialog(
                this.vista, panel, "Ingresar Datos del Libro", JOptionPane.OK_CANCEL_OPTION
        );
         
        if (resultado == JOptionPane.OK_OPTION) {
            String titulo = txtTitulo.getText().trim();
            String isbn = txtISBN.getText().trim();
            Categoria categoria = (Categoria) cbCategoria.getSelectedItem();
            String nombreA = txtNombreA.getText().trim();
            String apellidoA = txtApellidoA.getText().trim();
            String paisA = txtPaisA.getText().trim();
            String cantidadTexto = txtCantidad.getText().trim();
            
            if(titulo.isEmpty() || isbn.isEmpty() || nombreA.isEmpty() || apellidoA.isEmpty() || cantidadTexto.isEmpty()){
                JOptionPane.showMessageDialog(this.vista, "Todos los campos son obligatorios para el registro.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int cantidad = Integer.parseInt(cantidadTexto);
                if (cantidad < 0) {
                    JOptionPane.showMessageDialog(this.vista, "La cantidad inicial no puede ser negativa.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                servicio.registrarLibroConAutor(titulo, isbn, categoria, nombreA, apellidoA, paisA, cantidad);
                
                this.ActualizarTablaLibros();
                
                JOptionPane.showMessageDialog(this.vista,
                        "Datos Registrados con Éxito" +
                        "\n\nInformación del Libro:" +
                        "\nTítulo: " + titulo +
                        "\nISBN: " + isbn +
                        "\nCategoría: " + (categoria != null ? categoria.getNombre_categoria() : "") +
                        "\nAutor: " + nombreA + " " + apellidoA +
                        "\nPaís Autor: " + paisA +
                        "\nCantidad Inicial: " + cantidad, 
                        "Registro Guardado", 
                        JOptionPane.INFORMATION_MESSAGE);
                
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this.vista, "La cantidad ingresada debe ser un número entero válido.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this.vista, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public void ActualizarTablaLibros(){
        List<LibroAutor> librosActivos = servicio.obtenerLibroActivos();
        ActualizarTablaLibros(librosActivos);
    }

    public void ActualizarTablaLibros(List<LibroAutor> listaLibros) {
        DefaultTableModel modeloLibro = new DefaultTableModel();
        modeloLibro.addColumn("Id");
        modeloLibro.addColumn("ISBN");
        modeloLibro.addColumn("Título");
        modeloLibro.addColumn("Categoría");
        modeloLibro.addColumn("Autor");
        modeloLibro.addColumn("País");
        modeloLibro.addColumn("Cantidad");
        modeloLibro.addColumn("Estado");
       
        for (LibroAutor libro : listaLibros) {
            modeloLibro.addRow(new Object[]{
                libro.getLibro().getId_libros(),
                libro.getLibro().getISBN(),
                libro.getLibro().getTitulo(),
                libro.getLibro().getCategoria().getNombre_categoria(),
                libro.getAutor().getNombre() + " " + libro.getAutor().getApellido(),
                libro.getAutor().getPais(),
                libro.getLibro().getCantidad_disponible(),
                libro.getLibro().getActivoString()
            });
        }
        this.vista.getLibros_tbl().setModel(modeloLibro);
    }
}