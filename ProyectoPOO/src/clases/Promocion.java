/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;

public abstract class Promocion {

    private String codigo;
    private String nombre;
    private String descripcion;
    private String fechaInicio;
    private String fechaFin;


    public Promocion(String codigo, String nombre, String descripcion,String fechaInicio, String fechaFin) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // GETTERS Y SETTERS

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    


    public String getEstado() {

        LocalDate hoy = LocalDate.now();

        LocalDate inicio = LocalDate.parse(fechaInicio);
        LocalDate fin = LocalDate.parse(fechaFin);

        if (hoy.isBefore(inicio)) {
            return "PROGRAMADA";
        } else if (hoy.isAfter(fin)) {
            return "FINALIZADA";
        } else {
            return "ACTIVA";
        }
    }
    public boolean estaVigente() {
        LocalDate hoy = LocalDate.now();
        LocalDate inicio = LocalDate.parse(fechaInicio);
        LocalDate fin = LocalDate.parse(fechaFin);

        return !hoy.isBefore(inicio) && !hoy.isAfter(fin);
    }

    public abstract double aplicarDescuento(double montoOriginal);

    public abstract String getDescripcionDescuento();

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}