/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.PaquetesTuristicos;

/**
 *
 * @author piero
 */
public class GestionPaquetesTuristicos {
    private static PaquetesTuristicos[] paquetes = new PaquetesTuristicos[50];
    private static int contador = 0;
    private static boolean inicializado = false;

    public GestionPaquetesTuristicos() {

        if (!inicializado) {
            paquetes = new PaquetesTuristicos[50];
            contador = 0;
            inicializado = true;
        }

    }
    
    public boolean insertarPaquete(PaquetesTuristicos paquete){

    if(buscarPorCodigo(paquete.getCodigo()) != null){
        return false;
    }

    if(contador < paquetes.length){
        paquetes[contador] = paquete;
        contador++;
        return true;
    }

    return false;
}
    
    public boolean eliminarPaquete(String codigo){
        for (int i = 0; i < contador; i++) {
            if(paquetes[i].getCodigo().equals(codigo)){
                for (int j = i; j < contador - 1; j++) {
                    paquetes[j] = paquetes[j + 1];
                }
                paquetes[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }
    
    public boolean modificarPaquete(String codigo, String nombre, int duracionDias, int duracionNoches, String tipo, double precioPorPersona, String fechaSalida, String fechaRetorno, int cupoMaximo){
        PaquetesTuristicos paquete = buscarPorCodigo(codigo);
        if(paquete != null){
            paquete.setNombre(nombre);
            paquete.setDuracionDias(duracionDias);
            paquete.setDuracionNoches(duracionNoches);
            paquete.setTipo(tipo);
            paquete.setPrecioPorPersona(precioPorPersona);
            paquete.setFechaSalida(fechaSalida);
            paquete.setFechaRetorno(fechaRetorno);
            paquete.setCupoMaximo(cupoMaximo);
            return true;
        }
        return false;
    }
    
    public PaquetesTuristicos buscarPorCodigo(String codigo){
        for (int i = 0; i < contador; i++) {
            if(paquetes[i].getCodigo().equals(codigo)){
                return paquetes[i];
            }
        }
        return null;
    }
    
    public PaquetesTuristicos[] getPaquetes() {
        return paquetes;
    }
    public int getContador() {
        return contador;
    }
    
}
