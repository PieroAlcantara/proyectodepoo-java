/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;
import clases.Cliente;
import clases.Pago;
import clases.Reserva;
import gestion.GestionReserva;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Mili
 */
public class frmPago extends javax.swing.JFrame {
    private GestionReserva gestionReserva;

public frmPago(GestionReserva gestionReserva) {
    initComponents();
    setLocationRelativeTo(null);
    this.gestionReserva = gestionReserva;
    registrarEventos();
    cargarComboReservas();
    limpiarCampos();
    cargarTablaPagos();
}
private Reserva reservaSeleccionada;

private boolean modoEdicion = false;


    public frmPago() {
        initComponents();
        setLocationRelativeTo(null);
        gestionReserva = new GestionReserva();
        registrarEventos();
        cargarComboReservas();
    }
    
    private void registrarEventos() {
        btnbuscar.addActionListener(evt -> buscarReserva());
        btnregistrar.addActionListener(evt -> registrarPago());
        btnnuevo.addActionListener(evt -> limpiarCampos());
        btnsalir.addActionListener(evt -> dispose());
    }
    
    
    private void limpiarCampos() {
        txtmonto.setText("");
        lblclientes.setText("");
        lblpaqtes.setText("");
        lblprecio.setText("");
        lblpagad.setText("");
        lblsaldo.setText("");
        lblestad.setText("");
        lblfecha.setText("");
        reservaSeleccionada = null;
    }
    
