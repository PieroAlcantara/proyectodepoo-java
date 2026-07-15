/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import javax.swing.JOptionPane;
import java.time.format.DateTimeParseException;
import clases.DescuentoPorcentaje;
import clases.DescuentoMontoFijo;    
import clases.DescuentoTemporada;    
import clases.Promocion;
import gestion.GestionPromocion;
/**
 *
 * @author Mili
 */
public class frmPromocion extends javax.swing.JFrame {
        private GestionPromocion gestionPromocion;
        private boolean modoEdicion;
    /**
     * Creates new form frmPromocion
     */
    public frmPromocion() {
        initComponents();
        registrarEventos();
        cargarTabla();
        modoEdicion = false;
        setLocationRelativeTo(null);
    }
    public frmPromocion(GestionPromocion gestionPromocion) {
        initComponents();
        this.gestionPromocion = gestionPromocion;
        registrarEventos();
        cargarTabla();
        setLocationRelativeTo(null);
    }
    private void registrarEventos() {
        btnBuscar.addActionListener(evt -> btnBuscarActionPerformed(evt));
        btnNuevo.addActionListener(evt -> btnNuevoActionPerformed(evt));
        btnGuardar.addActionListener(evt -> btnGuardarActionPerformed(evt));
        btnmodificar.addActionListener(evt -> btnModificarActionPerformed(evt));
        btneliminar.addActionListener(evt -> btnEliminarActionPerformed(evt));
        btnsalir.addActionListener(evt -> btnSalirActionPerformed(evt));
    }
    private void cargarTabla() {
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel();
        modelo.addColumn("Codigo");
        modelo.addColumn("Nombre");
        modelo.addColumn("Descuento");
        modelo.addColumn("Fecha Inicio");
        modelo.addColumn("Fecha Fin");
        modelo.addColumn("Estado");

        Promocion[] promociones = gestionPromocion.getPromociones();
        for (int i = 0; i < gestionPromocion.getContador(); i++) {
            Promocion p = promociones[i];

            
            String valorDescuento = "";
            if (p instanceof DescuentoPorcentaje) {
                valorDescuento = ((DescuentoPorcentaje) p).getPorcentaje() + "%";
            } else if (p instanceof DescuentoMontoFijo) {
                valorDescuento = "S/. " + ((DescuentoMontoFijo) p).getMontoFijo();
            } else if (p instanceof DescuentoTemporada) {
                valorDescuento = ((DescuentoTemporada) p).getTemporada() + " - " + 
                                 ((DescuentoTemporada) p).getPorcentaje() + "%";
            }

            modelo.addRow(new Object[]{
                p.getCodigo(), 
                p.getNombre(), 
                valorDescuento,    
                p.getFechaInicio(), 
                p.getFechaFin(), 
                p.getEstado()
            });
        }
        jTable1.setModel(modelo);
    }

    private void limpiarCampos() {
        txtcodigo.setText("");
        txtnombre.setText("");
        txtdescripcion.setText("");
        txtdescuento.setText("");
        txtinico.setText("");
        txtfin.setText("");
        lblEstado.setText("");
        txtcodigo.setEnabled(true);
        modoEdicion = false;
    }

    private boolean validarCampos() {
        if (txtcodigo.getText().trim().isEmpty()
                || txtnombre.getText().trim().isEmpty()
                || txtdescuento.getText().trim().isEmpty()
                || txtinico.getText().trim().isEmpty()
                || txtfin.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,"Código, nombre, descuento y fechas son obligatorios.");
            return false;
        }
        return true;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        lblpromocion = new javax.swing.JLabel();
        lblcodigo = new javax.swing.JLabel();
        txtcodigo = new javax.swing.JTextField();
        lblnombre = new javax.swing.JLabel();
        txtnombre = new javax.swing.JTextField();
        lbldescripcion = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtdescripcion = new javax.swing.JTextArea();
        lbldescuento = new javax.swing.JLabel();
        txtdescuento = new javax.swing.JTextField();
        lblinciio = new javax.swing.JLabel();
        txtinico = new javax.swing.JTextField();
        lblfin = new javax.swing.JLabel();
        txtfin = new javax.swing.JTextField();
        lblestado = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnmodificar = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();
        btnsalir = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        lblEstado = new javax.swing.JLabel();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblpromocion.setText("Mantenimiento de Promociones");

