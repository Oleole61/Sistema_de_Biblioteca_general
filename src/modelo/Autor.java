/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fabri
 */
public class Autor {
    private int id_autor;
    private String nombre;
    private String apellido;
    private String pais;

    public Autor(int id_autor, String nombre, String apellido, String pais) {
        this.id_autor = id_autor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.pais = pais;
    }
    
      public Autor(String nombre, String apellido, String pais) {
        
        this.nombre = nombre;
        this.apellido = apellido;
        this.pais = pais;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getId_autor() {
        return id_autor;
    }

    public void setId_autor(int id_autor) {
        this.id_autor = id_autor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
      
    
}
