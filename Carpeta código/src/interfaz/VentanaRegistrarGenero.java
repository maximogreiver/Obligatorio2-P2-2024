package interfaz;

import dominio.*;
import java.util.*;
import javax.swing.JOptionPane;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class VentanaRegistrarGenero extends javax.swing.JFrame implements Observer {

    private Libreria modelo;

    public VentanaRegistrarGenero(Libreria unaLibreria) {
        this.modelo = unaLibreria;

        initComponents();
        this.modelo.addObserver(this);
        this.update(null, null);
    }

    public void update(Observable o, Object obj) {
        listaGeneros.setListData(this.modelo.getListaGeneros().toArray());

        txtNombreGenero.setText("");
        txtDescripcionGenero.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        panelRegistroGenero = new javax.swing.JPanel();
        txtNombreGenero = new javax.swing.JTextField();
        lblNombreGenero = new javax.swing.JLabel();
        lblDescripcionGenero = new javax.swing.JLabel();
        lblRegistroGenero = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDescripcionGenero = new javax.swing.JTextArea();
        btnAgregarGenero = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        lblListaGeneros = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        listaGeneros = new javax.swing.JList();

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registrar genero");

        txtNombreGenero.setText(" ");

        lblNombreGenero.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblNombreGenero.setText("Nombre");

        lblDescripcionGenero.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblDescripcionGenero.setText("Descripción");

        lblRegistroGenero.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblRegistroGenero.setText("Registro de género");

        txtDescripcionGenero.setColumns(20);
        txtDescripcionGenero.setRows(5);
        jScrollPane2.setViewportView(txtDescripcionGenero);

        btnAgregarGenero.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnAgregarGenero.setText("Agregar");
        btnAgregarGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarGeneroActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelRegistroGeneroLayout = new javax.swing.GroupLayout(panelRegistroGenero);
        panelRegistroGenero.setLayout(panelRegistroGeneroLayout);
        panelRegistroGeneroLayout.setHorizontalGroup(
            panelRegistroGeneroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRegistroGeneroLayout.createSequentialGroup()
                .addGroup(panelRegistroGeneroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRegistroGeneroLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(panelRegistroGeneroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblNombreGenero)
                            .addComponent(lblDescripcionGenero)
                            .addComponent(jScrollPane2)
                            .addComponent(lblRegistroGenero)
                            .addComponent(txtNombreGenero)))
                    .addGroup(panelRegistroGeneroLayout.createSequentialGroup()
                        .addGap(91, 91, 91)
                        .addComponent(btnAgregarGenero)))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        panelRegistroGeneroLayout.setVerticalGroup(
            panelRegistroGeneroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRegistroGeneroLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblRegistroGenero)
                .addGap(18, 18, 18)
                .addComponent(lblNombreGenero)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombreGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDescripcionGenero)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAgregarGenero)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        lblListaGeneros.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblListaGeneros.setText("Lista de géneros");

        listaGeneros.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jScrollPane3.setViewportView(listaGeneros);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblListaGeneros)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lblListaGeneros)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelRegistroGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelRegistroGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 9, Short.MAX_VALUE))
        );

        setBounds(0, 0, 530, 343);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarGeneroActionPerformed
        String nombre = txtNombreGenero.getText().trim();
        String descripcion = txtDescripcionGenero.getText().trim();

        if (nombre.isEmpty() || descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            txtNombreGenero.setText("");
            txtDescripcionGenero.setText("");
        } else {
            Genero pruebaGenero = new Genero(nombre, descripcion);
            if (!this.modelo.registrarGenero(pruebaGenero)) {
                JOptionPane.showMessageDialog(null, "Ya existe ese genero", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnAgregarGeneroActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarGenero;
    private javax.swing.JList<String> jList1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblDescripcionGenero;
    private javax.swing.JLabel lblListaGeneros;
    private javax.swing.JLabel lblNombreGenero;
    private javax.swing.JLabel lblRegistroGenero;
    private javax.swing.JList listaGeneros;
    private javax.swing.JPanel panelRegistroGenero;
    private javax.swing.JTextArea txtDescripcionGenero;
    private javax.swing.JTextField txtNombreGenero;
    // End of variables declaration//GEN-END:variables
}
