/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;
import clases.*;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Mili
 */
public class frmVoucher extends javax.swing.JFrame {
    private Reserva reserva;
    /**
     * Creates new form frmVoucher
     */
    // Constructor vacío (sin hacer nada)
    public frmVoucher() {
        initComponents();
        setLocationRelativeTo(null);
    }

    
    public frmVoucher(Reserva reservaSeleccionada) {
        initComponents();
        this.reserva = reservaSeleccionada;   
        setLocationRelativeTo(null);
        cargarDatos();                        
    }



    private void cargarDatos() {
        if (reserva == null) {
            JOptionPane.showMessageDialog(this, "No hay reserva seleccionada.");
            return;
        }

        
        txtvoucher.setText("VCH-" + System.currentTimeMillis());
        txtreserva.setText(reserva.getNumeroReserva());

        
        if (reserva.getContadorClientes() > 0) {
            Cliente c = reserva.getClientes()[0];
            txtcliente.setText(c.getNombres() + " " + c.getApellidos());
            txtdocumento.setText(c.getDni());
        }

        
        PaquetesTuristicos paq = reserva.getPaquete();
        txtpaquete.setText(paq.getNombre());

        
        String destinos = "";
        for (int i = 0; i < paq.getContadorDestinos(); i++) {
            if (paq.getDestinos()[i] != null) {
                if (i > 0) destinos += ", ";
                destinos += paq.getDestinos()[i].getNombre();
            }
        }
        txtdestino.setText(destinos.isEmpty() ? "No especificado" : destinos);

        
        txtsalida.setText(paq.getFechaSalida());
        txtretorno.setText(paq.getFechaRetorno());

        
        txtadulto.setText(String.valueOf(reserva.getAdultos()));
        txtmenores.setText(String.valueOf(reserva.getMenores()));

        
        StringBuilder servicios = new StringBuilder();

        for (int i = 0; i < paq.getContadorServicios(); i++) {

            if (paq.getServicios()[i] != null) {

                servicios.append("• ")
                         .append(paq.getServicios()[i].getTipoServicio())
                         .append(": ")
                         .append(paq.getServicios()[i].getDescripcion())
                         .append("\n");

            }
        }

        if (servicios.length() == 0) {
            servicios.append("No se registraron servicios incluidos.");
        }

        jTextArea1.setText(servicios.toString());
        if (servicios.length() == 0) {
            servicios.append("No se registraron servicios incluidos.");
        }
        jTextArea1.setText(servicios.toString());

        
        String metodo = "";
        if (reserva.getContadorPagos() > 0) {
            Pago ultimoPago = reserva.getPagos()[reserva.getContadorPagos() - 1];
            metodo = ultimoPago.getMetodoPago();
        }
        txtmetodo.setText(metodo.isEmpty() ? "No registrado" : metodo);

        
        txtmonto.setText("S/. " + String.format("%.2f", reserva.getPrecioTotal()));

        
        double totalPagado = 0;
        for (int i = 0; i < reserva.getContadorPagos(); i++) {
            totalPagado += reserva.getPagos()[i].getMonto();
        }
        txtmontopagso.setText("S/. " + String.format("%.2f", totalPagado));

        
        txtestado.setText(reserva.getEstado());

        
        deshabilitarCampos();
    }

