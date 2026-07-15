/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.DestinosTuristicos;

/**
 *
 * @author piero
 */
public class GestionDestinosTuristicos {
    private static DestinosTuristicos[] destinos = new DestinosTuristicos[5];
    private static int contador = 0;
    private static boolean inicializado = false;

    public GestionDestinosTuristicos() {

        if (!inicializado) {
            destinos = new DestinosTuristicos[5];
            contador = 0;
            inicializado = true;
        }
    }
    
    public boolean insertarDestino(DestinosTuristicos destino){
        if(contador < destinos.length){
            destinos[contador] = destino;
            contador++;
            return true;
        }
        return false;
    }
    
    public boolean eliminarDestino(String nombre){
        for (int i = 0; i < contador; i++) {
            if(destinos[i].getNombre().equals(nombre)){
                for (int j = i; j < contador - 1; j++) {
                    destinos[j] = destinos[j + 1];
                }
                destinos[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }
    
    public boolean modificarDestino(String nombre, String pais, String ciudad, String descripcion, String clima, String idiomaPrincipal, String rutaImagen){
        DestinosTuristicos destino = buscarPorNombre(nombre);
        if(destino != null){
            destino.setPais(pais);
            destino.setCiudad(ciudad);
            destino.setDescripcion(descripcion);
            destino.setClima(clima);
            destino.setIdiomaPrincipal(idiomaPrincipal);
            destino.setRutaImagen(rutaImagen);
            return true;
        }
        return false;
    }
    
    public DestinosTuristicos buscarPorNombre(String nombre){
        for (int i = 0; i < contador; i++) {
            if(destinos[i].getNombre().equals(nombre)){
                return destinos[i];
            }
        }
        return null;
    }
    
    public DestinosTuristicos[] getDestinos() {
        return destinos;
    }
    public int getContador() {
        return contador;
    }

}
