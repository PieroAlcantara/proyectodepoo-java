/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Cliente;

/**
 *
 * @author piero
 */
public class GestionClientes {
           
    private static Cliente[] clientes = new Cliente[50];
    private static int contador = 0;
    public GestionClientes() {
    }
    
    public boolean insertarCliente(Cliente cliente){

    if(cliente == null){
        return false;
    }

    if(contador < clientes.length){
        clientes[contador] = cliente;
        contador++;
        return true;
    }

    return false;
    }
    
    public boolean eliminarCliente(String dni){
        for (int i = 0; i < contador; i++) {
            if(clientes[i].getDni().equals(dni)){
                for (int j = i; j < contador - 1; j++) {
                    clientes[j] = clientes[j + 1];
                }
                clientes[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }
    
    public boolean modificarCliente(String dni, String nombres, String apellidos, String fechaNacimiento, String nacionalidad, String telefono, String correo){
        Cliente cliente = buscarPorDni(dni);
        if(cliente != null){
            cliente.setNombres(nombres);
            cliente.setApellidos(apellidos);
            cliente.setFechaNacimiento(fechaNacimiento);
            cliente.setNacionalidad(nacionalidad);
            cliente.setTelefono(telefono);
            cliente.setCorreo(correo);
            return true;
        }
        return false;
    }
    
    public Cliente buscarPorDni(String dni){
        for (int i = 0; i < contador; i++) {
            if(clientes[i].getDni().equals(dni)){
                return clientes[i];
            }
        }
        return null;
    }
    
    public Cliente[] getClientes() {
        return clientes;
    }
    public int getContador() {
        return contador;
    }
}
