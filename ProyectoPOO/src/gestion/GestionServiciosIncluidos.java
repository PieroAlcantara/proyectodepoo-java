/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.ServiciosIncluidos;

/**
 *
 * @author Mili
 */
public class GestionServiciosIncluidos {
    private static ServiciosIncluidos[] servicios = new ServiciosIncluidos[50];
    private static int contador = 0;
    private static boolean inicializado = false;

    public GestionServiciosIncluidos() {

        if (!inicializado) {
            servicios = new ServiciosIncluidos[50];
            contador = 0;
            inicializado = true;
        }

    }

    public boolean insertarServicio(ServiciosIncluidos servicio) {

        if (contador < servicios.length) {
            servicios[contador] = servicio;
            contador++;
            return true;
        }

        return false;
    }

    public ServiciosIncluidos buscarPorDescripcion(String descripcion) {

        for (int i = 0; i < contador; i++) {

            if (servicios[i].getDescripcion().equalsIgnoreCase(descripcion)) {
                return servicios[i];
            }

        }

        return null;
    }
    
    public boolean modificarServicio(int posicion,
        ServiciosIncluidos servicio){

    if(posicion >= 0 && posicion < contador){

        servicios[posicion] = servicio;
        return true;

    }

    return false;
    }
    public boolean eliminarServicio(int posicion){

    if(posicion >= 0 && posicion < contador){

        for(int i=posicion; i<contador-1; i++){

            servicios[i] = servicios[i+1];

        }

        servicios[contador-1] = null;
        contador--;

        return true;

    }

    return false;
    }
    public ServiciosIncluidos[] getServicios() {
        return servicios;
    }

    public int getContador() {
        return contador;
    }

}
