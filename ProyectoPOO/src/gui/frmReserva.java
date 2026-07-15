/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.Cliente;
import clases.DescuentoPorcentaje;
import clases.Empleado;
import clases.Pago;
import clases.PaquetesTuristicos;
import clases.Promocion;
import clases.Reserva;
import gestion.GestionClientes;
import gestion.GestionPaquetesTuristicos;
import gestion.GestionPromocion;
import gestion.GestionReserva;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Mili
 */
public class frmReserva extends javax.swing.JFrame {
    private GestionReserva gestionReservas;
    private GestionPaquetesTuristicos gestionPaquetes;
    private GestionClientes gestionClientes;
    private Empleado empleadoLogueado;
    private Reserva reservaActual;
    private int contadorReservas = 1;
    private static final double PORCENTAJE_MINIMO_CONFIRMACION = 0.30;
    private GestionPromocion gestionPromocion;
    
    /**
     * Creates new form frmReserva
     */
    public frmReserva() {
        initComponents();
        gestionReservas = new GestionReserva();
        gestionClientes = new GestionClientes();
        gestionPaquetes = new GestionPaquetesTuristicos();
        gestionPromocion = new GestionPromocion();
        setLocationRelativeTo(null);
        registrarEventos();
        cargarComboPaquetes();
        cargarComboPromociones();
        habilitarPanel(pnlPasajeros,false);
    }
    
    public frmReserva(Empleado empleadoLogueado,GestionReserva gestionReservas,GestionClientes gestionClientes,GestionPaquetesTuristicos gestionPaquetes,GestionPromocion gestionPromocion) {
        initComponents();
        this.empleadoLogueado = empleadoLogueado;
        this.gestionReservas = gestionReservas;
        this.gestionClientes = gestionClientes;
        this.gestionPaquetes = gestionPaquetes;
        this.gestionPromocion = gestionPromocion;
        setLocationRelativeTo(null);
        cargarComboPaquetes();
        cargarComboPromociones();
        registrarEventos();
        habilitarPanel(pnlPasajeros,false);
    }
    
    private void registrarEventos() {
        btnbuscar.addActionListener(evt -> buscarReserva());
        btnnuevo.addActionListener(evt -> nuevaReserva());
        btncrear.addActionListener(evt -> crearReserva());
        btnmodificar.addActionListener(evt -> modificarReserva());
        btncancelar.addActionListener(evt -> cancelarReserva());
        btnAgregar.addActionListener(evt -> buscarCliente());
        btnconfirmar.addActionListener(evt -> confirmarReserva());
        btnSalir.addActionListener(evt -> dispose());
        cbopaquete.addActionListener(evt -> actualizarPrecio());
        cbopromocion.addActionListener(evt -> actualizarPrecio());
    }
    
    private void habilitarPanel(java.awt.Container panel, boolean habilitar) {
        panel.setEnabled(habilitar);
        for (java.awt.Component c : panel.getComponents()) {
            c.setEnabled(habilitar);
            if (c instanceof java.awt.Container) {
                habilitarPanel((java.awt.Container) c, habilitar);
            }
        }
    }
    
    private void cargarComboPaquetes() {
        cbopaquete.removeAllItems();
        PaquetesTuristicos[] paquetes = gestionPaquetes.getPaquetes();
        for (int i = 0; i < gestionPaquetes.getContador(); i++) {
            cbopaquete.addItem(paquetes[i].getCodigo() + " - " + paquetes[i].getNombre());
        }
        actualizarPrecio();
    }
    
    private void cargarComboPromociones() {
        cbopromocion.removeAllItems();
        cbopromocion.addItem("Ninguna");
        Promocion[] promociones = gestionPromocion.listarVigentes();
        for (Promocion p : promociones) {
            cbopromocion.addItem(
                    p.getCodigo() + " - " +
                    p.getNombre() + " (" +
                    p.getDescripcionDescuento() + ")"
            );
        }
        actualizarPrecio();
    }
    
