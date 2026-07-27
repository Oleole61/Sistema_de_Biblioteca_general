package Servicios;

import dao.DAO_Usuario;
import dao.DAO_Estudiante;
import dao.DAO_Rol;
import java.util.ArrayList;
import java.util.List;
import modelo.Usuario;
import modelo.Estudiante;
import modelo.Rol;

public class UsuarioServicio {
    private DAO_Usuario userDao = new DAO_Usuario();
    private DAO_Estudiante estudianteDao = new DAO_Estudiante();
    private DAO_Rol rolDao = new DAO_Rol(); 
    
    public boolean tienePermisoBuscarHistorial(Usuario usuario) {
        if (usuario == null || usuario.getRol() == null) {
            return false;
        }
       
        return !usuario.getRol().getTipo_rol().equalsIgnoreCase("Estudiante");
    }
    
    public void eliminarUsuario(int id) throws Exception {
        userDao.eliminarDato(id); 
    }
    
    public Usuario registrarBaseUsuario(String nombre, String apellido, int edad, 
            String telefono, String email, String contra, int rol) throws Exception{
        
        if(edad < 13){
            throw new Exception("La edad de registro debe ser mayor o igual a 13 años");
        }
        
        if(rol < 0 || rol > 3){
            throw new Exception("El código de Rol seleccionado no es válido (Debe ser del 0 al 3)");
        }
        
        Rol roltemp = encontrarrol(rol);
        
        Usuario user = new Usuario(nombre, apellido, edad, telefono, email, contra, true, roltemp);
        userDao.crearDato(user);
        
        return user;
    }
    
    public void registrarEstudiante(String codigo, String carrera, int ciclo, Usuario user) throws Exception{
        if(ciclo < 1 || ciclo > 12){
            throw new Exception("El ciclo académico ingresado no es válido");
        }
        
        // 🚀 PASO 1: Intentamos tomar el ID asignado directamente al objeto user
        int idNewUser = user.getId_usuario();
        
        // 🚀 PASO 2: Si el ID sigue siendo 0, consultamos por correo en la base de datos
        if (idNewUser <= 0) {
            idNewUser = userDao.buscarporCorreo(user.getEmail());
        }
        
        // 🚀 PASO 3: Validación para evitar enviar id_usuario = 0 a la tabla ESTUDIANTES
        if (idNewUser <= 0) {
            throw new Exception("Error al vincular: No se pudo obtener el ID del usuario recién creado para el correo " + user.getEmail());
        }
        
        Estudiante estudiante = new Estudiante(
                codigo, 
                carrera, 
                ciclo, 
                idNewUser, // Asegura un ID válido mayor a 0
                user.getNombre(), 
                user.getApellido(), 
                user.getEdad(), 
                user.getTelefono(), 
                user.getEmail(), 
                user.getRol()
        );
        
        estudianteDao.crearDato(estudiante);
    }
    
    public void actualizarUsuario(int id, String nombre, String apellido, int edad, 
                                  String telefono, String email, String contra, int idRol) throws Exception {
        
        if (nombre == null || nombre.trim().isEmpty() ||
            apellido == null || apellido.trim().isEmpty() ||
            telefono == null || telefono.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            contra == null || contra.trim().isEmpty()) {
            throw new Exception("Ningún campo puede estar vacío.");
        }

        if (edad < 13) {
            throw new Exception("El usuario debe tener al menos 13 años.");
        }

        Rol rolTemp = encontrarrol(idRol);
        if (rolTemp == null) {
            throw new Exception("El rol seleccionado no es válido.");
        }
        
        Usuario user = new Usuario(nombre, apellido, edad, telefono, email, contra, true, rolTemp);
        user.setId_usuario(id);
        
        userDao.actualizarDato(user); 
    }
          
    private Rol encontrarrol(int rolnum) {
        List<Rol> listaRoles = rolDao.listarDatos(); 
    
        for (Rol r : listaRoles) {
            if (r.getId_rol() == rolnum) { 
                return r; 
            }
        }
        return null; 
    }
    
    public List<Usuario> obtenerUsuariosActivos(){
        List<Usuario> listCompleta = userDao.listarDatos();  
        List<Usuario> listaFiltrada = new ArrayList<>();
        for (Usuario usuario : listCompleta) {
            if(usuario.isActivo()){
                listaFiltrada.add(usuario);
            }
        }
        return listaFiltrada;
    }
}