/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;
import dao.DAO_Libro;
import dao.DAO_LibroAutor;
import java.util.ArrayList;
import java.util.List;
import modelo.LibroAutor;
/**
 *
 * @author fabri
 */
public class LibroServicio {
    private DAO_LibroAutor libroComdao = new DAO_LibroAutor();
    
    public List<LibroAutor> obtenerLibroActivos(){
        List<LibroAutor> listaCompleta = libroComdao.listarDatos();
        List<LibroAutor> listaFiltrada=new ArrayList<>();
        for (LibroAutor libro : listaCompleta) {
            if (libro.getLibro().isActivo()) {
                listaFiltrada.add(libro);
            }
        }
        return listaFiltrada;
    }
}
