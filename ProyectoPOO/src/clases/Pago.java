/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author piero
 */
public class Pago {
    private String idPago;
    private double monto;
    private String fechaPago;
    private String metodoPago;  
    private String tipoPago;     
    private String estado;      

    public Pago(String idPago, double monto, String metodoPago, String tipoPago) {
        this.idPago = idPago;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.tipoPago = tipoPago;
        this.fechaPago = new java.util.Date().toString();
        this.estado = "COMPLETADO";
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getIdPago() {
        return idPago;
    }

    @Override
    public String toString() {
        return "Pago " + idPago + " - " + tipoPago + " - S/. " + monto + " (" + metodoPago + ")";
    }
}