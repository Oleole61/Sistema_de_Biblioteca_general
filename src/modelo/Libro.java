/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fabri
 */
public class Libro {
    private int id_libros;
    private String ISBN;
    private String titulo;
    private int cantidad_disponible;
    private boolean activo;
    private Categoria categoria;

    public Libro() {
    }
    

    public Libro(int id_libros, String ISBN, String titulo, int cantidad_disponible, boolean activo, Categoria categoria) {
        this.id_libros = id_libros;
        this.ISBN = ISBN;
        this.titulo = titulo;
        this.cantidad_disponible = cantidad_disponible;
        this.activo = activo;
        this.categoria = categoria;
    }
    
    public Libro(String ISBN, String titulo, int cantidad_disponible, boolean activo, Categoria categoria) {
       
        this.ISBN = ISBN;
        this.titulo = titulo;
        this.cantidad_disponible = cantidad_disponible;
        this.activo = activo;
        this.categoria = categoria;
    }

    

    public int getId_libros() {
        return id_libros;
    }

    public void setId_libros(int id_libros) {
        this.id_libros = id_libros;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public int getCantidad_disponible() {
        return cantidad_disponible;
    }

    public void setCantidad_disponible(int cantidad_disponible) {
        this.cantidad_disponible = cantidad_disponible;
    }

    public boolean isActivo() {
        return activo;
    }
    
    public String getActivoString(){
        if(activo){
            return "Activo";
        }else{
            return "Inactivo";
        }
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    
    
    
    
}
