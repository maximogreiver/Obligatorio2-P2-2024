
package interfaz;

import dominio.*;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JOptionPane;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class VentanaAnularVenta extends javax.swing.JFrame implements Observer{

    private Libreria modelo;
    
    public VentanaAnularVenta(Libreria unaLibreria) {
        this.modelo = unaLibreria;
        initComponents();

        this.modelo.addObserver(this);
        this.update(null, null);
    }
    
    @Override
    public void update(Observable o, Object arg) {
        txtBorrarVenta.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtBorrarVenta = new javax.swing.JTextField();
        btnEliminarVenta = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Anular venta");
        getContentPane().setLayout(null);

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setText("Eliminar venta");

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel1.setText("Ingrese número de venta:");

        txtBorrarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBorrarVentaActionPerformed(evt);
            }
        });

        btnEliminarVenta.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnEliminarVenta.setText("Eliminar");
        btnEliminarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarVentaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addContainerGap(316, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBorrarVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEliminarVenta)
                        .addGap(33, 33, 33))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel2)
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEliminarVenta)
                    .addComponent(txtBorrarVenta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(6, 0, 449, 110);

        setBounds(0, 0, 510, 145);
    }// </editor-fold>//GEN-END:initComponents

    private void txtBorrarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBorrarVentaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBorrarVentaActionPerformed

    private void btnEliminarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarVentaActionPerformed
        // TODO add your handling code here:
        try {
            int factura = (Integer.parseInt(txtBorrarVenta.getText()));
        
            if(factura > this.modelo.cantidadDeVentasRealizadas()){
                JOptionPane.showMessageDialog(null, "Seleccione un numero de factura valido", "Error", JOptionPane.ERROR_MESSAGE);
            }else{
                Venta borrarVenta = this.modelo.buscarVentaPorFactura(factura);
                if (borrarVenta == null){ 
                        JOptionPane.showMessageDialog(null, "Esa venta ya fue eliminada", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else{

                    JOptionPane.showMessageDialog(null, 
                            "La venta que deseas eliminar es: " + "\n" 
                            + "Fecha: " + borrarVenta.getFecha() + "\n"
                            + "Cliente: " + borrarVenta.getCliente() + "\n"
                            + "Pedido: " + borrarVenta.getPedido() + "\n"
                            + "Total factura: "+ borrarVenta.getTotalFactura() + "$" , 
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    int confirmacion = JOptionPane.showConfirmDialog(null, "¿Deseas continuar?", "Confirmación", JOptionPane.YES_NO_OPTION); 
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        borrarVenta.anulacionVenta();
                        this.modelo.eliminarVenta(borrarVenta);
                        JOptionPane.showMessageDialog(null, "Venta eliminada con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    }    
                }
            }         
        }catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor ingrese ingrese un numero", "Error", JOptionPane.ERROR_MESSAGE);
        }  
    }//GEN-LAST:event_btnEliminarVentaActionPerformed

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminarVenta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtBorrarVenta;
    // End of variables declaration//GEN-END:variables

}
