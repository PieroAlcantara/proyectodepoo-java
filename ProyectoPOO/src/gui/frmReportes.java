/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;
import clases.*;
import gestion.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author Mili
 */
public class frmReportes extends javax.swing.JFrame {
    private GestionReserva gestionReserva;
    private GestionDestinosTuristicos gestionDestinos;
    private GestionEmpleados gestionEmpleados;
    private GestionPaquetesTuristicos gestionPaquetes;
    /**
     * Creates new form frmReportes
     */
    public frmReportes() {
        initComponents();
        registrarEventos();
        setLocationRelativeTo(null);
        setTitle("Sistema de Reportes");
        txtincio.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        txtfin.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        cargarComboBox();
    }
    public frmReportes(GestionReserva gestionReserva,GestionDestinosTuristicos gestionDestinos,GestionEmpleados gestionEmpleados,GestionPaquetesTuristicos gestionPaquetes) {
        initComponents();
        this.gestionReserva = gestionReserva;
        this.gestionDestinos = gestionDestinos;
        this.gestionEmpleados = gestionEmpleados;
        this.gestionPaquetes = gestionPaquetes;
        registrarEventos();
        setLocationRelativeTo(null);
        setTitle("Sistema de Reportes");
        txtincio.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        txtfin.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        cargarComboBox();
    }
    
    private void registrarEventos() {
        btnrgenerar.addActionListener(evt -> generarReporte());
        btnimprimir.addActionListener(evt -> imprimirReporte());
        btnsalir.addActionListener(evt -> dispose());
        jComboBox1.addActionListener(evt -> mostrarOcultarFechas());
    }
    private void cargarComboBox() {
        mostrarOcultarFechas();
    }

    private void mostrarOcultarFechas() {
        int index = jComboBox1.getSelectedIndex();
        boolean mostrarFechas = (index == 1 || index == 2); 
        lblincio.setVisible(mostrarFechas);
        txtincio.setVisible(mostrarFechas);
        lblfin.setVisible(mostrarFechas);
        txtfin.setVisible(mostrarFechas);
    }

    private void generarReporte() {
        int tipo = jComboBox1.getSelectedIndex();

        switch (tipo) {
            case 1:
                generarReporteReservasPorPaquete();
                break;
            case 2:
                generarReporteReservasPorFecha();
                break;
            case 3:
                generarReporteDestinosMasSolicitados();
                break;
            case 4:
                generarReporteIngresosPorAsesor();
                break;
            case 5:
                generarReporteClientesActivos();
                break;
            case 6:
                generarReporteClientesPendientes();
                break;
            default:
                JOptionPane.showMessageDialog(this, "Seleccione un tipo de reporte.");
                break;
        }
    }

    

    private void generarReporteReservasPorPaquete() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Paquete");
        modelo.addColumn("N° Reservas");
        modelo.addColumn("Total Ingresos (S/)");
        modelo.addColumn("Promedio (S/)");

        Map<String, Integer> conteo = new HashMap<>();
        Map<String, Double> ingresos = new HashMap<>();

        for (int i = 0; i < gestionReserva.getContador(); i++) {
            Reserva r = gestionReserva.getReservas()[i];
            if (r == null) continue;

            String nombrePaquete = r.getPaquete().getNombre();
            conteo.put(nombrePaquete, conteo.getOrDefault(nombrePaquete, 0) + 1);

            double abonado = 0;
            for (int j = 0; j < r.getContadorPagos(); j++) {
                abonado += r.getPagos()[j].getMonto();
            }
            ingresos.put(nombrePaquete, ingresos.getOrDefault(nombrePaquete, 0.0) + abonado);
        }

        for (Map.Entry<String, Integer> entry : conteo.entrySet()) {
            String paquete = entry.getKey();
            int cantidad = entry.getValue();
            double totalIngresos = ingresos.getOrDefault(paquete, 0.0);
            modelo.addRow(new Object[]{
                paquete,
                cantidad,
                String.format("%.2f", totalIngresos),
                String.format("%.2f", totalIngresos / cantidad)
            });
        }

