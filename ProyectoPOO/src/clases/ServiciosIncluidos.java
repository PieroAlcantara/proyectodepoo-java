/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author piero
 */
public class ServiciosIncluidos {
    private String descripcion;
    private String tipoServicio;
    public ServiciosIncluidos(String descripcion, String tipoServicio) {
        this.descripcion = descripcion;
        this.tipoServicio = tipoServicio;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getTipoServicio() {
        return tipoServicio;
    }
    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }
    
    @Override
    public String toString() {
        return tipoServicio + ": " + descripcion;
    }
    
}
