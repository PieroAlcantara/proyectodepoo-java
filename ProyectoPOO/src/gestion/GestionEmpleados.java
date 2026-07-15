/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Administrador;
import clases.AsesorDeViaje;
import clases.Empleado;

/**
 *
 * @author piero
 */
public class GestionEmpleados {
        
    private static Empleado[] empleados = new Empleado[50];
    private static int contador = 0;
    private static boolean inicializado = false;
    public GestionEmpleados() {

    if (!inicializado) {

        insertarEmpleado(new Administrador("00000000","Admin","Sistema","admin","123456"));
        insertarEmpleado(new AsesorDeViaje("11111111","Asesor de viaje","Sistema", "asesor1", "1111"));
        inicializado = true;
    }

}
    public boolean insertarEmpleado(Empleado empleado){

    if(empleado == null){
        return false;
    }

    if(contador < empleados.length){
        empleados[contador] = empleado;
        contador++;
        return true;
    }
        return false;
    }
    
    public boolean eliminarEmpleado(String dni){
        for (int i = 0; i < contador; i++) {
            if(empleados[i].getDni().equals(dni)){
                for (int j = i; j < contador - 1; j++) {
                    empleados[j] = empleados[j + 1];
                }
                empleados[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }
    
    public boolean modificarEmpleado(String dni, String nombres, String apellidos, String usuario, String clave){
        Empleado empleado = buscarPorDni(dni);
        if(empleado != null){
            empleado.setNombres(nombres);
            empleado.setApellidos(apellidos);
            empleado.setUsuario(usuario);
            empleado.setClave(clave);
            return true;
        }
        return false;
    }
    
    public Empleado buscarPorDni(String dni){
        for (int i = 0; i < contador; i++) {
            if(empleados[i].getDni().equals(dni)){
                return empleados[i];
            }
        }
        return null;
    }
    
    public Empleado validarLogin(String usuario, String clave){
        for (int i = 0; i < contador; i++) {
             if(empleados[i].getUsuario().equals(usuario) && 
                     empleados[i].getClave().equals(clave)){
                 return  empleados[i];
             }
        }
        return null;
    }
    
    public Empleado[] getEmpleados() {
        return empleados;
    }
    public int getContador() {
        return contador;
    }
}
