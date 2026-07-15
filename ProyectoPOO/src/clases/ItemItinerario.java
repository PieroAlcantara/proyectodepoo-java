/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
/**
 *
 * @author Piero
 */
public class ItemItinerario {
    
    private int dia;
    private String descripcionActividades;
    public ItemItinerario(int dia, String descripcionActividades) {
        this.dia = dia;
        this.descripcionActividades = descripcionActividades;
    }
    public int getDia() {
        return dia;
    }
    public void setDia(int dia) {
        this.dia = dia;
    }
    public String getDescripcionActividades() {
        return descripcionActividades;
    }
    public void setDescripcionActividades(String descripcionActividades) {
        this.descripcionActividades = descripcionActividades;
    }
    
    @Override
    public String toString() {
        return "Dia " + dia + ": " + descripcionActividades;
    }
    
}