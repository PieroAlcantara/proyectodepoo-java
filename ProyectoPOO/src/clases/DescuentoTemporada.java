/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

public class DescuentoTemporada extends Promocion {

    private String temporada;
    private double porcentaje;

    public DescuentoTemporada(String codigo, String nombre, String descripcion,
            String fechaInicio, String fechaFin,
            String temporada, double porcentaje) {

        super(codigo, nombre, descripcion, fechaInicio, fechaFin);
        this.temporada = temporada;
        this.porcentaje = porcentaje;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        this.temporada = temporada;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicarDescuento(double montoOriginal) {
        return montoOriginal * (1 - porcentaje / 100);
    }

    @Override
    public String getDescripcionDescuento() {
        return "Temporada " + temporada + " (-" + porcentaje + "%)";
    }

}