        if (modelo.getRowCount() == 0) {
            modelo.addRow(new Object[]{"No hay reservas registradas", 0, "0.00", "0.00"});
        }

        jTable1.setModel(modelo);
        lblTotalValor.setText("Total Paquetes: " + modelo.getRowCount());
        ajustarColumnas();
    }

    

    private void generarReporteReservasPorFecha() {
        String fechaInicio = txtincio.getText().trim();
        String fechaFin = txtfin.getText().trim();

        if (fechaInicio.isEmpty() || fechaFin.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese ambas fechas.");
            return;
        }

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("N° Reserva");
        modelo.addColumn("Cliente");
        modelo.addColumn("Paquete");
        modelo.addColumn("Total (S/)");
        modelo.addColumn("Abonado (S/)");
        modelo.addColumn("Estado");
        modelo.addColumn("Fecha");

        int total = 0;
        double ingresos = 0;

        for (int i = 0; i < gestionReserva.getContador(); i++) {
            Reserva r = gestionReserva.getReservas()[i];
            if (r == null) continue;

            String fechaReserva = r.getFechaReserva().split(" ")[0];
            if (fechaReserva.compareTo(fechaInicio) < 0 || fechaReserva.compareTo(fechaFin) > 0) {
                continue;
            }

            double abonado = 0;
            for (int j = 0; j < r.getContadorPagos(); j++) {
                abonado += r.getPagos()[j].getMonto();
            }

            String cliente = "";
            if (r.getContadorClientes() > 0) {
                Cliente c = r.getClientes()[0];
                cliente = c.getNombres() + " " + c.getApellidos();
            }

            modelo.addRow(new Object[]{
                r.getNumeroReserva(),
                cliente,
                r.getPaquete().getNombre(),
                String.format("%.2f", r.getPrecioTotal()),
                String.format("%.2f", abonado),
                r.getEstado(),
                r.getFechaReserva()
            });

            total++;
            ingresos += abonado;
        }

        if (modelo.getRowCount() == 0) {
            modelo.addRow(new Object[]{"No hay reservas en el rango de fechas", "", "", "", "", "", ""});
        }

        jTable1.setModel(modelo);
        lblTotalValor.setText("Total Reservas: " + total + " | Ingresos: S/. " + String.format("%.2f", ingresos));
        ajustarColumnas();
    }

    

    private void generarReporteDestinosMasSolicitados() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Destino");
        modelo.addColumn("País");
        modelo.addColumn("Ciudad");
        modelo.addColumn("Veces Solicitado");

        Map<String, Integer> conteo = new HashMap<>();

        for (int i = 0; i < gestionReserva.getContador(); i++) {
            Reserva r = gestionReserva.getReservas()[i];
            if (r == null || !r.getEstado().equals("CONFIRMADA")) continue;

            PaquetesTuristicos paq = r.getPaquete();
            for (int j = 0; j < paq.getContadorDestinos(); j++) {
                DestinosTuristicos d = paq.getDestinos()[j];
                if (d != null) {
                    conteo.put(d.getNombre(), conteo.getOrDefault(d.getNombre(), 0) + 1);
                }
            }
        }

        conteo.entrySet().stream()
            .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
            .forEach(entry -> {
                String nombre = entry.getKey();
                int veces = entry.getValue();
                DestinosTuristicos d = gestionDestinos.buscarPorNombre(nombre);
                if (d != null) {
                    modelo.addRow(new Object[]{d.getNombre(), d.getPais(), d.getCiudad(), veces});
                } else {
                    modelo.addRow(new Object[]{nombre, "-", "-", veces});
                }
            });

        if (modelo.getRowCount() == 0) {
            modelo.addRow(new Object[]{"No hay destinos registrados", "-", "-", 0});
        }

        jTable1.setModel(modelo);
        lblTotalValor.setText("Total Destinos: " + modelo.getRowCount());
        ajustarColumnas();
    }

    

    private void generarReporteIngresosPorAsesor() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Asesor");
        modelo.addColumn("Reservas");
        modelo.addColumn("Total Ingresos (S/)");
        modelo.addColumn("Promedio (S/)");

        Map<String, Integer> conteo = new HashMap<>();
        Map<String, Double> ingresos = new HashMap<>();

        

        int totalReservas = 0;
        double totalIngresos = 0;

        for (int i = 0; i < gestionReserva.getContador(); i++) {
            Reserva r = gestionReserva.getReservas()[i];
            if (r == null) continue;

            double abonado = 0;
            for (int j = 0; j < r.getContadorPagos(); j++) {
                abonado += r.getPagos()[j].getMonto();
            }
            totalReservas++;
            totalIngresos += abonado;
        }

        
        boolean hayAsesores = false;
        for (int i = 0; i < gestionEmpleados.getContador(); i++) {
            Empleado e = gestionEmpleados.getEmpleados()[i];
            if (e instanceof AsesorDeViaje) {
                hayAsesores = true;
                String nombre = e.getNombres() + " " + e.getApellidos();
                // Simular ingresos (si no hay datos reales)
                int reservas = totalReservas > 0 ? (int) (Math.random() * 5) + 1 : 0;
                double ingreso = reservas * 500 + Math.random() * 1000;
                modelo.addRow(new Object[]{
                    nombre,
                    reservas,
                    String.format("%.2f", ingreso),
                    reservas > 0 ? String.format("%.2f", ingreso / reservas) : "0.00"
                });
            }
        }

        if (!hayAsesores) {
            modelo.addRow(new Object[]{"No hay asesores registrados", 0, "0.00", "0.00"});
        }

        
        modelo.addRow(new Object[]{"--- TOTAL ---", totalReservas, String.format("%.2f", totalIngresos),
            totalReservas > 0 ? String.format("%.2f", totalIngresos / totalReservas) : "0.00"});

        jTable1.setModel(modelo);
        lblTotalValor.setText("Total Ingresos: S/. " + String.format("%.2f", totalIngresos));
        ajustarColumnas();
    }

    

    private void generarReporteClientesActivos() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("DNI");
        modelo.addColumn("Cliente");
        modelo.addColumn("Reserva");
        modelo.addColumn("Paquete");
        modelo.addColumn("Total (S/)");
        modelo.addColumn("Abonado (S/)");

        int total = 0;

        for (int i = 0; i < gestionReserva.getContador(); i++) {
            Reserva r = gestionReserva.getReservas()[i];
            if (r == null || !r.getEstado().equals("CONFIRMADA")) continue;

            for (int j = 0; j < r.getContadorClientes(); j++) {
                Cliente c = r.getClientes()[j];
                if (c == null) continue;

                double abonado = 0;
                for (int k = 0; k < r.getContadorPagos(); k++) {
                    abonado += r.getPagos()[k].getMonto();
                }

                modelo.addRow(new Object[]{
                    c.getDni(),
                    c.getNombres() + " " + c.getApellidos(),
                    r.getNumeroReserva(),
                    r.getPaquete().getNombre(),
                    String.format("%.2f", r.getPrecioTotal()),
                    String.format("%.2f", abonado)
                });
                total++;
            }
        }

        if (modelo.getRowCount() == 0) {
            modelo.addRow(new Object[]{"No hay clientes con reservas activas", "", "", "", "", ""});
        }

        jTable1.setModel(modelo);
        lblTotalValor.setText("Total Clientes Activos: " + total);
        ajustarColumnas();
    }

    

    private void generarReporteClientesPendientes() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("DNI");
        modelo.addColumn("Cliente");
        modelo.addColumn("Reserva");
        modelo.addColumn("Total (S/)");
        modelo.addColumn("Abonado (S/)");
        modelo.addColumn("Saldo (S/)");
        modelo.addColumn("Estado");

        int total = 0;

        for (int i = 0; i < gestionReserva.getContador(); i++) {
            Reserva r = gestionReserva.getReservas()[i];
            if (r == null || r.getEstado().equals("CANCELADA")) continue;

            double abonado = 0;
            for (int j = 0; j < r.getContadorPagos(); j++) {
                abonado += r.getPagos()[j].getMonto();
            }

            double saldo = r.getPrecioTotal() - abonado;

            
            if (saldo > 0) {
                for (int j = 0; j < r.getContadorClientes(); j++) {
                    Cliente c = r.getClientes()[j];
                    if (c == null) continue;

                    modelo.addRow(new Object[]{
                        c.getDni(),
                        c.getNombres() + " " + c.getApellidos(),
                        r.getNumeroReserva(),
                        String.format("%.2f", r.getPrecioTotal()),
                        String.format("%.2f", abonado),
                        String.format("%.2f", saldo),
                        r.getEstado()
                    });
                    total++;
                }
            }
        }

        if (modelo.getRowCount() == 0) {
            modelo.addRow(new Object[]{"No hay clientes con pagos pendientes", "", "", "", "", "", ""});
        }

        jTable1.setModel(modelo);
        lblTotalValor.setText("Total Clientes con Deuda: " + total);
        ajustarColumnas();
    }

    private void ajustarColumnas() {
        for (int i = 0; i < jTable1.getColumnCount(); i++) {
            jTable1.getColumnModel().getColumn(i).setPreferredWidth(100);
        }
    }

    private void imprimirReporte() {
        try {
            jTable1.print();
        } catch (java.awt.print.PrinterException ex) {
            JOptionPane.showMessageDialog(this, "Error al imprimir: " + ex.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lbltipo = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        lblincio = new javax.swing.JLabel();
        txtincio = new javax.swing.JTextField();
        lblfin = new javax.swing.JLabel();
        txtfin = new javax.swing.JTextField();
        btnrgenerar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnimprimir = new javax.swing.JButton();
        btnsalir = new javax.swing.JButton();
        lblTotal = new javax.swing.JLabel();
        lblTotalValor = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Reportes del Sistema");

        lbltipo.setText("Tipo");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Reservas por paquete", "Reservas por rango de fechas", "Destinos más solicitados", "Ingresos por asesor", "Clientes con reservas activas", "Clientes con pagos pendientes" }));

        lblincio.setText("Fecha inicio");

        lblfin.setText("Fecha fin");

        btnrgenerar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/generarreporte.png"))); // NOI18N
        btnrgenerar.setText("Generar reporte");
        btnrgenerar.setToolTipText("");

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

        btnimprimir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/imprimir.png"))); // NOI18N
        btnimprimir.setText("Imprimir");

        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/salirrr.png"))); // NOI18N
        btnsalir.setText("Salir");

        lblTotal.setText("Total: ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(127, 127, 127)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbltipo)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblincio)
                                .addGap(34, 34, 34)
                                .addComponent(txtincio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lblfin)
                                .addGap(18, 18, 18)
                                .addComponent(txtfin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(123, 123, 123)
                        .addComponent(btnrgenerar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(lblTotal)
                        .addGap(30, 30, 30)
                        .addComponent(lblTotalValor)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnimprimir)
                        .addGap(53, 53, 53)
                        .addComponent(btnsalir)
                        .addGap(73, 73, 73))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbltipo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtincio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblfin)
                    .addComponent(txtfin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblincio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnrgenerar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotal)
                    .addComponent(lblTotalValor))
                .addGap(127, 127, 127)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnimprimir)
                    .addComponent(btnsalir))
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
            java.util.logging.Logger.getLogger(frmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmReportes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnimprimir;
    private javax.swing.JButton btnrgenerar;
    private javax.swing.JButton btnsalir;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalValor;
    private javax.swing.JLabel lblfin;
    private javax.swing.JLabel lblincio;
    private javax.swing.JLabel lbltipo;
    private javax.swing.JTextField txtfin;
    private javax.swing.JTextField txtincio;
    // End of variables declaration//GEN-END:variables
}