        lblcodigo.setText("Codigo");

        lblnombre.setText("Nombre");

        lbldescripcion.setText("Descripcion");

        txtdescripcion.setColumns(20);
        txtdescripcion.setRows(5);
        jScrollPane1.setViewportView(txtdescripcion);

        lbldescuento.setText("Descuento (%)");

        lblinciio.setText("Fecha de inicio");

        lblfin.setText("Fecha de fin");

        lblestado.setText("Estado");

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/search.png"))); // NOI18N
        btnBuscar.setText("Buscar");

        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/nuevo.png"))); // NOI18N
        btnNuevo.setText("Nuevo");

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/guardar.png"))); // NOI18N
        btnGuardar.setText("Guardar");

        btnmodificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/modificar.png"))); // NOI18N
        btnmodificar.setText("Modificar");

        btneliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/delete_remove.png"))); // NOI18N
        btneliminar.setText("Eliminar");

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addComponent(btneliminar)
                .addGap(63, 63, 63)
                .addComponent(btnsalir)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnNuevo)
                                .addGap(39, 39, 39)
                                .addComponent(btnGuardar))
                            .addComponent(lbldescripcion)
                            .addComponent(lblnombre))
                        .addContainerGap(183, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblcodigo)
                        .addGap(51, 51, 51)
                        .addComponent(lblpromocion)
                        .addGap(0, 168, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addComponent(lbldescuento)
                                                .addGap(38, 38, 38))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(lblinciio)
                                                .addGap(36, 36, 36)))
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(lblfin)
                                            .addGap(51, 51, 51)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblestado)
                                        .addGap(80, 80, 80)))
                                .addGap(44, 44, 44)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(btnmodificar)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 242, Short.MAX_VALUE)
                                    .addComponent(txtnombre)
                                    .addComponent(txtdescuento)
                                    .addComponent(txtinico)
                                    .addComponent(txtfin)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtcodigo)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnBuscar))
                                    .addComponent(lblEstado, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(26, 26, 26))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblpromocion)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblcodigo)
                    .addComponent(txtcodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblnombre)
                    .addComponent(txtnombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbldescripcion)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtdescuento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbldescuento))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblinciio)
                    .addComponent(txtinico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblfin)
                    .addComponent(txtfin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblestado, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE)
                    .addComponent(lblEstado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(btnGuardar)
                    .addComponent(btnmodificar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btneliminar)
                    .addComponent(btnsalir))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        String codigo = txtcodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un codigo para buscar.");
            return;
        }
        Promocion encontrada = gestionPromocion.buscarPorCodigo(codigo);
        if (encontrada == null) {
            JOptionPane.showMessageDialog(this, "No se encontro una promocion con ese codigo.");
            return;
        }
        txtnombre.setText(encontrada.getNombre());
        txtdescripcion.setText(encontrada.getDescripcion()); // ✅ Usa getDescripcion()
        txtinico.setText(encontrada.getFechaInicio());
        txtfin.setText(encontrada.getFechaFin());

        
        if (encontrada instanceof DescuentoPorcentaje) {
            double porcentaje = ((DescuentoPorcentaje) encontrada).getPorcentaje();
            txtdescuento.setText(String.valueOf(porcentaje));
        } else if (encontrada instanceof DescuentoMontoFijo) {
            double monto = ((DescuentoMontoFijo) encontrada).getMontoFijo();
            txtdescuento.setText(String.valueOf(monto));
        } else if (encontrada instanceof DescuentoTemporada) {
            double porcentaje = ((DescuentoTemporada) encontrada).getPorcentaje();
            txtdescuento.setText(String.valueOf(porcentaje));
        }

        
        lblestado.setText(encontrada.getEstado());

        txtcodigo.setEnabled(false);
        modoEdicion = true;
    }

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {
        limpiarCampos();
    }

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {

        if (!validarCampos()) {
            return;
        }

        double porcentaje;

        try {
            porcentaje = Double.parseDouble(txtdescuento.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El descuento debe ser un número (ej. 15).");
            return;
        }

        try {
            java.time.LocalDate.parse(txtinico.getText().trim());
            java.time.LocalDate.parse(txtfin.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Las fechas deben tener el formato aaaa-mm-dd.");
            return;
        }

        Promocion nueva = new DescuentoPorcentaje(
            txtcodigo.getText().trim(),
            txtnombre.getText().trim(),
            txtdescripcion.getText().trim(),
            txtinico.getText().trim(),
            txtfin.getText().trim(),
            porcentaje
        );

        boolean exito = gestionPromocion.insertarPromocion(nueva);

        if (exito) {
            JOptionPane.showMessageDialog(this,
                    "Promoción registrada correctamente.");
            cargarTabla();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Ya existe una promoción con ese código o la lista está llena.");
        }

    }

private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {

    if (!validarCampos()) {
        return;
    }

    if (!modoEdicion) {
        JOptionPane.showMessageDialog(this, "Primero busque una promoción existente.");
        return;
    }

    double porcentaje;

    try {
        porcentaje = Double.parseDouble(txtdescuento.getText().trim());
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "El descuento debe ser un número (ej. 15).");
        return;
    }

    try {
        java.time.LocalDate.parse(txtinico.getText().trim());
        java.time.LocalDate.parse(txtfin.getText().trim());
    } catch (DateTimeParseException ex) {
        JOptionPane.showMessageDialog(this, "Las fechas deben tener el formato aaaa-mm-dd (ej. 2026-07-01).");
        return;
    }

    boolean exito = gestionPromocion.modificarPromocion(
            txtnombre.getText().trim(),
            txtcodigo.getText().trim(),
            txtdescripcion.getText().trim(),
            txtinico.getText().trim(),
            txtfin.getText().trim(),
            porcentaje
    );

    if (exito) {
        JOptionPane.showMessageDialog(this, "Promoción actualizada correctamente.");
        cargarTabla();
        limpiarCampos();
    } else {
        JOptionPane.showMessageDialog(this, "No se pudo actualizar la promoción.");
    }

}

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        String codigo = txtcodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese o busque el codigo de la promocion a eliminar.");
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "Esta seguro de eliminar esta promocion?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        boolean exito = gestionPromocion.eliminarPromocion(codigo);
        if (exito) {
            JOptionPane.showMessageDialog(this, "Promocion eliminada.");
            cargarTabla();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro la promocion.");
        }
    }

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }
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
            java.util.logging.Logger.getLogger(frmPromocion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmPromocion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmPromocion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmPromocion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmPromocion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnmodificar;
    private javax.swing.JButton btnsalir;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblcodigo;
    private javax.swing.JLabel lbldescripcion;
    private javax.swing.JLabel lbldescuento;
    private javax.swing.JLabel lblestado;
    private javax.swing.JLabel lblfin;
    private javax.swing.JLabel lblinciio;
    private javax.swing.JLabel lblnombre;
    private javax.swing.JLabel lblpromocion;
    private javax.swing.JTextField txtcodigo;
    private javax.swing.JTextArea txtdescripcion;
    private javax.swing.JTextField txtdescuento;
    private javax.swing.JTextField txtfin;
    private javax.swing.JTextField txtinico;
    private javax.swing.JTextField txtnombre;
    // End of variables declaration//GEN-END:variables
}
