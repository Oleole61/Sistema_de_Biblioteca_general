package modelo;

public class LibroAutor {

    private int id_detalle;
    private Libro libro;
    private Autor autor;

    public LibroAutor(int id_detalle, Libro libro, Autor autor) {
        this.id_detalle = id_detalle;
        this.libro = libro;
        this.autor = autor;
    }

    public LibroAutor(Libro libro, Autor autor) {
        this.libro = libro;
        this.autor = autor;
    }

    public int getId_detalle() {
        return id_detalle;
    }

    public void setId_detalle(int id_detalle) {
        this.id_detalle = id_detalle;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}