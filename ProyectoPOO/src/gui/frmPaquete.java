/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.DestinosTuristicos;
import clases.PaquetesTuristicos;
import gestion.GestionDestinosTuristicos;
import gestion.GestionPaquetesTuristicos;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 *
 * @author Mili
 */
public class frmPaquete extends javax.swing.JFrame {
    private GestionPaquetesTuristicos gestion;
    GestionDestinosTuristicos gestionDestinos =new GestionDestinosTuristicos();
    private PaquetesTuristicos paqueteActual;
    
    public frmPaquete() {
        initComponents();
        setLocationRelativeTo(null);
        gestion = new GestionPaquetesTuristicos();
        registrarEventos();
        cargarTabla();
        limpiarCampos();
        cargarDestinos();
    }
    
    public frmPaquete(GestionPaquetesTuristicos gestion) {
        initComponents();
        this.gestion = gestion;
        setLocationRelativeTo(null);
        registrarEventos();
        cargarTabla();
        limpiarCampos();
        cargarDestinos();
    }
    
    private void cargarDestinos(){

    cboDestino.removeAllItems();

    cboDestino.addItem("Seleccione...");


    DestinosTuristicos[] destinos =
            gestionDestinos.getDestinos();


    for(int i=0;i<gestionDestinos.getContador();i++){

        cboDestino.addItem(
            destinos[i].getNombre()
        );

    }

}
    
