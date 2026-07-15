/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.Cliente;
import gestion.GestionClientes;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Mili
 */
public class frmCliente extends javax.swing.JFrame {
    private GestionClientes gestionClientes;
    private boolean modoEdicion;
    /**
     * Creates new form frmCliente
     */
    public frmCliente() {
        initComponents();
        setLocationRelativeTo(null);
        gestionClientes = new GestionClientes();
        registrarEventos();
        cargarTabla();
        limpiarCampos();
    }
    
    public frmCliente(GestionClientes gestionClientes) {
            initComponents();
            setLocationRelativeTo(null);

            this.gestionClientes = gestionClientes;

            registrarEventos();
            cargarTabla();
            limpiarCampos();
        }
    
    private void registrarEventos() {
        btnbuscar.addActionListener(evt -> btnBuscarActionPerformed(evt));
        btnnuevo.addActionListener(evt -> btnNuevoActionPerformed(evt));
        btnguardar.addActionListener(evt -> btnGuardarActionPerformed(evt));
        btnmodificar.addActionListener(evt -> btnModificarActionPerformed(evt));
        btnEliminar.addActionListener(evt -> btnEliminarActionPerformed(evt));
        btnsalir.addActionListener(evt -> btnSalirActionPerformed(evt));
    }   
    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {
    limpiarCampos();
    }
    
    private void cargarTabla() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("DNI");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Fecha de nacimiento");
        modelo.addColumn("Nacionalidad");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Correo");
        

    Cliente[] clientes = gestionClientes.getClientes();

