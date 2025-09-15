package interfaz;

import dominio.*;
import java.awt.Image;
import java.io.File;
import java.util.*;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class VentanaRegistrarLibro extends javax.swing.JFrame implements Observer {

    private Libreria modelo;
    private String urlImagen;

    public VentanaRegistrarLibro(Libreria unaLibreria) {
        this.modelo = unaLibreria;
        initComponents();

        cargarListaGeneros();
        cargarListaEditoriales();

        this.modelo.addObserver(this);
        this.update(null, null);
    }
    
    @Override
    public void update(Observable o, Object obj) {

        listaGenerosLibro.setListData(this.modelo.getListaGeneros().toArray());
        listaEditorialesLibro.setListData(this.modelo.getListaEditoriales().toArray());

        txtIsbn.setText("");
        txtTitulo.setText("");
        spnCosto.setValue(0);
        spnVenta.setValue(0);
        spnStock.setValue(0);
        lblVisualizar.setIcon(null);

        listaEditorialesLibro.clearSelection();
        listaGenerosLibro.clearSelection();
        listaAutoresLibro.clearSelection();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lblListaAutoresLibro = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaAutoresLibro = new javax.swing.JList();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        listaEditorialesLibro = new javax.swing.JList();
        jScrollPane3 = new javax.swing.JScrollPane();
        listaGenerosLibro = new javax.swing.JList();
        jLabel3 = new javax.swing.JLabel();
        lblisbn = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        spnVenta = new javax.swing.JSpinner();
        jLabel8 = new javax.swing.JLabel();
        spnStock = new javax.swing.JSpinner();
        lblRegistoLibro = new javax.swing.JLabel();
        btnRegistrarLibro = new javax.swing.JButton();
        txtIsbn = new javax.swing.JTextField();
        txtTitulo = new javax.swing.JTextField();
        lblCosto = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        spnCosto = new javax.swing.JSpinner();
        lblSubirImagen = new javax.swing.JLabel();
        btnSubirImagen = new javax.swing.JButton();
        lblVisualizar = new javax.swing.JLabel();

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registrar libro");
        getContentPane().setLayout(null);

        lblListaAutoresLibro.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblListaAutoresLibro.setText("Lista de autores");

        listaAutoresLibro.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        listaAutoresLibro.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(listaAutoresLibro);

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setText("Lista de editoriales");

        listaEditorialesLibro.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        listaEditorialesLibro.setModel(new javax.swing.AbstractListModel() {
            String[] strings = { "" };
            public int getSize() { return strings.length; }
            public Object getElementAt(int i) { return strings[i]; }
        });
        listaEditorialesLibro.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(listaEditorialesLibro);

        listaGenerosLibro.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        listaGenerosLibro.setModel(new javax.swing.AbstractListModel() {
            String[] strings = { "" };
            public int getSize() { return strings.length; }
            public Object getElementAt(int i) { return strings[i]; }
        });
        listaGenerosLibro.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        listaGenerosLibro.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listaGenerosLibroValueChanged(evt);
            }
        });
        jScrollPane3.setViewportView(listaGenerosLibro);

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel3.setText("Lista de géneros");

        lblisbn.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblisbn.setText("Isbn");

        lblTitulo.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblTitulo.setText("Título");

        spnVenta.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        jLabel8.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel8.setText("Stock");

        spnStock.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        lblRegistoLibro.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblRegistoLibro.setText("Registro de libro");

        btnRegistrarLibro.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnRegistrarLibro.setText("Agregar");
        btnRegistrarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarLibroActionPerformed(evt);
            }
        });

        lblCosto.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblCosto.setText("Precio costo");

        jLabel7.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel7.setText("Precio venta");

        spnCosto.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        spnCosto.setToolTipText("");

        lblSubirImagen.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblSubirImagen.setText("Imagen");

        btnSubirImagen.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnSubirImagen.setText("Subir imagen");
        btnSubirImagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubirImagenActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(49, 49, 49)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblListaAutoresLibro)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(lblRegistoLibro))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblisbn)
                            .addComponent(txtIsbn, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblCosto)
                            .addComponent(spnCosto, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTitulo)
                            .addComponent(spnVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(42, 42, 42)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(spnStock, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblSubirImagen)
                            .addComponent(btnSubirImagen))
                        .addGap(18, 18, 18)
                        .addComponent(lblVisualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnRegistrarLibro)))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(lblRegistoLibro)
                .addGap(8, 8, 8)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblListaAutoresLibro, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(jLabel3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblisbn)
                                    .addComponent(lblTitulo)
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(spnStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtIsbn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(13, 13, 13)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblCosto, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7)
                                    .addComponent(lblSubirImagen))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(spnCosto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(spnVenta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnSubirImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(lblVisualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(btnRegistrarLibro)))
                .addContainerGap(84, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(10, 10, 630, 410);

        setBounds(0, 0, 663, 446);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarLibroActionPerformed
        try {
            String isbn = txtIsbn.getText().trim();
            String titulo = txtTitulo.getText().trim();
            int stock =  (Integer) spnStock.getValue();
            int costo =  (Integer)spnCosto.getValue() ;
            int venta = (Integer) spnVenta.getValue() ;

            if (this.urlImagen == null || this.urlImagen.isEmpty()) {
               this.urlImagen = "Sin foto";
            }   
            
            Editorial editorialSeleccionada = (Editorial) listaEditorialesLibro.getSelectedValue();
            Genero generoSeleccionado = (Genero) listaGenerosLibro.getSelectedValue();
            Autor autorSeleccionado = (Autor) listaAutoresLibro.getSelectedValue();

            if (autorSeleccionado == null || generoSeleccionado == null || editorialSeleccionada == null || isbn.isEmpty() || titulo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                Libro nuevoLibro = new Libro(isbn, titulo, stock, costo, venta, editorialSeleccionada, generoSeleccionado, autorSeleccionado, this.urlImagen);
                if (!this.modelo.registrarLibro(nuevoLibro)) {
                    JOptionPane.showMessageDialog(null, "Ya fue registrado el " + isbn, "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    this.urlImagen = "Sin foto";
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor ingrese ingrese valores válidos", "Error", JOptionPane.ERROR_MESSAGE);
        }           

    }//GEN-LAST:event_btnRegistrarLibroActionPerformed


    private void btnSubirImagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubirImagenActionPerformed

        JFileChooser buscadorDeImagen = new JFileChooser();
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("Imagenes", "jpg", "jpeg", "png");
        buscadorDeImagen.setFileFilter(filtro);
        buscadorDeImagen.setAcceptAllFileFilterUsed(false);

        int seleccion = buscadorDeImagen.showOpenDialog(null);

        if (seleccion == JFileChooser.APPROVE_OPTION) {
            File imagenSeleccionada = buscadorDeImagen.getSelectedFile();
            this.urlImagen = imagenSeleccionada.getAbsolutePath();

            ImageIcon imagen = new ImageIcon(this.urlImagen);

            Image imagenEscalada = imagen.getImage().getScaledInstance(
                    lblVisualizar.getWidth(),
                    lblVisualizar.getHeight(),
                    Image.SCALE_SMOOTH
            );

            lblVisualizar.setIcon(new ImageIcon(imagenEscalada));
        }


    }//GEN-LAST:event_btnSubirImagenActionPerformed

    private void listaGenerosLibroValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listaGenerosLibroValueChanged
        // TODO add your handling code here:
        cargarListaAutores();
    }//GEN-LAST:event_listaGenerosLibroValueChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegistrarLibro;
    private javax.swing.JButton btnSubirImagen;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblCosto;
    private javax.swing.JLabel lblListaAutoresLibro;
    private javax.swing.JLabel lblRegistoLibro;
    private javax.swing.JLabel lblSubirImagen;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblVisualizar;
    private javax.swing.JLabel lblisbn;
    private javax.swing.JList listaAutoresLibro;
    private javax.swing.JList listaEditorialesLibro;
    private javax.swing.JList listaGenerosLibro;
    private javax.swing.JSpinner spnCosto;
    private javax.swing.JSpinner spnStock;
    private javax.swing.JSpinner spnVenta;
    private javax.swing.JTextField txtIsbn;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables

    private void cargarListaGeneros() {
        listaGenerosLibro.setListData(this.modelo.getListaGeneros().toArray());
    }

    private void cargarListaAutores() {
        ArrayList<Autor> autoresConGenero = new ArrayList<>();
        for (Autor a : this.modelo.getListaAutores()) {
            if (a.getListaGeneros().contains(listaGenerosLibro.getSelectedValue())) {
                autoresConGenero.add(a);
            }
        }
        if (autoresConGenero.isEmpty() && !listaGenerosLibro.isSelectionEmpty()) {
            JOptionPane.showMessageDialog(null, "No existen autores que escriban " + ((Genero) listaGenerosLibro.getSelectedValue()).getNombreGenero(), "Atención", JOptionPane.INFORMATION_MESSAGE);
        }
        listaAutoresLibro.setListData(autoresConGenero.toArray());
    }

    private void cargarListaEditoriales() {
        listaEditorialesLibro.setListData(this.modelo.getListaEditoriales().toArray());
    }
}