    private void actualizarPrecio() {
        PaquetesTuristicos paquete = obtenerPaqueteSeleccionado();
        if (paquete == null) {
            return;
        }
        int adultos = 0;
        int menores = 0;
        try {
            adultos = Integer.parseInt(txtadultos.getText().trim());
        } catch (Exception e) {
        }
        try {
            menores = Integer.parseInt(txtmenores.getText().trim());
        } catch (Exception e) {
        }
        double precioOriginal = (adultos + menores) * paquete.getPrecioPorPersona();
        double totalPagar = precioOriginal;
        String descuento = "Ninguno";
        if (cbopromocion.getSelectedIndex() > 0) {

            String codigo = cbopromocion.getSelectedItem().toString().split(" - ")[0];

            Promocion promo = gestionPromocion.buscarPorCodigo(codigo);

            if (promo != null) {
                totalPagar = promo.aplicarDescuento(precioOriginal);
                descuento = promo.getDescripcionDescuento();
            }
        }
        lbltotal.setText("S/. " + String.format("%.2f", precioOriginal));
        lbldescuento.setText(descuento);
        lblpreciofinal.setText("S/. " + String.format("%.2f", totalPagar));
    }
    
    private PaquetesTuristicos obtenerPaqueteSeleccionado() {
        String seleccion = (String) cbopaquete.getSelectedItem();
        if (seleccion == null)
            return null;
        String codigo = seleccion.split(" - ")[0];
        return gestionPaquetes.buscarPorCodigo(codigo);
    }
    