    for (int i = 0; i < gestionClientes.getContador(); i++) {

        Cliente c = clientes[i];

        modelo.addRow(new Object[]{
        c.getDni(),
        c.getNombres(),
        c.getApellidos(),
        c.getFechaNacimiento(),
        c.getNacionalidad(),
        c.getTelefono(),
        c.getCorreo()
    });
        }
        jTable1.setModel(modelo);
    }
    
    private void limpiarCampos() {

    txtdani.setText("");
    txtnombres.setText("");
    txtApellido.setText("");
    txtnacimiento.setText("");
    txtnacionalidad.setText("");
    txttelefono.setText("");
    txtcorreo.setText("");

    txtdani.setEnabled(true);
    txtdani.requestFocus();

    modoEdicion = false;
}
    
    private Cliente construirCliente() {

    return new Cliente(
        txtdani.getText().trim(),
        txtnombres.getText().trim(),
        txtApellido.getText().trim(),
        txtnacimiento.getText().trim(),
        txtnacionalidad.getText().trim(),
        txttelefono.getText().trim(),
        txtcorreo.getText().trim()
    );
    }
    
    
    private boolean validarCampos() {

    if (txtdani.getText().trim().isEmpty()
            || txtnombres.getText().trim().isEmpty()
            || txtApellido.getText().trim().isEmpty()
            || txtnacimiento.getText().trim().isEmpty()
            || txtnacionalidad.getText().trim().isEmpty()
            || txttelefono.getText().trim().isEmpty()
            || txtcorreo.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
        return false;
    }

    return true;
}
    
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {

    if (!validarCampos())
        return;

    Cliente nuevo = construirCliente();

    if (gestionClientes.insertarCliente(nuevo)) {

        JOptionPane.showMessageDialog(this,
                "Cliente registrado correctamente.");

        cargarTabla();
        limpiarCampos();

    } else {

        JOptionPane.showMessageDialog(this,
                "No se pudo registrar.");

    }

}
    
    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {

    Cliente c = gestionClientes.buscarPorDni(txtdani.getText().trim());

    if (c == null) {
        JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
        return;
    }

    txtnombres.setText(c.getNombres());
    txtApellido.setText(c.getApellidos());
    txttelefono.setText(c.getTelefono());
    txtcorreo.setText(c.getCorreo());
    txtnacimiento.setText(c.getFechaNacimiento());
    txtnacionalidad.setText(c.getNacionalidad());
    txtdani.setEnabled(false);

    new gestion.GestionReserva().actualizarCategoriaCliente(c);
    JOptionPane.showMessageDialog(this, "Categoria del cliente: " + c.getCategoria());

    modoEdicion = true;
    }
    
    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {

    if (!modoEdicion) {

        JOptionPane.showMessageDialog(this,
                "Primero busque un cliente.");

        return;
    }

    boolean exito = gestionClientes.modificarCliente(
        txtdani.getText().trim(),
        txtnombres.getText().trim(),
        txtApellido.getText().trim(),
        txtnacimiento.getText().trim(),
        txtnacionalidad.getText().trim(),
        txttelefono.getText().trim(),
        txtcorreo.getText().trim()
    );

    if (exito) {

        JOptionPane.showMessageDialog(this,
                "Cliente actualizado.");

        cargarTabla();
        limpiarCampos();

    }

}
    
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {

    if (gestionClientes.eliminarCliente(txtdani.getText().trim())) {

        JOptionPane.showMessageDialog(this,
                "Cliente eliminado.");

        cargarTabla();
        limpiarCampos();

    } else {

        JOptionPane.showMessageDialog(this,
                "Cliente no encontrado.");

    }

}
    
    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {

    dispose();

}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lbldni = new javax.swing.JLabel();
        txtdani = new javax.swing.JTextField();
        lblnombres = new javax.swing.JLabel();
        txtnombres = new javax.swing.JTextField();
        lblapellidos = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lbltelefono = new javax.swing.JLabel();
        txttelefono = new javax.swing.JTextField();
        lblcorreo = new javax.swing.JLabel();
        txtcorreo = new javax.swing.JTextField();
        lblnacionalidad = new javax.swing.JLabel();
        txtnacionalidad = new javax.swing.JTextField();
        btnnuevo = new javax.swing.JButton();
        btnguardar = new javax.swing.JButton();
        btnmodificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnsalir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnbuscar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txtnacimiento = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Mantenimiento de Clientes");

        lbldni.setText("DNI / Pasaporte");

        lblnombres.setText("Nombres");

        lblapellidos.setText("Apellidos");

        lbltelefono.setText("Telefono");

        lblcorreo.setText("Correo");

        lblnacionalidad.setText("Nacionalidad");

        btnnuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/nuevo.png"))); // NOI18N
        btnnuevo.setText("Nuevo");

        btnguardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/guardar.png"))); // NOI18N
        btnguardar.setText("Guardar");

        btnmodificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/modificar.png"))); // NOI18N
        btnmodificar.setText("Modificar");

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/delete_remove.png"))); // NOI18N
        btnEliminar.setText("Eliminar");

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
        jScrollPane1.setViewportView(jTable1);

        btnbuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/search.png"))); // NOI18N
        btnbuscar.setText("Buscar");

        jLabel2.setText("Fecha de nacimiento");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(btnEliminar)
                        .addGap(67, 67, 67)
                        .addComponent(btnsalir))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(btnnuevo)
                        .addGap(36, 36, 36)
                        .addComponent(btnguardar))
                    .addComponent(lblnacionalidad)
                    .addComponent(lblapellidos)
                    .addComponent(lblnombres)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbldni)
                            .addComponent(lblcorreo)
                            .addComponent(lbltelefono)
                            .addComponent(jLabel2))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(btnmodificar)
                                    .addComponent(txtcorreo, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txttelefono, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtApellido, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtnombres, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtdani, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnbuscar))
                                    .addComponent(txtnacimiento, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtnacionalidad, javax.swing.GroupLayout.Alignment.LEADING)))))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 413, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbldni)
                    .addComponent(txtdani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnbuscar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblnombres)
                    .addComponent(txtnombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblapellidos)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtnacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbltelefono))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtcorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblcorreo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtnacionalidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblnacionalidad))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnnuevo)
                    .addComponent(btnguardar)
                    .addComponent(btnmodificar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnsalir)
                    .addComponent(btnEliminar))
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(frmCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (InstantiationException ex) {
        java.util.logging.Logger.getLogger(frmCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (IllegalAccessException ex) {
        java.util.logging.Logger.getLogger(frmCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(frmCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new frmCliente().setVisible(true);
        }
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JButton btnguardar;
    private javax.swing.JButton btnmodificar;
    private javax.swing.JButton btnnuevo;
    private javax.swing.JButton btnsalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblapellidos;
    private javax.swing.JLabel lblcorreo;
    private javax.swing.JLabel lbldni;
    private javax.swing.JLabel lblnacionalidad;
    private javax.swing.JLabel lblnombres;
    private javax.swing.JLabel lbltelefono;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtcorreo;
    private javax.swing.JTextField txtdani;
    private javax.swing.JTextField txtnacimiento;
    private javax.swing.JTextField txtnacionalidad;
    private javax.swing.JTextField txtnombres;
    private javax.swing.JTextField txttelefono;
    // End of variables declaration//GEN-END:variables
}
