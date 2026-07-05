/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author fabri
 */
public class Prestamo {
    private int id_prestamos;
    private LocalDate fecha_inicio;
    private LocalDate fecha_limite;
    private LocalDate fecha_regreso;
    private boolean activo;
    private Usuario usuario;

    public Prestamo() {
    }
    

    public Prestamo(int id_prestamos, LocalDate fecha_inicio, LocalDate fecha_limite, LocalDate fecha_regreso, boolean activo, Usuario usuario) {
        this.id_prestamos = id_prestamos;
        this.fecha_inicio = fecha_inicio;
        this.fecha_limite = fecha_limite;
        this.fecha_regreso = fecha_regreso;
        this.activo = activo;
        this.usuario = usuario;
    }

    public Prestamo( LocalDate fecha_inicio, LocalDate fecha_limite, LocalDate fecha_regreso, boolean activo, Usuario usuario) {
       
        this.fecha_inicio = fecha_inicio;
        this.fecha_limite = fecha_limite;
        this.fecha_regreso = fecha_regreso;
        this.activo = activo;
        this.usuario = usuario;
    }

    public int getId_prestamos() {
        return id_prestamos;
    }

    public void setId_prestamos(int id_prestamos) {
        this.id_prestamos = id_prestamos;
    }

    public LocalDate getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(LocalDate fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public LocalDate getFecha_limite() {
        return fecha_limite;
    }

    public void setFecha_limite(LocalDate fecha_limite) {
        this.fecha_limite = fecha_limite;
    }

    public LocalDate getFecha_regreso() {
        return fecha_regreso;
    }

    public void setFecha_regreso(LocalDate fecha_regreso) {
        this.fecha_regreso = fecha_regreso;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    public String getActivo(){
        if(activo){
            return "Activo";
        }else{
            return "Inactivo";
        }
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    
    
    
}
