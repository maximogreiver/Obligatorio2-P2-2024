
package interfaz;

import dominio.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class VentanaConsultaVenta extends javax.swing.JFrame implements Observer {

    private Libreria modelo;

    public VentanaConsultaVenta(Libreria unaLibreria) {
        this.modelo = unaLibreria;
        initComponents();

        this.modelo.addObserver(this);
        this.update(null, null);
    }
    
    @Override
    public void update(Observable o, Object obj) {

        cargarListaLibros();
        if (!txtIsbn.getText().isEmpty()) {
            cargarTablaSegunIsbn(txtIsbn.getText());
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelConsulta = new javax.swing.JPanel();
        lblIsbn = new javax.swing.JLabel();
        txtIsbn = new javax.swing.JTextField();
        btnTresPuntos = new javax.swing.JButton();
        btnConsultar = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();
        panelTabla = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaVentas = new javax.swing.JTable();
        lblEjemplaresVendidosTitulo = new javax.swing.JLabel();
        lblCantidadRecaudado = new javax.swing.JLabel();
        lblTotalGanancia = new javax.swing.JLabel();
        lblTotalRecaudado = new javax.swing.JLabel();
        lblCantidadVendidos = new javax.swing.JLabel();
        lblCantidadGanancia = new javax.swing.JLabel();
        lblLibroBuscado = new javax.swing.JLabel();
        panelLista = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        listaLibros = new javax.swing.JList();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Consulta de ventas");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(null);

        lblIsbn.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblIsbn.setText("Isbn");

        txtIsbn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIsbnActionPerformed(evt);
            }
        });

        btnTresPuntos.setText("...");
        btnTresPuntos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTresPuntosActionPerformed(evt);
            }
        });

        btnConsultar.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });

        btnExportar.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnExportar.setText("Exportar");
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelConsultaLayout = new javax.swing.GroupLayout(panelConsulta);
        panelConsulta.setLayout(panelConsultaLayout);
        panelConsultaLayout.setHorizontalGroup(
            panelConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelConsultaLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblIsbn)
                .addGap(18, 18, 18)
                .addComponent(txtIsbn, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTresPuntos)
                .addGap(26, 26, 26)
                .addComponent(btnConsultar)
                .addGap(18, 18, 18)
                .addComponent(btnExportar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelConsultaLayout.setVerticalGroup(
            panelConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelConsultaLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(panelConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIsbn)
                    .addComponent(txtIsbn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTresPuntos)
                    .addComponent(btnConsultar)
                    .addComponent(btnExportar))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        getContentPane().add(panelConsulta);
        panelConsulta.setBounds(17, 16, 470, 50);

        tablaVentas.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        tablaVentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha", "Cliente", "Factura", "Cantidad", "Precio", "Importe"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaVentas.setToolTipText("");
        tablaVentas.setShowGrid(true);
        tablaVentas.getTableHeader().setResizingAllowed(false);
        tablaVentas.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tablaVentas);

        lblEjemplaresVendidosTitulo.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblEjemplaresVendidosTitulo.setText("Ejemplares vendidos");

        lblCantidadRecaudado.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblCantidadRecaudado.setForeground(new java.awt.Color(0, 0, 255));
        lblCantidadRecaudado.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblTotalGanancia.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblTotalGanancia.setText("Total ganancia");

        lblTotalRecaudado.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblTotalRecaudado.setText("Total recaudado");

        lblCantidadVendidos.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblCantidadVendidos.setForeground(new java.awt.Color(0, 0, 255));
        lblCantidadVendidos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblCantidadGanancia.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblCantidadGanancia.setForeground(new java.awt.Color(0, 0, 255));
        lblCantidadGanancia.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblLibroBuscado.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblLibroBuscado.setForeground(new java.awt.Color(0, 0, 255));
        lblLibroBuscado.setText("Título");

        javax.swing.GroupLayout panelTablaLayout = new javax.swing.GroupLayout(panelTabla);
        panelTabla.setLayout(panelTablaLayout);
        panelTablaLayout.setHorizontalGroup(
            panelTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTablaLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 481, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
            .addGroup(panelTablaLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(panelTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelTablaLayout.createSequentialGroup()
                        .addGroup(panelTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelTablaLayout.createSequentialGroup()
                                .addComponent(lblEjemplaresVendidosTitulo)
                                .addGap(52, 52, 52)
                                .addComponent(lblTotalRecaudado))
                            .addGroup(panelTablaLayout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(lblCantidadVendidos, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(116, 116, 116)
                                .addComponent(lblCantidadRecaudado, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelTablaLayout.createSequentialGroup()
                                .addComponent(lblTotalGanancia)
                                .addGap(52, 52, 52))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTablaLayout.createSequentialGroup()
                                .addComponent(lblCantidadGanancia, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(63, 63, 63))))
                    .addGroup(panelTablaLayout.createSequentialGroup()
                        .addComponent(lblLibroBuscado, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        panelTablaLayout.setVerticalGroup(
            panelTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTablaLayout.createSequentialGroup()
                .addGroup(panelTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelTablaLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCantidadGanancia, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelTablaLayout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(lblLibroBuscado)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(panelTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEjemplaresVendidosTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotalRecaudado)
                            .addComponent(lblTotalGanancia))
                        .addGap(4, 4, 4)
                        .addGroup(panelTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTablaLayout.createSequentialGroup()
                                .addComponent(lblCantidadVendidos, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(lblCantidadRecaudado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );

        getContentPane().add(panelTabla);
        panelTabla.setBounds(20, 80, 500, 320);

        listaLibros.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        listaLibros.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        listaLibros.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listaLibrosValueChanged(evt);
            }
        });
        jScrollPane2.setViewportView(listaLibros);

        javax.swing.GroupLayout panelListaLayout = new javax.swing.GroupLayout(panelLista);
        panelLista.setLayout(panelListaLayout);
        panelListaLayout.setHorizontalGroup(
            panelListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelListaLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );
        panelListaLayout.setVerticalGroup(
            panelListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelListaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        getContentPane().add(panelLista);
        panelLista.setBounds(300, 20, 280, 360);

        setBounds(0, 0, 624, 442);
    }// </editor-fold>//GEN-END:initComponents

    private void txtIsbnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIsbnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIsbnActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        panelLista.setVisible(false);
    }//GEN-LAST:event_formWindowOpened

    private void btnTresPuntosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTresPuntosActionPerformed
        if (!panelLista.isVisible()) {
            panelLista.setVisible(true);
            cargarListaLibros();
            getContentPane().setComponentZOrder(panelLista, 0);
            getContentPane().repaint();
        } else {
            panelLista.setVisible(false);
        }
    }//GEN-LAST:event_btnTresPuntosActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        // TODO add your handling code here:
        String isbn = txtIsbn.getText().trim();
        Libro libroEncontrado = this.modelo.buscarLibroPorIsbn(isbn);
        if (isbn.equals("")) {
            JOptionPane.showMessageDialog(null, "El campo es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            if (libroEncontrado != null) {
                lblLibroBuscado.setText(libroEncontrado.getTitulo());
                cargarTablaSegunIsbn(isbn);
            } else {
                JOptionPane.showMessageDialog(null, "No existe ese ISBN", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void listaLibrosValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listaLibrosValueChanged
        // TODO add your handling code here:        
        String isbn = (String) listaLibros.getSelectedValue();

        if (isbn != null) {
            int indiceGuion = isbn.indexOf(" - ");
            String nuevoIsbn = isbn.substring(0, indiceGuion);
            txtIsbn.setText(nuevoIsbn);
            lblLibroBuscado.setText(this.modelo.buscarLibroPorIsbn(nuevoIsbn).getTitulo());

            cargarTablaSegunIsbn(nuevoIsbn);
            panelLista.setVisible(false);
        }
        System.out.println("hola");
    }//GEN-LAST:event_listaLibrosValueChanged

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed

            ArchivoGrabacion arch = new ArchivoGrabacion("..\\Carpeta código\\src\\prueba\\archivo.txt");
            
            DefaultTableModel modeloTabla = (DefaultTableModel) tablaVentas.getModel();
            if (modeloTabla.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No hay datos para exportar", "Error", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Se exportaron los datos con exito", "Exportacion exitosa", JOptionPane.INFORMATION_MESSAGE);
            }
            int filas = modeloTabla.getRowCount();

            arch.grabarLinea( "Fecha ; Cliente; Factura ; Cantidad ; Precio ; Importe");
            
            for (int i = 0; i < filas; i++) {
                String fecha = (String) modeloTabla.getValueAt(i, 0);
                String cliente = (String) modeloTabla.getValueAt(i, 1);
                int factura = (int) modeloTabla.getValueAt(i, 2);
                int cantidad = (int) modeloTabla.getValueAt(i, 3);
                int precio = (int) modeloTabla.getValueAt(i, 4);
                int importe = (int) modeloTabla.getValueAt(i, 5);

                arch.grabarLinea(fecha + " ; " + cliente + " ; " + factura + " ; " + cantidad + " ; " + precio + " ; " + importe);    
            }
            
            arch.cerrar();
        
    }//GEN-LAST:event_btnExportarActionPerformed

    public void cargarListaLibros() {
        ArrayList<String> librosExistentes = new ArrayList<>();
        for (Libro libro : this.modelo.getListaLibros()) {
            librosExistentes.add(libro.getIsbn() + " - " + libro.getTitulo());
        }
        listaLibros.setListData(librosExistentes.toArray());
    }

    public void cargarTablaSegunIsbn(String isbn) {
        DefaultTableModel modeloTabla = (DefaultTableModel) tablaVentas.getModel();
        modeloTabla.setRowCount(0);

        int ejemplaresVendidos = 0;
        int totalRecaudado = 0;
        int totalGanancia = 0;

        for (Venta v : this.modelo.getListaVentas()) {
            for (Libro libro : v.getPedido().keySet()) {
                if (libro.getIsbn().equals(isbn)) {
                    String fecha = v.getFecha();
                    String cliente = v.getCliente();
                    int factura = v.getNroFactura();
                    int cantidadVendida = v.getPedido().get(libro);
                    int precioVendido = libro.getPrecioVenta();
                    int totalVendido = v.getTotalFactura();

                    ejemplaresVendidos += cantidadVendida;
                    totalGanancia += ((libro.getPrecioVenta() - libro.getPrecioCosto()) * cantidadVendida);
                    totalRecaudado += totalVendido;

                    modeloTabla.addRow(new Object[]{fecha, cliente, factura, cantidadVendida, precioVendido, totalVendido});
                }
            }
        }
        lblCantidadVendidos.setText(ejemplaresVendidos + "");
        lblCantidadGanancia.setText(totalGanancia + "");
        lblCantidadRecaudado.setText(totalRecaudado + "");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnTresPuntos;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblCantidadGanancia;
    private javax.swing.JLabel lblCantidadRecaudado;
    private javax.swing.JLabel lblCantidadVendidos;
    private javax.swing.JLabel lblEjemplaresVendidosTitulo;
    private javax.swing.JLabel lblIsbn;
    private javax.swing.JLabel lblLibroBuscado;
    private javax.swing.JLabel lblTotalGanancia;
    private javax.swing.JLabel lblTotalRecaudado;
    private javax.swing.JList listaLibros;
    private javax.swing.JPanel panelConsulta;
    private javax.swing.JPanel panelLista;
    private javax.swing.JPanel panelTabla;
    private javax.swing.JTable tablaVentas;
    private javax.swing.JTextField txtIsbn;
    // End of variables declaration//GEN-END:variables
}
