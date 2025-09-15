
package interfaz;

import dominio.*;
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class VentanaRegistrarEditorial extends javax.swing.JFrame implements Observer {

    private Libreria modelo;

    public VentanaRegistrarEditorial(Libreria unaLibreria) {
        this.modelo = unaLibreria;

        initComponents();
        
        this.modelo.addObserver(this);
        this.update(null,null);
    }
    
    @Override
    public void update(Observable o,Object obj){
       DefaultTableModel tableModel = (DefaultTableModel) tablaEditoriales.getModel();
       tableModel.setRowCount(0);

        for (Editorial e: this.modelo.getListaEditoriales()) {
            tableModel.addRow(new Object[]{e.getNombreEditorial(), e.getPaisOrigen()});
        }

       txtNombreEditorial.setText("");
       txtPaisDeOrigen.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        pnlRegistroEditorial = new javax.swing.JPanel();
        txtPaisDeOrigen = new javax.swing.JTextField();
        txtNombreEditorial = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnAgregarEditorial = new javax.swing.JButton();
        pnlListaEditorial = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        tableEditoriales = new javax.swing.JScrollPane();
        tablaEditoriales = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registrar editorial");
        getContentPane().setLayout(null);

        txtPaisDeOrigen.setText(" ");
        txtPaisDeOrigen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPaisDeOrigenActionPerformed(evt);
            }
        });

        txtNombreEditorial.setText(" ");

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel1.setText("Registrar editorial");

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setText("Nombre");

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel3.setText("País de origen");

        btnAgregarEditorial.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnAgregarEditorial.setText("Agregar");
        btnAgregarEditorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarEditorialActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlRegistroEditorialLayout = new javax.swing.GroupLayout(pnlRegistroEditorial);
        pnlRegistroEditorial.setLayout(pnlRegistroEditorialLayout);
        pnlRegistroEditorialLayout.setHorizontalGroup(
            pnlRegistroEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRegistroEditorialLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addContainerGap(237, Short.MAX_VALUE))
            .addGroup(pnlRegistroEditorialLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlRegistroEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(txtNombreEditorial, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(pnlRegistroEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPaisDeOrigen))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAgregarEditorial)
                .addGap(27, 27, 27))
        );
        pnlRegistroEditorialLayout.setVerticalGroup(
            pnlRegistroEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRegistroEditorialLayout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(pnlRegistroEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlRegistroEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreEditorial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPaisDeOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregarEditorial))
                .addGap(14, 14, 14))
        );

        getContentPane().add(pnlRegistroEditorial);
        pnlRegistroEditorial.setBounds(6, 6, 360, 120);

        jLabel4.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel4.setText("Lista de editoriales");

        tablaEditoriales.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        tablaEditoriales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nombre", "País de origen"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableEditoriales.setViewportView(tablaEditoriales);

        javax.swing.GroupLayout pnlListaEditorialLayout = new javax.swing.GroupLayout(pnlListaEditorial);
        pnlListaEditorial.setLayout(pnlListaEditorialLayout);
        pnlListaEditorialLayout.setHorizontalGroup(
            pnlListaEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlListaEditorialLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlListaEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlListaEditorialLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(tableEditoriales, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel4))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        pnlListaEditorialLayout.setVerticalGroup(
            pnlListaEditorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlListaEditorialLayout.createSequentialGroup()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(tableEditoriales, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        getContentPane().add(pnlListaEditorial);
        pnlListaEditorial.setBounds(10, 140, 388, 183);

        setBounds(0, 0, 418, 367);
    }// </editor-fold>//GEN-END:initComponents

    private void txtPaisDeOrigenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPaisDeOrigenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPaisDeOrigenActionPerformed

    private void btnAgregarEditorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarEditorialActionPerformed
        String nombre = txtNombreEditorial.getText().trim();
        String paisDeOrigen = txtPaisDeOrigen.getText().trim();
        if (nombre.isEmpty() || paisDeOrigen.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            txtNombreEditorial.setText("");
            txtPaisDeOrigen.setText("");
        } else {
            Editorial nuevaEditorial = new Editorial(nombre, paisDeOrigen);
            if (!this.modelo.registrarEditorial(nuevaEditorial)) {
                JOptionPane.showMessageDialog(null, "Ya fue registrada " + nombre, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        
    }//GEN-LAST:event_btnAgregarEditorialActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarEditorial;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel pnlListaEditorial;
    private javax.swing.JPanel pnlRegistroEditorial;
    private javax.swing.JTable tablaEditoriales;
    private javax.swing.JScrollPane tableEditoriales;
    private javax.swing.JTextField txtNombreEditorial;
    private javax.swing.JTextField txtPaisDeOrigen;
    // End of variables declaration//GEN-END:variables

}
