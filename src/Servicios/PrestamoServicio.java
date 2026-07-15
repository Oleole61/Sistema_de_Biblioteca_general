/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;
import dao.DAO_DetallePrestamo;
import modelo.DetallePrestamo;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author fabri
 */
public class PrestamoServicio {
    private DAO_DetallePrestamo prestamoDao = new DAO_DetallePrestamo();
    
    public List<DetallePrestamo> obtenerPrestamosActivos(){
        List<DetallePrestamo>listaCompleta = prestamoDao.listarDatos();
        List<DetallePrestamo>listaFiltrada = new ArrayList<>();
        
        for (DetallePrestamo DP : listaCompleta) {
            if (DP.getPrestamo().isActivo()) {
                listaFiltrada.add(DP);
            }
            
        }
        
        return listaFiltrada;
    }
}
