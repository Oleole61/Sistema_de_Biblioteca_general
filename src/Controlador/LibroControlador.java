/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import VISTA.Menu_general;
import Servicios.LibroServicio;
import modelo.LibroAutor;
import java.util.List;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author fabri
 */
public class LibroControlador {
    private Menu_general vista;
    private LibroServicio servicio;

    public LibroControlador(Menu_general vista, LibroServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
    }
    
    public void ActualizarTablaLibros(){
        DefaultTableModel modeloLibro = new DefaultTableModel();
        modeloLibro.addColumn("Id");
        modeloLibro.addColumn("ISBN");
        modeloLibro.addColumn("Titulo");
        modeloLibro.addColumn("Categoria");
        modeloLibro.addColumn("Autor");
        modeloLibro.addColumn("Pais");
        modeloLibro.addColumn("Cantidad");
        modeloLibro.addColumn("Estado");
       
        List<LibroAutor> LibrosActivos = servicio.obtenerLibroActivos();
        
        for (LibroAutor Libro : LibrosActivos) {
            modeloLibro.addRow(new Object[]{
                Libro.getLibro().getId_libros(),
                Libro.getLibro().getISBN(),
                Libro.getLibro().getTitulo(),
                Libro.getLibro().getCategoria(),
                Libro.getAutor().getNombre() +" "+ Libro.getAutor().getApellido(),
                Libro.getAutor().getPais(),
                Libro.getLibro().getCantidad_disponible(),
                Libro.getLibro().getActivoString()
            });
        }
        this.vista.getLibros_tbl().setModel(modeloLibro);
    }
}
