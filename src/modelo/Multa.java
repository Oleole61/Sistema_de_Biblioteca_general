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
public class Multa {
    private int id_multa;
    private double monto;
    private String detalle_multa;
    private boolean estado_pago;
    private LocalDate fecha_pago;
    private Prestamo prestamo;

    public Multa(int id_multa, double monto, String detalle_multa, boolean estado_pago, LocalDate fecha_pago, Prestamo prestamo) {
        this.id_multa = id_multa;
        this.monto = monto;
        this.detalle_multa = detalle_multa;
        this.estado_pago = estado_pago;
        this.fecha_pago = fecha_pago;
        this.prestamo = prestamo;
    }
    
      public Multa(double monto, String detalle_multa, boolean estado_pago, LocalDate fecha_pago, Prestamo prestamo) {
        
        this.monto = monto;
        this.detalle_multa = detalle_multa;
        this.estado_pago = estado_pago;
        this.fecha_pago = fecha_pago;
        this.prestamo = prestamo;
    }

    public Multa() {
    }
      
      
    public int getId_multa() {
        return id_multa;
    }

    public void setId_multa(int id_multa) {
        this.id_multa = id_multa;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getDetalle_multa() {
        return detalle_multa;
    }

    public void setDetalle_multa(String detalle_multa) {
        this.detalle_multa = detalle_multa;
    }

    public boolean getEstado_pago() {
        return estado_pago;
    }

    public void setEstado_pago(boolean estado_pago) {
        this.estado_pago = estado_pago;
    }

    public LocalDate getFecha_pago() {
        return fecha_pago;
    }

    public void setFecha_pago(LocalDate fecha_pago) {
        this.fecha_pago = fecha_pago;
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }
    
    
    

    
}