    private void actualizarTablaClientes() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("DNI");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        if (reservaActual != null) {
            Cliente[] clientes = reservaActual.getClientes();
            for (int i = 0; i < reservaActual.getContadorClientes(); i++) {
                modelo.addRow(new Object[]{
                    clientes[i].getDni(),
                    clientes[i].getNombres(),
                    clientes[i].getApellidos()
                });
            }
        }
        jTable1.setModel(modelo);
    }
    
    private void nuevaReserva() {
        reservaActual = null;
        txtnumero.setText("");
        txtadultos.setText("1");
        txtmenores.setText("0");
        txtdni.setText("");
        lblcupos.setText("");
        lbltotal.setText("");
        lblEstado.setText("");
        lblfecha.setText("");
        jTable1.setModel(new DefaultTableModel());
        cargarComboPaquetes();
        habilitarPanel(pnlPasajeros,false);
        lblpasajeros.setText("0 / 0");
    }
    
    private void buscarCliente() {
        if (reservaActual == null) {
            JOptionPane.showMessageDialog(this, "Primero cree una reserva.");
            return;
        }
        if (reservaActual.getEstado().equals("CONFIRMADA")) {
            JOptionPane.showMessageDialog(this,
                    "La reserva ya está confirmada.");
            return;
        }
        String dni = txtdni.getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el DNI.");
            return;
        }
        Cliente cliente = gestionClientes.buscarPorDni(dni);
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
            return;
        }
        for (int i = 0; i < reservaActual.getContadorClientes(); i++) {
            if (reservaActual.getClientes()[i].getDni().equals(dni)) {
                JOptionPane.showMessageDialog(this, "El cliente ya fue agregado.");
                return;
            }
        }
        if (reservaActual.insertarCliente(cliente)) {
            JOptionPane.showMessageDialog(this, "Cliente agregado correctamente.");
            actualizarTablaClientes();
            txtdni.setText("");
            int total = reservaActual.getAdultos() + reservaActual.getMenores();
            int registrados = reservaActual.getContadorClientes();

            lblpasajeros.setText(registrados + " / " + total);
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo agregar el cliente.");
        }
    }
    
    private void buscarReserva() {
        String numero = txtnumero.getText().trim();
        if (numero.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el número de reserva.");
            return;
        }
        Reserva r = gestionReservas.buscarPorNumero(numero);
        if (r == null) {
            JOptionPane.showMessageDialog(this, "Reserva no encontrada.");
            return;
        }
        reservaActual = r;
        txtadultos.setText(String.valueOf(r.getAdultos()));
        txtmenores.setText(String.valueOf(r.getMenores()));
        lbltotal.setText("S/. " + r.getPrecioTotal());
        lblEstado.setText(r.getEstado());
        lblfecha.setText(r.getFechaReserva());
        actualizarTablaClientes();
        int total = r.getAdultos() + r.getMenores();
        int registrados = r.getContadorClientes();
        lblpasajeros.setText(registrados + " / " + total);
        habilitarPanel(pnlPasajeros, true);
        JOptionPane.showMessageDialog(this, "Reserva encontrada correctamente.");
    }
    
    private void crearReserva() {
        String numero = txtnumero.getText().trim();
        if (numero.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el número de reserva.");
            txtnumero.requestFocus();
            return;
        }
        if (gestionReservas.buscarPorNumero(numero) != null) {
            JOptionPane.showMessageDialog(this, "Ya existe una reserva con ese número.");
            txtnumero.requestFocus();
            return;
        }
        PaquetesTuristicos paquete = obtenerPaqueteSeleccionado();
        if (paquete == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un paquete.");
            return;
        }
        if (txtadultos.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la cantidad de adultos.");
            txtadultos.requestFocus();
            return;
        }
        if (txtmenores.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la cantidad de menores.");
            txtmenores.requestFocus();
            return;
        }
        int adultos;
        int menores;
        try {
            adultos = Integer.parseInt(txtadultos.getText().trim());
            menores = Integer.parseInt(txtmenores.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "La cantidad de adultos y menores debe ser un número entero.");
            return;
        }
        if (adultos < 0 || menores < 0) {
            JOptionPane.showMessageDialog(this,
                    "La cantidad de pasajeros no puede ser negativa.");
            return;
        }

        if (adultos + menores == 0) {
            JOptionPane.showMessageDialog(this,
                    "Debe registrar al menos un pasajero.");
            return;
        }
        reservaActual = new Reserva(numero, paquete, adultos, menores);
        double total = reservaActual.getPrecioTotal();
        if (cbopromocion.getSelectedIndex() > 0) {
            String codigoPromo = cbopromocion.getSelectedItem().toString().split(" - ")[0];
            Promocion promo = gestionPromocion.buscarPorCodigo(codigoPromo);

            if (promo != null) {
                total = promo.aplicarDescuento(total);
            }
        }
        reservaActual.setPrecioTotal(total);
        reservaActual.setAsesor(empleadoLogueado);
        if (gestionReservas.insertarReserva(reservaActual)) {
            lbltotal.setText("S/. " + reservaActual.getPrecioTotal());
            lblEstado.setText(reservaActual.getEstado());
            lblfecha.setText(reservaActual.getFechaReserva());
            JOptionPane.showMessageDialog(this, "Reserva creada correctamente.");
            habilitarPanel(pnlPasajeros, true);
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo crear la reserva.");    
        }
    }
        
    private void modificarReserva() {
        if (reservaActual.getEstado().equals("CONFIRMADA")) {
        JOptionPane.showMessageDialog(this,"No puede modificar una reserva confirmada.");
        return;
        }
        if (reservaActual.getEstado().equals("CANCELADA")) {
            JOptionPane.showMessageDialog(this,"La reserva está cancelada.");
            return;
        }
        if (reservaActual == null) {
            JOptionPane.showMessageDialog(this, "Busque una reserva.");
            return;
        }
        reservaActual.setAdultos(Integer.parseInt(txtadultos.getText()));
        reservaActual.setMenores(Integer.parseInt(txtmenores.getText()));
        lbltotal.setText("S/. " + reservaActual.getPrecioTotal());
        JOptionPane.showMessageDialog(this, "Reserva modificada.");
    }
    
    private void cancelarReserva() {
        if (reservaActual == null) {
            JOptionPane.showMessageDialog(this, "No hay reserva.");
            return;
        }
        reservaActual.cancelarReserva();
        lblEstado.setText(reservaActual.getEstado());
        JOptionPane.showMessageDialog(this, "Reserva cancelada.");
    }
    
    
    private void confirmarReserva() {
        if (reservaActual == null) {
            JOptionPane.showMessageDialog(this, "No existe reserva.");
            return;
        }
        int totalPasajeros = reservaActual.getAdultos() + reservaActual.getMenores();
        if (reservaActual.getContadorClientes() != totalPasajeros) {
            JOptionPane.showMessageDialog(this,"Debe registrar todos los pasajeros.");
            return;
        }
        if (reservaActual.calcularSaldoPendiente() > 0) {
            JOptionPane.showMessageDialog(this,"La reserva aún tiene saldo pendiente.");
            return;
        }
        if (reservaActual.confirmarReserva()) {
            lblEstado.setText(reservaActual.getEstado());
            JOptionPane.showMessageDialog(this,"Reserva confirmada.");
        } else {
            JOptionPane.showMessageDialog(this,"No hay cupo disponible.");
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblnombre = new javax.swing.JLabel();
        txtnumero = new javax.swing.JTextField();
        btnbuscar = new javax.swing.JButton();
        lblpreciofinal = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblpasaje = new javax.swing.JLabel();
        lblpaquete = new javax.swing.JLabel();
        cbopaquete = new javax.swing.JComboBox<>();
        lbladultos = new javax.swing.JLabel();
        txtadultos = new javax.swing.JTextField();
        lblmenores = new javax.swing.JLabel();
        txtmenores = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        btncrear = new javax.swing.JButton();
        lblpromo = new javax.swing.JLabel();
        btnmodificar = new javax.swing.JButton();
        cbopromocion = new javax.swing.JComboBox<>();
        lblcupos = new javax.swing.JLabel();
        lbprecio = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        lbdescuento = new javax.swing.JLabel();
        lbltotal = new javax.swing.JLabel();
        lbldescuento = new javax.swing.JLabel();
        lblfecha = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        pnlPasajeros = new javax.swing.JPanel();
        lblcliente = new javax.swing.JLabel();
        lbldni = new javax.swing.JLabel();
        txtdni = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnnuevo = new javax.swing.JButton();
        btncancelar = new javax.swing.JButton();
        btnconfirmar = new javax.swing.JButton();
        lblpasajeros = new javax.swing.JLabel();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Registro de Reservas");

        lblnombre.setText("Numero de Reservas");

        btnbuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/search.png"))); // NOI18N
        btnbuscar.setText("Buscar");

        jLabel5.setText("------------------------------------------------------------------------------------------------------------------");

        lblpasaje.setText("Paquete y pasajero");

        lblpaquete.setText("Paquete");

        cbopaquete.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));

        lbladultos.setText("Adultos");

        lblmenores.setText("Menores");

        jLabel3.setText("RESERVA");

        btncrear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/generarreporte.png"))); // NOI18N
        btncrear.setText("Crear Reserva");

        lblpromo.setText("Promocion");

        btnmodificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/modificar.png"))); // NOI18N
        btnmodificar.setText("Modificar");

        cbopromocion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguna..." }));

        lbprecio.setText("Precio total");

        lbdescuento.setText("Descuento");

        jLabel6.setText("Total a pagar");

        jLabel2.setText("Pasajeros del viaje");

        jLabel4.setText("------------------------------------------------------------------------------------------------------------------");

        lblcliente.setText("Clientes de la Reserva (Estos deben estar previamente registrados en Clientes )");

        lbldni.setText("Dni / Pasaporte");

        btnAgregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/search.png"))); // NOI18N
        btnAgregar.setText("Buscar y agregar");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        btnnuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/nuevo.png"))); // NOI18N
        btnnuevo.setText("Nuevo");

        btncancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/2-removebg-preview.png"))); // NOI18N
        btncancelar.setText("Cancelar Reserva");

        btnconfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/guardar.png"))); // NOI18N
        btnconfirmar.setText("Confirmar Reservas");

        javax.swing.GroupLayout pnlPasajerosLayout = new javax.swing.GroupLayout(pnlPasajeros);
        pnlPasajeros.setLayout(pnlPasajerosLayout);
        pnlPasajerosLayout.setHorizontalGroup(
            pnlPasajerosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPasajerosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPasajerosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPasajerosLayout.createSequentialGroup()
                        .addComponent(btnnuevo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btncancelar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnconfirmar)
                        .addGap(114, 114, 114))
                    .addGroup(pnlPasajerosLayout.createSequentialGroup()
                        .addGroup(pnlPasajerosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblcliente)
                            .addGroup(pnlPasajerosLayout.createSequentialGroup()
                                .addComponent(lbldni)
                                .addGap(18, 18, 18)
                                .addComponent(txtdni, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnAgregar)
                                .addGap(33, 33, 33)
                                .addComponent(lblpasajeros, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 428, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        pnlPasajerosLayout.setVerticalGroup(
            pnlPasajerosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPasajerosLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblcliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlPasajerosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbldni)
                    .addComponent(txtdni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregar)
                    .addComponent(lblpasajeros, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlPasajerosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnnuevo)
                    .addComponent(btncancelar)
                    .addComponent(btnconfirmar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/salirrr.png"))); // NOI18N
        btnSalir.setText("Salir");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblnombre)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtnumero, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnbuscar))
                    .addComponent(lblpasaje)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblpaquete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cbopaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblcupos, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel4)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(251, 251, 251)
                        .addComponent(lblpromo)
                        .addGap(18, 18, 18)
                        .addComponent(cbopromocion, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2)
                    .addComponent(jLabel5)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lbladultos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtadultos, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblmenores)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtmenores, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbprecio)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblfecha, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lbltotal, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(lbdescuento)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(87, 87, 87)
                        .addComponent(lbldescuento, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18)
                        .addComponent(lblpreciofinal, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(btncrear)
                        .addGap(32, 32, 32)
                        .addComponent(btnmodificar))
                    .addComponent(pnlPasajeros, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSalir)
                .addGap(137, 137, 137))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblnombre)
                    .addComponent(txtnumero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnbuscar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblpasaje)
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblpaquete)
                            .addComponent(cbopaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbopromocion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblpromo)))
                    .addComponent(lblcupos, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addGap(11, 11, 11)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbladultos)
                    .addComponent(txtadultos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblmenores)
                    .addComponent(txtmenores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(lblfecha, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lbprecio)
                        .addGap(19, 19, 19)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbdescuento)
                            .addComponent(lbldescuento, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(lblpreciofinal, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lbltotal, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btncrear)
                    .addComponent(btnmodificar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlPasajeros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSalir)
                .addContainerGap(494, Short.MAX_VALUE))
        );

        jScrollPane2.setViewportView(jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 471, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 868, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frmReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmReserva().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JButton btncancelar;
    private javax.swing.JButton btnconfirmar;
    private javax.swing.JButton btncrear;
    private javax.swing.JButton btnmodificar;
    private javax.swing.JButton btnnuevo;
    private javax.swing.JComboBox<String> cbopaquete;
    private javax.swing.JComboBox<String> cbopromocion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lbdescuento;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lbladultos;
    private javax.swing.JLabel lblcliente;
    private javax.swing.JLabel lblcupos;
    private javax.swing.JLabel lbldescuento;
    private javax.swing.JLabel lbldni;
    private javax.swing.JLabel lblfecha;
    private javax.swing.JLabel lblmenores;
    private javax.swing.JLabel lblnombre;
    private javax.swing.JLabel lblpaquete;
    private javax.swing.JLabel lblpasaje;
    private javax.swing.JLabel lblpasajeros;
    private javax.swing.JLabel lblpreciofinal;
    private javax.swing.JLabel lblpromo;
    private javax.swing.JLabel lbltotal;
    private javax.swing.JLabel lbprecio;
    private javax.swing.JPanel pnlPasajeros;
    private javax.swing.JTextField txtadultos;
    private javax.swing.JTextField txtdni;
    private javax.swing.JTextField txtmenores;
    private javax.swing.JTextField txtnumero;
    // End of variables declaration//GEN-END:variables
}
