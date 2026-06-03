package modelo;

public class DetallePrestamo {

    private int id_detapres;
    private Libro libro;
    private Prestamo prestamo;

    public DetallePrestamo(int id_detapres, Libro libro, Prestamo prestamo) {
        this.id_detapres = id_detapres;
        this.libro = libro;
        this.prestamo = prestamo;
    }

    public DetallePrestamo(Libro libro, Prestamo prestamo) {
        this.libro = libro;
        this.prestamo = prestamo;
    }

    public int getId_detapres() {
        return id_detapres;
    }

    public void setId_detapres(int id_detapres) {
        this.id_detapres = id_detapres;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }
}