    private boolean validarCampos(){

    if(txtcodigo.getText().trim().isEmpty()
       || txtnombre.getText().trim().isEmpty()){

        JOptionPane.showMessageDialog(this,
                "Código y nombre son obligatorios");

        return false;
    }

    if(cboTipo.getSelectedIndex()==0){

        JOptionPane.showMessageDialog(this,
                "Seleccione un tipo");

        return false;
    }

    
    if(cboDestino.getSelectedIndex()==0){

        JOptionPane.showMessageDialog(this,
                "Debe seleccionar un destino");

        return false;
    }

    
    if(!esFechaValida(txtsalida.getText().trim())){

        JOptionPane.showMessageDialog(this,
                "La fecha de salida no es válida.\nDebe tener el formato AAAA-MM-DD (ej: 2026-08-15)");

        return false;
    }

    
    if(!esFechaValida(txtretorno.getText().trim())){

        JOptionPane.showMessageDialog(this,
                "La fecha de retorno no es válida.\nDebe tener el formato AAAA-MM-DD (ej: 2026-08-20)");

        return false;
    }

    
    LocalDate salida = LocalDate.parse(txtsalida.getText().trim());
    LocalDate retorno = LocalDate.parse(txtretorno.getText().trim());

    if(retorno.isBefore(salida)){

        JOptionPane.showMessageDialog(this,
                "La fecha de retorno no puede ser anterior a la fecha de salida.");

        return false;
    }

    return true;
}

/**
 * Verifica que el texto sea una fecha real en formato AAAA-MM-DD.
 * LocalDate.parse() ya exige ese formato por defecto (ISO-8601),
 * así que si el texto viene como "15/08/2026" o "2026-13-40"
 * (mes inválido), lanza DateTimeParseException.
 */
private boolean esFechaValida(String texto){

    if(texto.isEmpty()){
        return false;
    }

    try {
        LocalDate.parse(texto, DateTimeFormatter.ISO_LOCAL_DATE);
        return true;
    } catch (DateTimeParseException e) {
        return false;
    }
}
    private void registrarEventos(){

    btnnuevo.addActionListener(evt -> btnNuevoActionPerformed(evt));
    btnguardar.addActionListener(evt -> btnGuardarActionPerformed(evt));
    btnBuscar.addActionListener(evt -> btnBuscarActionPerformed(evt));
    btnModificar.addActionListener(evt -> btnModificarActionPerformed(evt));
    btneliminar.addActionListener(evt -> btnEliminarActionPerformed(evt));
    btnsalir.addActionListener(evt -> btnSalirActionPerformed(evt));
    btnservicio.addActionListener(evt -> jButton1ActionPerformed(evt));
    }
    private void limpiarCampos(){

    txtcodigo.setText("");
    txtnombre.setText("");
    txtduracion.setText("");
    txtprecio.setText("");
    txtsalida.setText("");
    txtretorno.setText("");
    txtcupos.setText("");

    cboDestino.setSelectedIndex(0);
    cboTipo.setSelectedIndex(0);
    lblestadoa.setText("Disponible");

}
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {

    if(paqueteActual == null){
        JOptionPane.showMessageDialog(this,
                "Primero busque un paquete.");
        return;
    }

    frmServicios f = new frmServicios(paqueteActual, this);
    f.setVisible(true);
}
    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt){
    paqueteActual = null;
    limpiarCampos();

    }
    private void cargarTabla(){

    javax.swing.table.DefaultTableModel modelo =
            new javax.swing.table.DefaultTableModel();


    modelo.addColumn("Codigo");
    modelo.addColumn("Nombre");
    modelo.addColumn("Duración");
    modelo.addColumn("Tipo");
    modelo.addColumn("Precio");
    modelo.addColumn("Salida");
    modelo.addColumn("Cupos");


    PaquetesTuristicos[] paquetes = gestion.getPaquetes();


    for(int i=0;i<gestion.getContador();i++){

        PaquetesTuristicos p = paquetes[i];


        modelo.addRow(new Object[]{
            p.getCodigo(),
            p.getNombre(),
            p.getDuracionDias(),
            p.getTipo(),
            p.getPrecioPorPersona(),
            p.getFechaSalida(),
            p.getCupoMaximo()
        });

    }


    jTable2.setModel(modelo);

}
    
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {

    if (!validarCampos()) {
        return;
    }

    try {

        String codigo = txtcodigo.getText();
        String nombre = txtnombre.getText();

        int dias = Integer.parseInt(txtduracion.getText());
        int noches = dias - 1;
        String tipo = cboTipo.getSelectedItem().toString();
        double precio = Double.parseDouble(txtprecio.getText());
        String salida = txtsalida.getText();
        String retorno = txtretorno.getText();
        int cupos = Integer.parseInt(txtcupos.getText());

        PaquetesTuristicos paquete = new PaquetesTuristicos(
                codigo,
                nombre,
                dias,
                noches,
                tipo,
                precio,
                salida,
                retorno,
                cupos
        );
        paqueteActual = paquete;
        String nombreDestino = cboDestino.getSelectedItem().toString();
        DestinosTuristicos destino = gestionDestinos.buscarPorNombre(nombreDestino);

        if (destino != null) {
            paquete.insertarDestino(destino);
        }

        paqueteActual = paquete;
        frmServicios f = new frmServicios(paqueteActual, this);
        f.setVisible(true);

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Duración, precio y cupos deben ser valores numéricos.");
    }
}
    public void guardarPaquete(PaquetesTuristicos paquete){

    if(gestion.insertarPaquete(paquete)){

        JOptionPane.showMessageDialog(this,
                "Paquete registrado correctamente");

        cargarTabla();
        limpiarCampos();
        paqueteActual = null;

    }else{

        JOptionPane.showMessageDialog(this,
                "Ya existe un paquete con ese código.");

    }

}
    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {

    String codigo = txtcodigo.getText();

    PaquetesTuristicos p = gestion.buscarPorCodigo(codigo);


    if(p != null){
        paqueteActual = p;
        txtnombre.setText(p.getNombre());
        txtduracion.setText(
                String.valueOf(p.getDuracionDias())
        );

        txtprecio.setText(
                String.valueOf(p.getPrecioPorPersona())
        );

        txtsalida.setText(
                p.getFechaSalida()
        );

        txtretorno.setText(
                p.getFechaRetorno()
        );

        txtcupos.setText(
                String.valueOf(p.getCupoMaximo())
        );

        cboTipo.setSelectedItem(p.getTipo());
        lblestadoa.setText(p.getEstado());
        if (p.getContadorDestinos() > 0) {
        cboDestino.setSelectedItem(
            p.getDestinos()[0].getNombre()
        );
        }
    }
    else{
        JOptionPane.showMessageDialog(this,
                "Paquete no encontrado");
    }

}
    
    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {


    boolean resultado = gestion.modificarPaquete(
            txtcodigo.getText(),
            txtnombre.getText(),
            Integer.parseInt(txtduracion.getText()),
            Integer.parseInt(txtduracion.getText())-1,
            cboTipo.getSelectedItem().toString(),
            Double.parseDouble(txtprecio.getText()),
            txtsalida.getText(),
            txtretorno.getText(),
            Integer.parseInt(txtcupos.getText())
    );


    if(resultado){

    JOptionPane.showMessageDialog(this,
            "Paquete modificado");

    cargarTabla();
    limpiarCampos();

}

}
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {


    String codigo = txtcodigo.getText();


    if(gestion.eliminarPaquete(codigo)){

    JOptionPane.showMessageDialog(this,
            "Paquete eliminado");

    cargarTabla();
    limpiarCampos();

}

}
    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
    this.dispose();
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblPaquetes = new javax.swing.JLabel();
        lblcodigo = new javax.swing.JLabel();
        txtcodigo = new javax.swing.JTextField();
        lblnombre = new javax.swing.JLabel();
        txtnombre = new javax.swing.JTextField();
        lbldestino = new javax.swing.JLabel();
        cboDestino = new javax.swing.JComboBox<>();
        lblduracion = new javax.swing.JLabel();
        txtduracion = new javax.swing.JTextField();
        lblprecio = new javax.swing.JLabel();
        txtprecio = new javax.swing.JTextField();
        lblsalida = new javax.swing.JLabel();
        txtsalida = new javax.swing.JTextField();
        lblcupos = new javax.swing.JLabel();
        txtcupos = new javax.swing.JTextField();
        lblestado = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        btnnuevo = new javax.swing.JButton();
        btnguardar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();
        btnsalir = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        lblretorno = new javax.swing.JLabel();
        txtretorno = new javax.swing.JTextField();
        lbltipo = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        btnservicio = new javax.swing.JButton();
        lblestadoa = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblPaquetes.setText("Mantenimiento de Paquetes");

        lblcodigo.setText("Codigo");

        lblnombre.setText("Nombre");

        lbldestino.setText("Destino");

        cboDestino.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));

        lblduracion.setText(" Duracion (dias)");

        lblprecio.setText("Precio");

        lblsalida.setText("Fecha de salida");

        lblcupos.setText("Cupos disponibles");

        lblestado.setText("Estado");

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/search.png"))); // NOI18N
        btnBuscar.setText("Buscar");

        btnnuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/nuevo.png"))); // NOI18N
        btnnuevo.setText("Nuevo");

        btnguardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/guardar.png"))); // NOI18N
        btnguardar.setText("Guardar");

        btnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/modificar.png"))); // NOI18N
        btnModificar.setText("Modificar");

        btneliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/delete_remove.png"))); // NOI18N
        btneliminar.setText("Eliminar");

        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/salirrr.png"))); // NOI18N
        btnsalir.setText("Salir");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(jTable2);

        lblretorno.setText("Fecha de retorno");

        lbltipo.setText("Tipo");

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Nacional", "Internacional", "Aventura ", "Relax", "Cultural" }));

        btnservicio.setText("Servicios incluidos");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblPaquetes)
                .addGap(125, 125, 125))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnservicio)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnnuevo)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblcupos)
                                            .addComponent(lblestado)
                                            .addComponent(lbltipo))
                                        .addGap(45, 45, 45)
                                        .addComponent(btnguardar)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnModificar))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(btneliminar)
                        .addGap(67, 67, 67)
                        .addComponent(btnsalir)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addGap(22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblnombre)
                    .addComponent(lblcodigo)
                    .addComponent(lbldestino)
                    .addComponent(lblprecio)
                    .addComponent(lblsalida)
                    .addComponent(lblduracion)
                    .addComponent(lblretorno))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cboDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(txtcodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBuscar)
                        .addGap(6, 6, 6))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(txtnombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
                        .addComponent(txtduracion, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtprecio, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtsalida, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtcupos, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtretorno, javax.swing.GroupLayout.Alignment.LEADING))
                    .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblestadoa))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblPaquetes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblcodigo)
                    .addComponent(txtcodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblnombre)
                    .addComponent(txtnombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbldestino)
                    .addComponent(cboDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblduracion)
                    .addComponent(txtduracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblprecio)
                    .addComponent(txtprecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblsalida)
                    .addComponent(txtsalida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblretorno)
                    .addComponent(txtretorno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbltipo)
                    .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblcupos)
                    .addComponent(txtcupos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblestado)
                    .addComponent(lblestadoa))
                .addGap(18, 18, 18)
                .addComponent(btnservicio)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnnuevo)
                    .addComponent(btnguardar)
                    .addComponent(btnModificar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btneliminar)
                    .addComponent(btnsalir))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
            java.util.logging.Logger.getLogger(frmPaquete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmPaquete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmPaquete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmPaquete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmPaquete().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnguardar;
    private javax.swing.JButton btnnuevo;
    private javax.swing.JButton btnsalir;
    private javax.swing.JButton btnservicio;
    private javax.swing.JComboBox<String> cboDestino;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblPaquetes;
    private javax.swing.JLabel lblcodigo;
    private javax.swing.JLabel lblcupos;
    private javax.swing.JLabel lbldestino;
    private javax.swing.JLabel lblduracion;
    private javax.swing.JLabel lblestado;
    private javax.swing.JLabel lblestadoa;
    private javax.swing.JLabel lblnombre;
    private javax.swing.JLabel lblprecio;
    private javax.swing.JLabel lblretorno;
    private javax.swing.JLabel lblsalida;
    private javax.swing.JLabel lbltipo;
    private javax.swing.JTextField txtcodigo;
    private javax.swing.JTextField txtcupos;
    private javax.swing.JTextField txtduracion;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JTextField txtprecio;
    private javax.swing.JTextField txtretorno;
    private javax.swing.JTextField txtsalida;
    // End of variables declaration//GEN-END:variables
}
