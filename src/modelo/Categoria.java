/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fabri
 */
public class Categoria {
    private int id_categoria;
    private String nombre_categoria;
    private boolean activo;

    public Categoria() {
    }
    
    

    public Categoria(int id_categoria, String nombre_categoria, boolean activo) {
        this.id_categoria = id_categoria;
        this.nombre_categoria = nombre_categoria;
        this.activo = activo;
    }
    
    public Categoria(String nombre_categoria, boolean activo) {
        
        this.nombre_categoria = nombre_categoria;
        this.activo = activo;
    }
    


    public int getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(int id_categoria) {
        this.id_categoria = id_categoria;
    }

    public String getNombre_categoria() {
        return nombre_categoria;
    }

    public void setNombre_categoria(String nombre_categoria) {
        this.nombre_categoria = nombre_categoria;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    
     @Override
    public String toString() {
        return this.nombre_categoria; // Esto es lo que se mostrará en el desplegable
    }
    
}
