/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Reserva;
import clases.PaquetesTuristicos;
import clases.Cliente;

/**
 *
 * @author piero
 */
public class GestionReserva {
    
    private Reserva[] reservas;
    private int contador;

    public GestionReserva() {
        this.reservas = new Reserva[50];
        this.contador = 0;
    }

    public boolean insertarReserva(Reserva reserva) {
        if (contador < reservas.length) {
            reservas[contador] = reserva;
            contador++;
            return true;
        }
        return false;
    }

    public boolean eliminarReserva(String numeroReserva) {
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getNumeroReserva().equals(numeroReserva)) {
                for (int j = i; j < contador - 1; j++) {
                    reservas[j] = reservas[j + 1];
                }
                reservas[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }

    public Reserva buscarPorNumero(String numeroReserva) {
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getNumeroReserva().equals(numeroReserva)) {
                return reservas[i];
            }
        }
        return null;
    }

    public Reserva[] getReservas() {
        return reservas;
    }

    public int getContador() {
        return contador;
    }
    
    public void actualizarCategoriaCliente(clases.Cliente cliente) {
        int cantidad = 0;
        for (int i = 0; i < contador; i++) {
            clases.Cliente[] pasajeros = reservas[i].getClientes();
            for (int j = 0; j < reservas[i].getContadorClientes(); j++) {
                if (pasajeros[j].getDni().equals(cliente.getDni())) {
                    cantidad++;
                    break;
                }
            }
        }
        cliente.setCantidadReservas(cantidad);
    }
}