/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fabri
 */
public class Estudiante extends Usuario{
    private int id_estudiante;
    private String codigo;
    private String carrera;
    private int ciclo;

    public Estudiante(int id_estudiante, String codigo, String carrera, int ciclo, 
            int id_usuario, String nombre, String apellido, int edad, String telefono, 
            String email, Rol rol) {
        super(nombre, apellido, edad, telefono, email, email, true, rol);
        this.id_estudiante = id_estudiante;
        this.codigo = codigo;
        this.carrera = carrera;
        this.ciclo = ciclo;
    }
    
     public Estudiante(String codigo, String carrera, int ciclo, 
            int id_usuario, String nombre, String apellido, int edad, String telefono, 
            String email, Rol rol) {
        super(nombre, apellido, edad, telefono, email, email, true, rol);
        
        this.codigo = codigo;
        this.carrera = carrera;
        this.ciclo = ciclo;
    }

    public int getId_estudiante() {
        return id_estudiante;
    }

    public void setId_estudiante(int id_estudiante) {
        this.id_estudiante = id_estudiante;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }

    
   
    
    
   
        
}
   
    
    

