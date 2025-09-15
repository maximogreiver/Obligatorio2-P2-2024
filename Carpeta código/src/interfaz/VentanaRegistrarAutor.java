
package interfaz;

import dominio.*;
import java.util.*;
import javax.swing.JOptionPane;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class VentanaRegistrarAutor extends javax.swing.JFrame implements Observer{
    
    private Libreria modelo;
    
    public VentanaRegistrarAutor(Libreria unaLibreria) {
        this.modelo = unaLibreria;
        
        initComponents();
        
        this.modelo.addObserver(this);
        this.update(null,null);
        
        cargarListaGeneros();
    }

    @Override
    public void update(Observable o,Object obj){
       listaGenerosDisponibles.setListData(this.modelo.getListaGeneros().toArray());
       listaAutores.setListData(this.modelo.getListaAutores().toArray());
       
       txtNombreAutor.setText("");
       txtNacionalidad.setText("");
       listaGenerosDisponibles.clearSelection();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtNombreAutor = new javax.swing.JTextField();
        txtNacionalidad = new javax.swing.JTextField();
        lblNombreAutor = new javax.swing.JLabel();
        lblNacionalidad = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaGenerosDisponibles = new javax.swing.JList();
        lblGenerosDisponibles = new javax.swing.JLabel();
        btnAgregar = new javax.swing.JButton();
        lblAgregarAutor = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblListaAutores = new javax.swing.JLabel();
        JScrollPane2 = new javax.swing.JScrollPane();
        listaAutores = new javax.swing.JList();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registrar autor");
        getContentPane().setLayout(null);

        txtNombreAutor.setText(" ");

        txtNacionalidad.setText(" ");

        lblNombreAutor.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblNombreAutor.setText("Nombre");

        lblNacionalidad.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblNacionalidad.setText("Nacionalidad");
        lblNacionalidad.setToolTipText("");

        listaGenerosDisponibles.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jScrollPane1.setViewportView(listaGenerosDisponibles);

        lblGenerosDisponibles.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblGenerosDisponibles.setText("Géneros");

        btnAgregar.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        lblAgregarAutor.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblAgregarAutor.setText("Registrar autor");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(btnAgregar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblGenerosDisponibles)
                        .addGap(152, 160, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblNombreAutor)
                                    .addComponent(lblAgregarAutor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtNombreAutor))
                                .addGap(25, 25, 25)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(lblNacionalidad)
                                        .addGap(0, 3, Short.MAX_VALUE))
                                    .addComponent(txtNacionalidad))))
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblAgregarAutor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreAutor)
                    .addComponent(lblNacionalidad))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreAutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNacionalidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(lblGenerosDisponibles)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAgregar)
                .addGap(18, 18, 18))
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(10, 10, 230, 300);

        lblListaAutores.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblListaAutores.setText("Lista de autores");

        listaAutores.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        listaAutores.setModel(new javax.swing.AbstractListModel() {
            String[] strings = { "" };
            public int getSize() { return strings.length; }
            public Object getElementAt(int i) { return strings[i]; }
        });
        listaAutores.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        listaAutores.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listaAutoresMouseClicked(evt);
            }
        });
        listaAutores.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listaAutoresValueChanged(evt);
            }
        });
        JScrollPane2.setViewportView(listaAutores);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblListaAutores)
                    .addComponent(JScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblListaAutores)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2);
        jPanel2.setBounds(249, 20, 310, 300);

        setBounds(0, 0, 601, 368);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
      String nombreAutor=txtNombreAutor.getText().trim();
       String nacionalidad=txtNacionalidad.getText().trim();
       ArrayList<Genero> generosSeleccionados = new ArrayList<Genero>(listaGenerosDisponibles.getSelectedValuesList());
       if (nombreAutor.isEmpty() || nacionalidad.isEmpty() || generosSeleccionados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            txtNombreAutor.setText("");
            txtNacionalidad.setText("");
            listaGenerosDisponibles.clearSelection();
        } else {
            Autor nuevoAutor = new Autor(nombreAutor, nacionalidad, generosSeleccionados);
            if (!this.modelo.registrarAutor(nuevoAutor)) {
                JOptionPane.showMessageDialog(null, "Ya fue registrado " + nombreAutor, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void listaAutoresValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listaAutoresValueChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_listaAutoresValueChanged

    private void listaAutoresMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listaAutoresMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_listaAutoresMouseClicked

    private void cargarListaGeneros() {
        listaGenerosDisponibles.setListData(this.modelo.getListaGeneros().toArray());
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane JScrollPane2;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAgregarAutor;
    private javax.swing.JLabel lblGenerosDisponibles;
    private javax.swing.JLabel lblListaAutores;
    private javax.swing.JLabel lblNacionalidad;
    private javax.swing.JLabel lblNombreAutor;
    private javax.swing.JList listaAutores;
    private javax.swing.JList listaGenerosDisponibles;
    private javax.swing.JTextField txtNacionalidad;
    private javax.swing.JTextField txtNombreAutor;
    // End of variables declaration//GEN-END:variables
}
