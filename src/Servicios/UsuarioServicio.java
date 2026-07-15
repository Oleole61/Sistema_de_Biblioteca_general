/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;
import dao.DAO_Usuario;
import dao.DAO_Estudiante;
import dao.DAO_Rol;
import java.util.ArrayList;
import java.util.List;
import modelo.Usuario;
import Proxy_Login.SesionGlobal;
import modelo.Estudiante;
import modelo.Rol;
/**
 *
 * @author fabri
 */
public class UsuarioServicio {
    private DAO_Usuario userDao = new DAO_Usuario();
    private DAO_Estudiante estudianteDao = new DAO_Estudiante();
    
    public Usuario registrarBaseUsuario(String nombre, String apellido, int edad, 
            String telefono, String email, String contra, int rol) throws Exception{
        
        if(edad<13){
            throw new Exception("La edad de registro debe ser mayor o igual a 13 años");
        }
        
        if(rol < 0 || rol > 3){
            throw new Exception("El código de Rol seleccionado no es valido (Debe ser del 1 al 3)");
        }
        
        Rol roltemp= encontrarrol(rol);
        
        Usuario user = new Usuario(nombre, apellido, edad, telefono, email, contra, true, roltemp);
        userDao.crearDato(user);
        
        return user;
        
    }
    
    public void registrarEstudiante(String codigo, String carrera, int ciclo, Usuario user)throws Exception{
        if(ciclo < 1 || ciclo > 12){
            throw new Exception("El ciclo academico ingresado no es valido");
        }
        
        int idNewUser = userDao.buscarporNombre(user.getNombre(), user.getApellido());
        Estudiante estudiante = new Estudiante(codigo, carrera, ciclo, idNewUser, user.getNombre(), 
                user.getApellido(), user.getEdad(), user.getTelefono(), user.getEmail(), user.getRol());
        
        estudianteDao.crearDato(estudiante);
    }
            
    private Rol encontrarrol(int rolnum) {
        dao.DAO_Rol rold = new dao.DAO_Rol();
        List<Rol> listaRoles = rold.listarDatos(); 
    
        for (Rol r : listaRoles) {
        
            if (r.getId_rol() == rolnum) { 
                return r; 
            }
        }
    
        return null; 
    }
    
    public List<Usuario> obtenerUsuariosActivos(){
      List<Usuario> listCompleta= userDao.listarDatos();  
      List<Usuario> listaFiltrada = new ArrayList<>();
        for (Usuario usuario : listCompleta) {
            if(usuario.isActivo()){
                listaFiltrada.add(usuario);
            }
        }
        
        return listaFiltrada;
    }
    
}
