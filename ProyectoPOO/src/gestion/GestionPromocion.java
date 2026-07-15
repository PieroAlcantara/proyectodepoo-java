/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.DescuentoPorcentaje;
import clases.Promocion;

public class GestionPromocion {

    private Promocion[] promociones;
    private int contador;

    public GestionPromocion() {
        promociones = new Promocion[50];
        contador = 0;
    }

    public boolean insertarPromocion(Promocion promocion) {

        if (buscarPorCodigo(promocion.getCodigo()) != null) {
            return false;
        }

        if (contador < promociones.length) {
            promociones[contador] = promocion;
            contador++;
            return true;
        }

        return false;
    }

    public boolean eliminarPromocion(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (promociones[i].getCodigo().equals(codigo)) {
                for (int j = i; j < contador - 1; j++) {
                    promociones[j] = promociones[j + 1];
                }
                promociones[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }

    public Promocion buscarPorCodigo(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (promociones[i].getCodigo().equals(codigo)) {
                return promociones[i];
            }
        }
        return null;
    }

    public Promocion buscarPorNombre(String nombre) {
        for (int i = 0; i < contador; i++) {
            if (promociones[i].getNombre().equalsIgnoreCase(nombre)) {
                return promociones[i];
            }
        }
        return null;
    }

    public boolean modificarPromocion(String nombre,
            String codigo,
            String descripcion,
            String fechaInicio,
            String fechaFin,
            double porcentaje) {
        Promocion promo = buscarPorCodigo(codigo);
        if (promo == null) {
            return false;
        }
        promo.setNombre(nombre);
        promo.setDescripcion(descripcion);
        promo.setFechaInicio(fechaInicio);
        promo.setFechaFin(fechaFin);
        if (promo instanceof DescuentoPorcentaje) {
            ((DescuentoPorcentaje) promo).setPorcentaje(porcentaje);
        }
        return true;
    }

    public Promocion[] listarVigentes() {
        int cantidad = 0;
        for (int i = 0; i < contador; i++) {
            if (promociones[i].estaVigente()) {
                cantidad++;
            }
        }
        Promocion[] vigentes = new Promocion[cantidad];
        int posicion = 0;
        for (int i = 0; i < contador; i++) {
            if (promociones[i].estaVigente()) {
                vigentes[posicion] = promociones[i];
                posicion++;
            }
        }
        return vigentes;
    }

    public Promocion[] getPromociones() {
        return promociones;
    }

    public int getContador() {
        return contador;
    }
}