/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author piero
 */
public class PaquetesTuristicos {
    private String codigo;
    private String nombre;
    private int duracionDias;
    private int duracionNoches;
    private String tipo;
    private double precioPorPersona;
    private String fechaSalida;
    private String fechaRetorno;
    private int cupoMaximo;
    private int cupoDisponible;
    private String estado;
    private DestinosTuristicos[] destinos;
    private int contadorDestinos;
    private ServiciosIncluidos[] servicios;
    private int contadorServicios;
    private ItemItinerario[] itinerario;
    private int contadorItinerario;
    public PaquetesTuristicos(String codigo, String nombre, int duracionDias, int duracionNoches, String tipo, double precioPorPersona, String fechaSalida, String fechaRetorno, int cupoMaximo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.duracionDias = duracionDias;
        this.duracionNoches = duracionNoches;
        this.tipo = tipo;
        this.precioPorPersona = precioPorPersona;
        this.fechaSalida = fechaSalida;
        this.fechaRetorno = fechaRetorno;
        this.cupoMaximo = cupoMaximo;
        this.cupoDisponible = cupoMaximo;
        this.estado = "Disponible";
        this.destinos = new DestinosTuristicos[5];
        this.contadorDestinos = 0;
        this.servicios = new ServiciosIncluidos[10];
        this.contadorServicios = 0;
        this.itinerario = new ItemItinerario[15];
        this.contadorItinerario = 0;
    }
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getDuracionDias() {
        return duracionDias;
    }
    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }
    public int getDuracionNoches() {
        return duracionNoches;
    }
    public void setDuracionNoches(int duracionNoches) {
        this.duracionNoches = duracionNoches;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public double getPrecioPorPersona() {
        return precioPorPersona;
    }
    public void setPrecioPorPersona(double precioPorPersona) {
        this.precioPorPersona = precioPorPersona;
    }
    public String getFechaSalida() {
        return fechaSalida;
    }
    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    public String getFechaRetorno() {
        return fechaRetorno;
    }
    public void setFechaRetorno(String fechaRetorno) {
        this.fechaRetorno = fechaRetorno;
    }
    public int getCupoMaximo() {
        return cupoMaximo;
    }
    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }
    public int getCupoDisponible() {
        return cupoDisponible;
    }
    public void setCupoDisponible(int cupoDisponible){
        this.cupoDisponible = cupoDisponible;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public boolean insertarDestino(DestinosTuristicos destino){
        if(contadorDestinos < destinos.length){
            destinos[contadorDestinos] = destino;
            contadorDestinos++;
            return true;
        }
        return false;
    }
    
    public boolean insertarServicio(ServiciosIncluidos servicio){
        if(contadorServicios < servicios.length){
            servicios[contadorServicios] = servicio;
            contadorServicios++;
            return true;
        }
        return false;
    }
    public boolean modificarServicio(int posicion, ServiciosIncluidos servicio){

    if(posicion >= 0 && posicion < contadorServicios){

        servicios[posicion] = servicio;
        return true;

    }

    return false;

}
    public boolean eliminarServicio(int posicion){

    if(posicion >= 0 && posicion < contadorServicios){

        for(int i = posicion; i < contadorServicios - 1; i++){

            servicios[i] = servicios[i + 1];

        }

        servicios[contadorServicios - 1] = null;
        contadorServicios--;

        return true;

    }

    return false;

}
    public boolean insertarItemItinerario(ItemItinerario item){
        if(contadorItinerario < itinerario.length){
            itinerario[contadorItinerario] = item;
            contadorItinerario++;
            return true;
        }
        return false;
    }
    public boolean modificarItemItinerario(int posicion, ItemItinerario item){

    if(posicion >= 0 && posicion < contadorItinerario){

        itinerario[posicion] = item;
        return true;

    }

    return false;

}
    public boolean eliminarItemItinerario(int posicion){

    if(posicion >= 0 && posicion < contadorItinerario){

        for(int i = posicion; i < contadorItinerario - 1; i++){

            itinerario[i] = itinerario[i + 1];

        }

        itinerario[contadorItinerario - 1] = null;
        contadorItinerario--;

        return true;

    }

    return false;

}
    
    public boolean hayDisponibilidad(int cantidadPasajeros){
        return estado.equals("Disponible") && cupoDisponible >= cantidadPasajeros;
    }
    
    public boolean reducirCupoDisponible(int cantidad){
        if(cantidad > cupoDisponible){
            return false;
        }
        cupoDisponible = cupoDisponible - cantidad;
        if(cupoDisponible == 0){
            estado = "Agotado";
        }
        return true;
    }
    
    public void restaurarCupo(int cantidad){
        cupoDisponible = cupoDisponible + cantidad;
        if(cupoDisponible > cupoMaximo){
            cupoDisponible = cupoMaximo;
        }
        if(cupoDisponible > 0 && estado.equals("Agotado")){
            estado = "Disponible";
        }
    }
    
    public DestinosTuristicos[] getDestinos() {
        return destinos;
    }
    public int getContadorDestinos() {
        return contadorDestinos;
    }
    public ServiciosIncluidos[] getServicios() {
        return servicios;
    }
    public int getContadorServicios() {
        return contadorServicios;
    }
    public ItemItinerario[] getItinerario() {
        return itinerario;
    }
    public int getContadorItinerario() {
        return contadorItinerario;
    }
    
    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + tipo + ") S/. " + precioPorPersona;
    }
}
