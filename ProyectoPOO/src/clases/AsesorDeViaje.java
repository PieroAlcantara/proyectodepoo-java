/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
/**
 *
 * @author Piero
 */
public class AsesorDeViaje extends Empleado {
    
    public AsesorDeViaje(String dni, String nombres, String apellidos, String usuario, String clave) {
        super(dni, nombres, apellidos, usuario, clave);
    }
    
    @Override
    public String getRol() {
        return "Asesor de viaje";
    }
    
}