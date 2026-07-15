/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.util.Date;

public class Reserva {
    private String numeroReserva;
    private Cliente[] clientes;
    private int contadorClientes;
    private PaquetesTuristicos paquete;
    private int adultos;
    private int menores;
    private double precioTotal;
    private String fechaReserva;
    private String estado; // PENDIENTE, CONFIRMADA, CANCELADA
    private Pago[] pagos;
    private int contadorPagos;

    
    private Empleado asesor;

    public Reserva(String numeroReserva, PaquetesTuristicos paquete, int adultos, int menores) {
        this.numeroReserva = numeroReserva;
        this.paquete = paquete;
        this.adultos = adultos;
        this.menores = menores;
        this.clientes = new Cliente[10];
        this.contadorClientes = 0;
        this.pagos = new Pago[5];
        this.contadorPagos = 0;
        this.fechaReserva = new Date().toString(); // Fecha actual
        this.estado = "PENDIENTE";
        this.precioTotal = calcularPrecioTotal();
    }

    private double calcularPrecioTotal() {
        double total = (adultos + menores) * paquete.getPrecioPorPersona();
        total = total - (menores * paquete.getPrecioPorPersona() * 0.3);
        return total;
    }

    public boolean insertarCliente(Cliente cliente) {
        if (contadorClientes < clientes.length) {
            clientes[contadorClientes] = cliente;
            contadorClientes++;
            return true;
        }
        return false;
    }

    public boolean insertarPago(Pago pago) {
        if (contadorPagos < pagos.length) {
            pagos[contadorPagos] = pago;
            contadorPagos++;
            return true;
        }
        return false;
    }

    public boolean confirmarReserva() {
        if (paquete.reducirCupoDisponible(adultos + menores)) {
            this.estado = "CONFIRMADA";
            return true;
        }
        return false;
    }

    
    public double calcularTotalPagado() {
        double total = 0;
        for (int i = 0; i < contadorPagos; i++) {
            total += pagos[i].getMonto();
        }
        return total;
    }

    public double calcularSaldoPendiente() {
        return precioTotal - calcularTotalPagado();
    }

    public String getNumeroReserva() {
        return numeroReserva;
    }
    public PaquetesTuristicos getPaquete() {
        return paquete;
    }
    public int getAdultos() {
        return adultos;
    }
    public void setAdultos(int adultos) {
        this.adultos = adultos;
        recalcularPrecioTotal();
    }
    public int getMenores() {
        return menores;
    }
    public void setMenores(int menores) {
        this.menores = menores;
        recalcularPrecioTotal();
    }


    
    public void recalcularPrecioTotal() {
        this.precioTotal = calcularPrecioTotal();
    }

    
    public void cancelarReserva() {
        if (this.estado.equals("CONFIRMADA")) {
            paquete.restaurarCupo(adultos + menores);
        }
        this.estado = "CANCELADA";
    }

    public double getPrecioTotal() {
        return precioTotal;
    }
    public String getFechaReserva() {
        return fechaReserva;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public Cliente[] getClientes() {
        return clientes;
    }
    public int getContadorClientes() {
        return contadorClientes;
    }
    public Pago[] getPagos() {
        return pagos;
    }
    public int getContadorPagos() {
        return contadorPagos;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    
    public Empleado getAsesor() {
        return asesor;
    }
    public void setAsesor(Empleado asesor) {
        this.asesor = asesor;
    }

    @Override
    public String toString() {
        return "Reserva N° " + numeroReserva + " - " + paquete.getNombre() +
               " (" + estado + ") - Total: S/. " + precioTotal;
    }
}