    private void cargarComboReservas() {
        cboReserva.removeAllItems();
        cboReserva.addItem("Seleccione...");
        Reserva[] reservas = gestionReserva.getReservas();
        for (int i = 0; i < gestionReserva.getContador(); i++) {

            cboReserva.addItem(reservas[i].getNumeroReserva());
    }
}
    private void buscarReserva() {
        if (cboReserva.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this,"Seleccione una reserva.");
            return;
        }
        String numero = cboReserva.getSelectedItem().toString();
        reservaSeleccionada = gestionReserva.buscarPorNumero(numero);
        if (reservaSeleccionada == null) {
            JOptionPane.showMessageDialog(this,"Reserva no encontrada.");
            return;
        }
        actualizarDatosReserva();
    }
    
    private void actualizarDatosReserva() {
        Cliente cliente = reservaSeleccionada.getClientes()[0];
        if (cliente != null) {
            lblclientes.setText(cliente.getNombres()+ " "+ cliente.getApellidos());
        } else {
            lblclientes.setText("Sin cliente");
        }
        lblpaqtes.setText(reservaSeleccionada.getPaquete().getNombre());
        lblprecio.setText("S/. "+ reservaSeleccionada.getPrecioTotal());
        lblpagad.setText("S/. "+ reservaSeleccionada.calcularTotalPagado());
        lblsaldo.setText("S/. "+ reservaSeleccionada.calcularSaldoPendiente());
        lblestad.setText(reservaSeleccionada.getEstado());
        lblfecha.setText(reservaSeleccionada.getFechaReserva());
        cargarTablaPagos();

    }
    
   
    private void cargarTablaPagos() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID Pago");
        modelo.addColumn("Monto");
        modelo.addColumn("Método");
        modelo.addColumn("Tipo");
        modelo.addColumn("Fecha");
        modelo.addColumn("Estado");

        if (reservaSeleccionada != null) {
            for (int i = 0; i < reservaSeleccionada.getContadorPagos(); i++) {
                Pago p = reservaSeleccionada.getPagos()[i];
                modelo.addRow(new Object[]{
                    p.getIdPago(),
                    "S/. " + String.format("%.2f", p.getMonto()),
                    p.getMetodoPago(),
                    p.getTipoPago(),
                    p.getFechaPago(),
                    p.getEstado()
                });
            }
        }
        jTable1.setModel(modelo);
    }
    
    private void registrarPago() {
        if (!validarCampos()) {
            return;
        }
        if (reservaSeleccionada == null) {
            JOptionPane.showMessageDialog(this,"Primero busque una reserva.");
            return;
        }
        if (txtmonto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,"Ingrese el monto.");
            txtmonto.requestFocus();
            return;
        }
        double monto;
        try {
            monto = Double.parseDouble(txtmonto.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,"Monto inválido.");
            txtmonto.requestFocus();
            return;
        }
        double saldo = reservaSeleccionada.calcularSaldoPendiente();
        if (saldo == 0) {
            JOptionPane.showMessageDialog(this,"Esta reserva ya fue pagada completamente.");
            return;
        }
        if (monto > saldo) {

            JOptionPane.showMessageDialog(this,"El monto ingresado supera el saldo pendiente.\n\n"
                    + "Saldo pendiente: S/. " + saldo);
            txtmonto.requestFocus();
            return;
        }
        String metodo = cbometodo.getSelectedItem().toString();
        String tipo;
        if (monto == saldo) {
            tipo = "SALDO";
        } else {
            tipo = "ADELANTO";
        }
        String codigo = "PAG-" + (reservaSeleccionada.getContadorPagos() + 1);
        Pago pago = new Pago(codigo, monto, metodo, tipo);
        pago.setEstado("COMPLETADO");
        if (reservaSeleccionada.insertarPago(pago)) {
            cargarDatosReserva();
            cargarTablaPagos();
            txtmonto.setText("");
            if (reservaSeleccionada.calcularSaldoPendiente() == 0) {
                int opcion = JOptionPane.showConfirmDialog(
                        this,
                        "Pago registrado correctamente.\n\n"
                        + "La reserva ha sido pagada completamente.\n\n"
                        + "¿Desea generar el voucher?",
                        "Pago Completado",
                        JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    generarVoucher();
                }
            } else {
                JOptionPane.showMessageDialog(this,"Pago registrado correctamente.");
            }
        } else {
            JOptionPane.showMessageDialog(this,"No se pudo registrar el pago.");
        }
    }
    
    
    private void cargarDatosReserva() {
        Cliente cliente = reservaSeleccionada.getClientes()[0];
        if(cliente != null){
            lblclientes.setText(cliente.getNombres() + " " + cliente.getApellidos());
        }else{
            lblclientes.setText("-");
        }
        lblpaqtes.setText(reservaSeleccionada.getPaquete().getNombre());
        lblprecio.setText(String.format("S/. %.2f",
                        reservaSeleccionada.getPrecioTotal()));
        lblpagad.setText(
                String.format("S/. %.2f",
                        reservaSeleccionada.calcularTotalPagado()));
        lblsaldo.setText(
                String.format("S/. %.2f",
                        reservaSeleccionada.calcularSaldoPendiente()));
        lblestado.setText(reservaSeleccionada.getEstado());
        lblfecha.setText(reservaSeleccionada.getFechaReserva());
    }
      
    
    private boolean validarCampos() {
        if (reservaSeleccionada == null) {
            JOptionPane.showMessageDialog(this,"Seleccione una reserva.");
            return false;
        }
        if (txtmonto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el monto.");
            txtmonto.requestFocus();
            return false;
        }
        try {
            double monto = Double.parseDouble(txtmonto.getText());
            if (monto <= 0) {
                JOptionPane.showMessageDialog(this,"El monto debe ser mayor a cero.");
                txtmonto.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,"Ingrese un monto válido.");
            txtmonto.requestFocus();
            return false;
        }
        if (cbometodo.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un método de pago.");
            return false;
        }
        return true;
    }
    
    
    private String generarCodigoPago() {
        return "PAG-" + System.currentTimeMillis();
    }
    
    private void generarVoucher() {
        if (reservaSeleccionada == null) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una reserva.");
            return;
        }
        frmVoucher frm = new frmVoucher(reservaSeleccionada);
        frm.setVisible(true);
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lblreserva = new javax.swing.JLabel();
        cboReserva = new javax.swing.JComboBox<>();
        lblmetodo = new javax.swing.JLabel();
        cbometodo = new javax.swing.JComboBox<>();
        lblPrecio = new javax.swing.JLabel();
        lblfecha = new javax.swing.JLabel();
        lblestad = new javax.swing.JLabel();
        btnbuscar = new javax.swing.JButton();
        btnnuevo = new javax.swing.JButton();
        btnregistrar = new javax.swing.JButton();
        btnsalir = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        lblclientes = new javax.swing.JLabel();
        lblpaquetes = new javax.swing.JLabel();
        lblpaqtes = new javax.swing.JLabel();
        lblprecio = new javax.swing.JLabel();
        lblpagado = new javax.swing.JLabel();
        lblpagad = new javax.swing.JLabel();
        lblSaldo = new javax.swing.JLabel();
        lblsaldo = new javax.swing.JLabel();
        lblmonto = new javax.swing.JLabel();
        txtmonto = new javax.swing.JTextField();
        lblestado = new javax.swing.JLabel();
        lblfehc = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Registro de Pagos");

        lblreserva.setText("Nº de Reserva");

        cboReserva.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", " " }));

        lblmetodo.setText("Metodo de pago");

        cbometodo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Efectivo", "Tarjeta de Crédito", "Tarjeta de Débito", "Transferencia", "Yape", "Plin" }));

        lblPrecio.setText("Precio Total");

        lblfecha.setText("Fecha de pago");

        lblestad.setText("RESERVA");

        btnbuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/search.png"))); // NOI18N
        btnbuscar.setText("Buscar");

        btnnuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/nuevo.png"))); // NOI18N
        btnnuevo.setText("Nuevo");

        btnregistrar.setText("Resgistrar pago");

        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/salirrr.png"))); // NOI18N
        btnsalir.setText("Salir");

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
        jScrollPane2.setViewportView(jTable1);

        jLabel2.setText("Cliente");

        lblpaquetes.setText("Paquetes");

        lblpagado.setText("Total pagado");

        lblSaldo.setText("Saldo Pendiente");

        lblmonto.setText("Monto");

        lblestado.setToolTipText("");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(btnnuevo)
                        .addGap(59, 59, 59)
                        .addComponent(btnsalir))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblreserva)
                                    .addComponent(lblPrecio)
                                    .addComponent(jLabel2)
                                    .addComponent(lblpaquetes)
                                    .addComponent(lblpagado)
                                    .addComponent(lblSaldo))
                                .addGap(34, 34, 34)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblpagad, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(lblclientes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(cboReserva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(28, 28, 28)
                                            .addComponent(btnbuscar))
                                        .addComponent(lblpaqtes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblprecio, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(lblsaldo, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblmonto)
                                .addGap(18, 18, 18)
                                .addComponent(txtmonto, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblmetodo)
                                .addGap(18, 18, 18)
                                .addComponent(cbometodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblestad)
                                    .addComponent(lblfecha))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblfehc, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblestado, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnregistrar)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 373, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel1)
                        .addGap(13, 13, 13)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblreserva)
                            .addComponent(cboReserva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnbuscar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addComponent(lblclientes, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblpaquetes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblpaqtes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPrecio)
                    .addComponent(lblprecio, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblpagado)
                    .addComponent(lblpagad, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblSaldo)
                    .addComponent(lblsaldo, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblmonto)
                    .addComponent(txtmonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblmetodo)
                    .addComponent(cbometodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblestado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblestad))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblfecha)
                    .addComponent(lblfehc, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(btnregistrar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 116, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnsalir)
                    .addComponent(btnnuevo))
                .addGap(26, 26, 26))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new frmPago().setVisible(true);
        }
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnbuscar;
    private javax.swing.JButton btnnuevo;
    private javax.swing.JButton btnregistrar;
    private javax.swing.JButton btnsalir;
    private javax.swing.JComboBox<String> cboReserva;
    private javax.swing.JComboBox<String> cbometodo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblSaldo;
    private javax.swing.JLabel lblclientes;
    private javax.swing.JLabel lblestad;
    private javax.swing.JLabel lblestado;
    private javax.swing.JLabel lblfecha;
    private javax.swing.JLabel lblfehc;
    private javax.swing.JLabel lblmetodo;
    private javax.swing.JLabel lblmonto;
    private javax.swing.JLabel lblpagad;
    private javax.swing.JLabel lblpagado;
    private javax.swing.JLabel lblpaqtes;
    private javax.swing.JLabel lblpaquetes;
    private javax.swing.JLabel lblprecio;
    private javax.swing.JLabel lblreserva;
    private javax.swing.JLabel lblsaldo;
    private javax.swing.JTextField txtmonto;
    // End of variables declaration//GEN-END:variables
}