    private void deshabilitarCampos() {
        Component[] componentes = getContentPane().getComponents();
        for (Component c : componentes) {
            if (c instanceof JTextField) {
                ((JTextField) c).setEditable(false);
            }
            if (c instanceof JTextArea) {
                ((JTextArea) c).setEditable(false);
            }
        }
        
        if (jScrollPane1.getViewport().getView() instanceof JTextArea) {
            ((JTextArea) jScrollPane1.getViewport().getView()).setEditable(false);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtreserva = new javax.swing.JTextField();
        lblvoucher = new javax.swing.JLabel();
        txtvoucher = new javax.swing.JTextField();
        lblcliente = new javax.swing.JLabel();
        txtcliente = new javax.swing.JTextField();
        lbldoucmento = new javax.swing.JLabel();
        txtdocumento = new javax.swing.JTextField();
        lblpaquete = new javax.swing.JLabel();
        txtpaquete = new javax.swing.JTextField();
        lbldestino = new javax.swing.JLabel();
        txtdestino = new javax.swing.JTextField();
        lblsalida = new javax.swing.JLabel();
        txtsalida = new javax.swing.JTextField();
        lblretorno = new javax.swing.JLabel();
        txtretorno = new javax.swing.JTextField();
        lblaultos = new javax.swing.JLabel();
        txtadulto = new javax.swing.JTextField();
        lblmenores = new javax.swing.JLabel();
        txtmenores = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        lblmetodo = new javax.swing.JLabel();
        txtmetodo = new javax.swing.JTextField();
        lblmonto = new javax.swing.JLabel();
        txtmonto = new javax.swing.JTextField();
        lblmontopagado = new javax.swing.JLabel();
        txtmontopagso = new javax.swing.JTextField();
        lblestado = new javax.swing.JLabel();
        txtestado = new javax.swing.JTextField();
        btnimprimir = new javax.swing.JButton();
        btncerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Voucher de reserva turistica");

        jLabel2.setText("Nº de reserva");

        lblvoucher.setText("Nº voucher");

        lblcliente.setText("Cliente");

        lbldoucmento.setText("Documento");

        lblpaquete.setText("Paquete");

        lbldestino.setText("Destino");

        lblsalida.setText("Fecha de Salida");

        lblretorno.setText("Fecha de retorno");

        lblaultos.setText("Adultos");

        lblmenores.setText("Menores");

        jLabel3.setText("SERVICIOS INCLUIDOS");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        lblmetodo.setText("Metodo de pago");

        lblmonto.setText("Monto total");

        lblmontopagado.setText("Monto pagado");

        lblestado.setText("Estado");

        btnimprimir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/imprimir.png"))); // NOI18N
        btnimprimir.setText("Imprimir");
        btnimprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnimprimirActionPerformed(evt);
            }
        });

        btncerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/2-removebg-preview.png"))); // NOI18N
        btncerrar.setText("Cerrar");
        btncerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(lblvoucher)
                            .addComponent(lblcliente)
                            .addComponent(lbldoucmento)
                            .addComponent(lblpaquete)
                            .addComponent(lbldestino)
                            .addComponent(lblsalida)
                            .addComponent(lblretorno)
                            .addComponent(lblaultos)
                            .addComponent(jLabel3)
                            .addComponent(lblmenores))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtreserva, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
                            .addComponent(txtcliente, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtdocumento, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtpaquete, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtdestino, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtsalida, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtretorno, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtadulto, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtmenores)
                            .addComponent(txtvoucher)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblmetodo)
                                    .addComponent(lblmonto)
                                    .addComponent(lblmontopagado)
                                    .addComponent(lblestado))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtmetodo)
                                    .addComponent(txtmonto)
                                    .addComponent(txtmontopagso)
                                    .addComponent(txtestado, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(btnimprimir)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btncerrar)
                .addGap(53, 53, 53))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(101, 101, 101))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblvoucher)
                    .addComponent(txtvoucher, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtreserva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtcliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblcliente))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbldoucmento)
                    .addComponent(txtdocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblpaquete)
                    .addComponent(txtpaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbldestino)
                    .addComponent(txtdestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblsalida)
                    .addComponent(txtsalida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblretorno)
                    .addComponent(txtretorno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblaultos)
                    .addComponent(txtadulto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblmenores)
                    .addComponent(txtmenores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblmetodo)
                    .addComponent(txtmetodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblmonto)
                    .addComponent(txtmonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblmontopagado)
                    .addComponent(txtmontopagso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblestado)
                    .addComponent(txtestado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnimprimir)
                    .addComponent(btncerrar))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btncerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncerrarActionPerformed
        // TODO add your handling code here:
         dispose();
    }//GEN-LAST:event_btncerrarActionPerformed

    private void btnimprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnimprimirActionPerformed
        // TODO add your handling code here:
        try {
            jTextArea1.print();  // Imprime el texto del área
        } catch (java.awt.print.PrinterException ex) {
            JOptionPane.showMessageDialog(this, "Error al imprimir: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnimprimirActionPerformed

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
            java.util.logging.Logger.getLogger(frmVoucher.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmVoucher.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmVoucher.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmVoucher.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmVoucher().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncerrar;
    private javax.swing.JButton btnimprimir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lblaultos;
    private javax.swing.JLabel lblcliente;
    private javax.swing.JLabel lbldestino;
    private javax.swing.JLabel lbldoucmento;
    private javax.swing.JLabel lblestado;
    private javax.swing.JLabel lblmenores;
    private javax.swing.JLabel lblmetodo;
    private javax.swing.JLabel lblmonto;
    private javax.swing.JLabel lblmontopagado;
    private javax.swing.JLabel lblpaquete;
    private javax.swing.JLabel lblretorno;
    private javax.swing.JLabel lblsalida;
    private javax.swing.JLabel lblvoucher;
    private javax.swing.JTextField txtadulto;
    private javax.swing.JTextField txtcliente;
    private javax.swing.JTextField txtdestino;
    private javax.swing.JTextField txtdocumento;
    private javax.swing.JTextField txtestado;
    private javax.swing.JTextField txtmenores;
    private javax.swing.JTextField txtmetodo;
    private javax.swing.JTextField txtmonto;
    private javax.swing.JTextField txtmontopagso;
    private javax.swing.JTextField txtpaquete;
    private javax.swing.JTextField txtreserva;
    private javax.swing.JTextField txtretorno;
    private javax.swing.JTextField txtsalida;
    private javax.swing.JTextField txtvoucher;
    // End of variables declaration//GEN-END:variables
}
