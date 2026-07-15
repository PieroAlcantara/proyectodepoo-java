/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.ItemItinerario;
import clases.PaquetesTuristicos;
import gestion.GestionPaquetesTuristicos;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Mili
 */
public class frmItinerario extends javax.swing.JFrame {
    private PaquetesTuristicos paquete;
    private frmPaquete formularioPaquete;   
    private GestionPaquetesTuristicos gestion =new GestionPaquetesTuristicos();
    
    /**
     * Creates new form frmItinerario
     */
    public frmItinerario() {
        initComponents();
        setLocationRelativeTo(null);
        gestion = new GestionPaquetesTuristicos();
        cargarPaquetes();
        registrarEventos();
        
    }
    
    public frmItinerario(GestionPaquetesTuristicos gestion) {
        initComponents();
        this.gestion = gestion;
        setLocationRelativeTo(null);
        cargarPaquetes();
        registrarEventos();
        
    }
    
    private void cargarPaquetes(){
        cbopaquete.removeAllItems();
        PaquetesTuristicos[] paquetes = gestion.getPaquetes();
        for(int i = 0; i < gestion.getContador(); i++){

            cbopaquete.addItem(paquetes[i]);
        }
    }
    public frmItinerario(PaquetesTuristicos paquete, frmPaquete formularioPaquete) {
        initComponents();
        setLocationRelativeTo(null);
        this.paquete = paquete;
        this.formularioPaquete = formularioPaquete;
        cbopaquete.removeAllItems();
        cbopaquete.addItem(paquete);
        cbopaquete.setSelectedIndex(0);
        cbopaquete.setEnabled(false);
        cargarDias();
        cargarTabla();
        limpiarCampos();
        registrarEventos();
    }
    
