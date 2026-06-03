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
    private Categoria categoria;
    
    public Libro(int id_libros, String ISBN, String titulo, Categoria categoria) {
        this.id_libros = id_libros;
        this.ISBN = ISBN;
        this.titulo = titulo;
        this.categoria = categoria;
    }
    
    public Libro(String ISBN, String titulo, Categoria categoria) {
        
        this.ISBN = ISBN;
        this.titulo = titulo;
        this.categoria = categoria;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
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
    
    
}
