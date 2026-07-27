/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Proxy_Login.SesionGlobal;
import dao.DAO_Multa;
import modelo.Multa;
import java.util.List;
import java.util.ArrayList;
import dao.DAO_Usuario;

/**
 *
 * @author fabri
 */
public class HistorialServicio {
    private DAO_Multa multaDao = new DAO_Multa();
    private DAO_Usuario userDao = new DAO_Usuario();
    
    public List<Multa> obtenerHistorial(String Rol){
        List<Multa> listaCompleta = multaDao.listarDatos();
        
        switch (Rol) {
            case "Administrador":
                return listaCompleta;
                
            case "Bibliotecario":
                return historialBibliotecario(listaCompleta);
                
            case "Estudiante":
                return historialEstudiante(listaCompleta);
                    
            default:
                return new ArrayList<>();
        }
    }
    
    private List<Multa> historialBibliotecario(List<Multa> listaCompleta){
        List<Multa> listaFiltrada = new ArrayList<>();
        
        for (Multa multa : listaCompleta) {
            if(multa.getPrestamo().isActivo()){
                listaFiltrada.add(multa);
            }
        }
        return listaFiltrada;
    }
    
    private List<Multa> historialEstudiante(List<Multa> listaCompleta){
        List<Multa> listaFiltrada = new ArrayList<>();
        
        String usuarioEntro = SesionGlobal.emailUsuario;
        int user_id = userDao.buscarporCorreo(usuarioEntro);
        
        for (Multa multa : listaCompleta) {
            if(multa.getPrestamo().getUsuario().getId_usuario() == user_id){
                listaFiltrada.add(multa);
            }
        }
        return listaFiltrada;
    }

    
    public boolean tienePermisoBuscarHistorial(String rol) {
        if (rol == null) {
            return false;
        }
        return !rol.equalsIgnoreCase("Estudiante");
    }
}