    private void registrarEventos(){
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        cargarSeleccionEnFormulario();
    }
    });
        btnnuevo.addActionListener(evt -> btnNuevoActionPerformed(evt));
        btnguardar.addActionListener(evt -> btnGuardarActionPerformed(evt));
        btnmodificar.addActionListener(evt -> btnModificarActionPerformed(evt));
        btneliminar.addActionListener(evt -> btnEliminarActionPerformed(evt));
        btnfinalizar.addActionListener(evt -> btnFinalizarActionPerformed(evt));
        cbopaquete.addActionListener(evt -> {

        cargarDias();
        cargarTabla();
    });

    }
    
    private void cargarSeleccionEnFormulario(){
        int fila = jTable1.getSelectedRow();
        if(fila == -1){
            return;
        }
        String dia = jTable1.getValueAt(fila, 0).toString();
        String descripcion = jTable1.getValueAt(fila, 1).toString();
        cboDia.setSelectedItem(dia);
        txtDescripcion.setText(descripcion);
    }
    
    private void cargarDias(){
        cboDia.removeAllItems();
        PaquetesTuristicos paqueteSeleccionado =
        (PaquetesTuristicos) cbopaquete.getSelectedItem();
        System.out.println(paqueteSeleccionado);
        if(paqueteSeleccionado != null){
            System.out.println("Dias = " + paqueteSeleccionado.getDuracionDias());
        }
        if(paqueteSeleccionado == null){
            return;
        }
        for(int i = 1; i <= paqueteSeleccionado.getDuracionDias(); i++){

            cboDia.addItem(String.valueOf(i));
        }
    }
    
    private ItemItinerario construirItemDesdeFormulario(){

    int dia = Integer.parseInt(cboDia.getSelectedItem().toString());

    String descripcion = txtDescripcion.getText();

    return new ItemItinerario(dia, descripcion);

}
    private void cargarTabla(){

    DefaultTableModel modelo = new DefaultTableModel();

    modelo.addColumn("Día");
    modelo.addColumn("Descripción");

    PaquetesTuristicos paqueteSeleccionado =
            (PaquetesTuristicos) cbopaquete.getSelectedItem();

    if(paqueteSeleccionado == null){
        jTable1.setModel(modelo);
        return;
    }

    ItemItinerario[] items = paqueteSeleccionado.getItinerario();

    for(int i = 0; i < paqueteSeleccionado.getContadorItinerario(); i++){

        modelo.addRow(new Object[]{
            items[i].getDia(),
            items[i].getDescripcionActividades()
        });

    }

    jTable1.setModel(modelo);
}
    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt){

    limpiarCampos();

}
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {

    ItemItinerario item = construirItemDesdeFormulario();

    PaquetesTuristicos paqueteSeleccionado =
            (PaquetesTuristicos) cbopaquete.getSelectedItem();

    if (paqueteSeleccionado == null) {
        JOptionPane.showMessageDialog(this,
                "Seleccione un paquete.");
        return;
    }

    if (paqueteSeleccionado.insertarItemItinerario(item)) {

        JOptionPane.showMessageDialog(this,
                "Día registrado");

        cargarTabla();
        limpiarCampos();

    } else {

        JOptionPane.showMessageDialog(this,
                "No hay espacio para más días.");

    }

    }
    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {

    int fila = jTable1.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un día");

        return;

    }

    ItemItinerario item = construirItemDesdeFormulario();

    PaquetesTuristicos paqueteSeleccionado =
            (PaquetesTuristicos) cbopaquete.getSelectedItem();

    if (paqueteSeleccionado.modificarItemItinerario(fila, item)) {

        JOptionPane.showMessageDialog(this,
                "Día modificado");

        cargarTabla();
        limpiarCampos();

    }

}
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = jTable1.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un día");
            return;
    }

    PaquetesTuristicos paqueteSeleccionado =
            (PaquetesTuristicos) cbopaquete.getSelectedItem();

    if (paqueteSeleccionado.eliminarItemItinerario(fila)) {

        JOptionPane.showMessageDialog(this,
                "Día eliminado");

        cargarTabla();
        limpiarCampos();

    }

}
    private void btnFinalizarActionPerformed(java.awt.event.ActionEvent evt){

    if(paquete == null){
        dispose();
        return;
    }

    if(paquete.getContadorItinerario() == 0){

        JOptionPane.showMessageDialog(this,
                "Debe registrar al menos un día del itinerario.");

        return;

    }

    formularioPaquete.guardarPaquete(paquete);

    dispose();

}
    private void limpiarCampos(){

    cboDia.setSelectedIndex(0);
    txtDescripcion.setText("");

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
        lblpaquete = new javax.swing.JLabel();
        lbldia = new javax.swing.JLabel();
        lblactividad = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        btnnuevo = new javax.swing.JButton();
        btnguardar = new javax.swing.JButton();
        btnmodificar = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();
        btnfinalizar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        cboDia = new javax.swing.JComboBox<>();
        cbopaquete = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Mantenimiento de Itinerario");

        lblpaquete.setText("Paquete");

        lbldia.setText("Dia");

        lblactividad.setText("Descipcion de Actividades");

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(5);
        jScrollPane1.setViewportView(txtDescripcion);

        btnnuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/nuevo.png"))); // NOI18N
        btnnuevo.setText("Nuevo");

        btnguardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/guardar.png"))); // NOI18N
        btnguardar.setText("Guardar");

        btnmodificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/modificar.png"))); // NOI18N
        btnmodificar.setText("Modificar");

        btneliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/delete_remove.png"))); // NOI18N
        btneliminar.setText("Eliminar");

        btnfinalizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/salirrr.png"))); // NOI18N
        btnfinalizar.setText("Finalizar");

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

        cboDia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(btneliminar)
                .addGap(67, 67, 67)
                .addComponent(btnfinalizar)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(117, 117, 117)
                                        .addComponent(jLabel1))
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblpaquete)
                                            .addComponent(lbldia)
                                            .addComponent(lblactividad))
                                        .addGap(42, 42, 42)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cboDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cbopaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(btnnuevo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnguardar)
                        .addGap(31, 31, 31)
                        .addComponent(btnmodificar)
                        .addGap(44, 44, 44))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblpaquete)
                    .addComponent(cbopaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbldia)
                    .addComponent(cboDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblactividad)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnnuevo)
                    .addComponent(btnguardar)
                    .addComponent(btnmodificar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btneliminar)
                    .addComponent(btnfinalizar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnfinalizar;
    private javax.swing.JButton btnguardar;
    private javax.swing.JButton btnmodificar;
    private javax.swing.JButton btnnuevo;
    private javax.swing.JComboBox<String> cboDia;
    private javax.swing.JComboBox<PaquetesTuristicos> cbopaquete;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblactividad;
    private javax.swing.JLabel lbldia;
    private javax.swing.JLabel lblpaquete;
    private javax.swing.JTextArea txtDescripcion;
    // End of variables declaration//GEN-END:variables
}
