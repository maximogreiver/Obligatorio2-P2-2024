package interfaz;

import dominio.*;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JOptionPane;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class VentanaVentas extends javax.swing.JFrame implements Observer {

    private Libreria modelo;
    private Venta ventaActual;

    public VentanaVentas(Libreria unaLibreria) {
        this.modelo = unaLibreria;
        this.ventaActual = new Venta();
        initComponents();

        this.modelo.addObserver(this);
        this.update(null, null);
    }
    
    @Override
    public void update(Observable o, Object obj) {
        cargarLibros();
        cargarPedido();

        listaLibrosVendidos.clearSelection();
        listaLibrosVentas.clearSelection();

        txtCliente.setText("");
        dateFecha.setText("");
        lblFacturaNumero.setText("" + Venta.getContadorVentas() );
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblFacturasTexto = new javax.swing.JLabel();
        lblFacturaNumero = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        listaLibrosVendidos = new javax.swing.JList();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaLibrosVentas = new javax.swing.JList();
        btnFlechaDerecha = new javax.swing.JButton();
        btnFlechaIzquierda = new javax.swing.JButton();
        lblLibrosVentas = new javax.swing.JLabel();
        lblVenta = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        btnRegistrarVenta = new javax.swing.JButton();
        btnCancelarVenta = new javax.swing.JButton();
        lblTotalVendido = new javax.swing.JLabel();
        dateFecha = new javax.swing.JFormattedTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Venta de libros");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(null);

        lblFacturasTexto.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblFacturasTexto.setText("Factura:");

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel1.setText("Cliente:");

        lblFecha.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblFecha.setText("Fecha:");

        listaLibrosVendidos.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        listaLibrosVendidos.setModel(new javax.swing.AbstractListModel() {
            String[] strings = { "" };
            public int getSize() { return strings.length; }
            public Object getElementAt(int i) { return strings[i]; }
        });
        listaLibrosVendidos.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listaLibrosVendidosValueChanged(evt);
            }
        });
        jScrollPane2.setViewportView(listaLibrosVendidos);

        listaLibrosVentas.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        listaLibrosVentas.setModel(new javax.swing.AbstractListModel() {
            String[] strings = { "" };
            public int getSize() { return strings.length; }
            public Object getElementAt(int i) { return strings[i]; }
        });
        listaLibrosVentas.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listaLibrosVentasValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(listaLibrosVentas);

        btnFlechaDerecha.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnFlechaDerecha.setText("->");
        btnFlechaDerecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFlechaDerechaActionPerformed(evt);
            }
        });

        btnFlechaIzquierda.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnFlechaIzquierda.setText("<-");
        btnFlechaIzquierda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFlechaIzquierdaActionPerformed(evt);
            }
        });

        lblLibrosVentas.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblLibrosVentas.setText("Libros");

        lblVenta.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblVenta.setText("Venta");

        lblTotal.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblTotal.setText("0");

        btnRegistrarVenta.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnRegistrarVenta.setText("Registrar");
        btnRegistrarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarVentaActionPerformed(evt);
            }
        });

        btnCancelarVenta.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnCancelarVenta.setText("Cancelar");
        btnCancelarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarVentaActionPerformed(evt);
            }
        });

        lblTotalVendido.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblTotalVendido.setText("Total: $");

        try {
            dateFecha.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##-##-##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        dateFecha.setToolTipText("dd-mm-aa");
        dateFecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateFechaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(btnCancelarVenta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRegistrarVenta)
                .addGap(97, 97, 97))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lblFacturasTexto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblFacturaNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblLibrosVentas)
                        .addGap(214, 214, 214)
                        .addComponent(lblVenta))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(235, 235, 235)
                        .addComponent(lblTotalVendido, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(lblFecha)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(dateFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnFlechaDerecha, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnFlechaIzquierda, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(9, 9, 9)))))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFacturaNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFacturasTexto))
                        .addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblFecha)
                            .addComponent(dateFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(52, 52, 52)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLibrosVentas, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblVenta))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnFlechaDerecha)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnFlechaIzquierda)
                        .addGap(97, 97, 97))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotalVendido, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(7, 7, 7)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRegistrarVenta)
                            .addComponent(btnCancelarVenta))
                        .addContainerGap(19, Short.MAX_VALUE))))
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(10, 10, 490, 360);

        setBounds(0, 0, 528, 415);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarVentaActionPerformed
        txtCliente.setText("");
        dateFecha.setText("");
        
        this.ventaActual.vaciarPedido();
        cargarPedido();
        
        lblTotal.setText("" + this.ventaActual.getTotalFactura());
    }//GEN-LAST:event_btnCancelarVentaActionPerformed

    private void btnFlechaDerechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFlechaDerechaActionPerformed

        Libro libroSeleccionado = (Libro) listaLibrosVentas.getSelectedValue();
        if (libroSeleccionado != null) {
            ventaActual.agregarLibro(libroSeleccionado);
            cargarPedido();
            listaLibrosVentas.clearSelection();
            lblTotal.setText("" + this.ventaActual.getTotalFactura());
        } else {
            JOptionPane.showMessageDialog(null, "Selecciona un libro.");
        }

        listaLibrosVentas.clearSelection();
    }//GEN-LAST:event_btnFlechaDerechaActionPerformed

    private void btnFlechaIzquierdaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFlechaIzquierdaActionPerformed
        
        if (listaLibrosVendidos.getSelectedValue() == null) {
            JOptionPane.showMessageDialog(null, "Selecciona un libro para sacar", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            String titulo= this.ventaActual.obtenerTitulo((String)listaLibrosVendidos.getSelectedValue() );
            ventaActual.removerLibro(this.modelo.buscarLibroPorTitulo( titulo , this.ventaActual.getPedido()));
            cargarPedido();
            listaLibrosVendidos.clearSelection();
            lblTotal.setText("" + this.ventaActual.getTotalFactura());
        }

        listaLibrosVendidos.clearSelection();
    }//GEN-LAST:event_btnFlechaIzquierdaActionPerformed

    private void btnRegistrarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarVentaActionPerformed
        this.ventaActual.setCliente(txtCliente.getText().trim());
        this.ventaActual.setFecha(dateFecha.getText());
        this.ventaActual.setNroFactura(Venta.getContadorVentas());
        int dia= Integer.parseInt(dateFecha.getText().substring(0,2));
        int mes= Integer.parseInt(dateFecha.getText().substring(3,5));
        
        if(ventaActual.getFecha().isEmpty() || ventaActual.getPedido().isEmpty()){
            JOptionPane.showMessageDialog(null, "El campo fecha es obligatorio, y debes tener libros en el pedido", "Error", JOptionPane.ERROR_MESSAGE);
        } else if( dia < 1 || dia > 31 || mes<1 || mes > 12 ) {
            JOptionPane.showMessageDialog(null, "La fecha es invalida", "Error", JOptionPane.ERROR_MESSAGE);
        } else{
            boolean[] resultadoVenta = this.modelo.registrarVenta(ventaActual);
            if(resultadoVenta[1]){
                JOptionPane.showMessageDialog(null, "No se vendió ningun libro", "Error", JOptionPane.ERROR_MESSAGE);
            }else if(resultadoVenta[0]){
                lblTotal.setText("" + ventaActual.getTotalFactura());
                JOptionPane.showMessageDialog(null, "Se vendieron todos los que pudieron", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        this.ventaActual = new Venta();
        System.out.println(this.modelo.getListaVentas());
        cargarPedido();
        lblTotal.setText("" + this.ventaActual.getTotalFactura());
        dateFecha.setText("");
    }//GEN-LAST:event_btnRegistrarVentaActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        lblFacturaNumero.setText("" + Venta.getContadorVentas() );
    }//GEN-LAST:event_formWindowOpened

    private void listaLibrosVentasValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listaLibrosVentasValueChanged
        // TODO add your handling code here:
        listaLibrosVendidos.clearSelection();
    }//GEN-LAST:event_listaLibrosVentasValueChanged

    private void listaLibrosVendidosValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listaLibrosVendidosValueChanged
        // TODO add your handling code here:
        listaLibrosVentas.clearSelection();
    }//GEN-LAST:event_listaLibrosVendidosValueChanged

    private void dateFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateFechaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateFechaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelarVenta;
    private javax.swing.JButton btnFlechaDerecha;
    private javax.swing.JButton btnFlechaIzquierda;
    private javax.swing.JButton btnRegistrarVenta;
    private javax.swing.JFormattedTextField dateFecha;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblFacturaNumero;
    private javax.swing.JLabel lblFacturasTexto;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblLibrosVentas;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalVendido;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JList listaLibrosVendidos;
    private javax.swing.JList listaLibrosVentas;
    private javax.swing.JTextField txtCliente;
    // End of variables declaration//GEN-END:variables


    public void cargarLibros() {
        listaLibrosVentas.setListData(this.modelo.getListaLibros().toArray());
    }

    public void cargarPedido() {
        ArrayList<String> librosVendidos = new ArrayList<>();
        for (Libro libro : this.ventaActual.getPedido().keySet()) {
            librosVendidos.add(this.ventaActual.getPedido().get(libro) + " - " + libro.getTitulo() + " - " + libro.getPrecioVenta());
        }
        listaLibrosVendidos.setListData(librosVendidos.toArray());
    }

}
