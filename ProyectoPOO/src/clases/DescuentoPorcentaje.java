/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

public class DescuentoPorcentaje extends Promocion {

    private double porcentaje;

    public DescuentoPorcentaje(String codigo, String nombre, String descripcion,
            String fechaInicio, String fechaFin, double porcentaje) {

        super(codigo, nombre, descripcion, fechaInicio, fechaFin);
        this.porcentaje = porcentaje;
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
        return "Descuento del " + porcentaje + "%";
    }

}   