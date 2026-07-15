/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

public class DescuentoMontoFijo extends Promocion {

    private double montoFijo;

    public DescuentoMontoFijo(String codigo, String nombre, String descripcion,
            String fechaInicio, String fechaFin, double montoFijo) {

        super(codigo, nombre, descripcion, fechaInicio, fechaFin);
        this.montoFijo = montoFijo;
    }

    public double getMontoFijo() {
        return montoFijo;
    }

    public void setMontoFijo(double montoFijo) {
        this.montoFijo = montoFijo;
    }

    @Override
    public double aplicarDescuento(double montoOriginal) {
        double resultado = montoOriginal - montoFijo;
        if (resultado < 0) {
            return 0;
        }
        return resultado;
    }

    @Override
    public String getDescripcionDescuento() {
        return "Descuento fijo de S/. " + montoFijo;
    }

}