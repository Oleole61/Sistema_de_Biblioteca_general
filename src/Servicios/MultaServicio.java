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
public class MultaServicio {
    private DAO_Multa multaDAO = new DAO_Multa();
     private DAO_Usuario userDao = new DAO_Usuario();
    
    public List<Multa> obtenerMultasActivas(String Rol){
        List<Multa>listaCompleta = multaDAO.listarDatos();
        switch (Rol) {
            case "Administrador":
                return listaCompleta;
                
            case "Estudiante":
                return multaEstudiante(listaCompleta);
               
            default:
                return new ArrayList<>();
        }
    }
    
    private List<Multa> multaEstudiante(List<Multa>listCompleta){
        List<Multa>listaFiltrada= new ArrayList<>();
        
        String usuarioEntro = SesionGlobal.emailUsuario;
        int user_id=userDao.buscarporCorreo(usuarioEntro);
        
        for (Multa multa : listCompleta) {
            if(multa.getPrestamo().getUsuario().getId_usuario()==user_id){
                listaFiltrada.add(multa);
            }
        }
        return listaFiltrada;
    }
}
