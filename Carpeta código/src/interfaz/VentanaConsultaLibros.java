
package interfaz;

import java.util.*;
import java.awt.*;
import javax.swing.*;
import dominio.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class VentanaConsultaLibros extends javax.swing.JFrame implements Observer {

    private Libreria modelo;
    private HashMap<JButton, Libro> botonConLibro = new HashMap<>();

    public VentanaConsultaLibros(Libreria unaLibreria) {
        this.modelo = unaLibreria;
        initComponents();
        
        this.modelo.addObserver(this);
        this.update(null, null);
    }
    
    @Override
    public void update(Observable o, Object arg) {
        String generoBuscado=lblGeneroBuscado.getText();
        String tituloBuscado=lblTituloBuscado.getText();
        String autorBuscado=lblAutorBuscado.getText();        
        if(!generoBuscado.isEmpty() || !tituloBuscado.isEmpty() || !autorBuscado.isEmpty()){
            mostrarLibros(consultarLibros(generoBuscado,tituloBuscado,autorBuscado));
        }
        txtGenero.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBusqueda = new javax.swing.JPanel();
        lblGenero = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblAutor = new javax.swing.JLabel();
        txtGenero = new javax.swing.JTextField();
        txtTitulo = new javax.swing.JTextField();
        txtAutor = new javax.swing.JTextField();
        btnConsultar = new javax.swing.JButton();
        lblBusquedaPor = new javax.swing.JLabel();
        lblAutorBuscado = new javax.swing.JLabel();
        lblGeneroBuscado = new javax.swing.JLabel();
        lblTituloBuscado = new javax.swing.JLabel();
        panelLibros = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Consulta de Libros");
        getContentPane().setLayout(null);

        lblGenero.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblGenero.setText("Género:");

        lblTitulo.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblTitulo.setText("Título:");

        lblAutor.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblAutor.setText("Autor:");

        btnConsultar.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });

        lblBusquedaPor.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblBusquedaPor.setText("Búsqueda por:");

        javax.swing.GroupLayout panelBusquedaLayout = new javax.swing.GroupLayout(panelBusqueda);
        panelBusqueda.setLayout(panelBusquedaLayout);
        panelBusquedaLayout.setHorizontalGroup(
            panelBusquedaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBusquedaLayout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(lblGenero)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblAutor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtAutor, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(304, 304, 304))
            .addGroup(panelBusquedaLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblBusquedaPor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblGeneroBuscado, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTituloBuscado, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAutorBuscado, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBusquedaLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnConsultar)
                .addGap(221, 221, 221))
        );
        panelBusquedaLayout.setVerticalGroup(
            panelBusquedaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBusquedaLayout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addGroup(panelBusquedaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblGenero)
                    .addComponent(lblTitulo)
                    .addComponent(lblAutor)
                    .addComponent(txtGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnConsultar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addGroup(panelBusquedaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBusquedaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblBusquedaPor)
                        .addComponent(lblGeneroBuscado, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBusquedaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAutorBuscado, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTituloBuscado, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(19, 19, 19))
        );

        getContentPane().add(panelBusqueda);
        panelBusqueda.setBounds(60, 20, 720, 170);

        panelLibros.setLayout(new java.awt.GridLayout(1, 0));
        getContentPane().add(panelLibros);
        panelLibros.setBounds(60, 190, 620, 240);

        setBounds(0, 0, 821, 478);
    }// </editor-fold>//GEN-END:initComponents

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        // TODO add your handling code here:
        String genero = txtGenero.getText();
        String titulo = txtTitulo.getText();
        String autor = txtAutor.getText();
        
        
        lblGeneroBuscado.setText(genero);
        lblTituloBuscado.setText(titulo);
        lblAutorBuscado.setText(autor);
        mostrarLibros(consultarLibros(genero, titulo, autor));
        
        txtGenero.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
    }//GEN-LAST:event_btnConsultarActionPerformed

    public ArrayList<Libro> consultarLibros(String genero, String titulo, String autor) {
        panelLibros.removeAll();
        
        ArrayList<Libro> librosEncontrados = new ArrayList<>();
        
        if (genero.isEmpty() && titulo.isEmpty() && autor.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese al menos un campo de b�squeda", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            librosEncontrados = this.modelo.buscarLibros(genero, titulo, autor);
            if (librosEncontrados.isEmpty()){
                
                JOptionPane.showMessageDialog(null, "No se encontraron libros con esos criterios", "Error", JOptionPane.WARNING_MESSAGE);
            }
        }
        return librosEncontrados;
    }  
    
    public void mostrarLibros(ArrayList<Libro> librosEncontrados) {
       
        for (Libro libro : librosEncontrados) {
            JButton libroDisplay = new JButton();

            if (libro.getFoto().equals("Sin foto")) {
                libroDisplay.setText(libro.getIsbn());
            } else {
                String urlImagen = libro.getFoto();
                ImageIcon imagen = new ImageIcon(urlImagen);
                
                System.out.println(urlImagen + "");
                
                int buttonWidth = 150;
                int buttonHeight = 180;

            Image imagenEscalada = imagen.getImage().getScaledInstance(
                    buttonWidth,
                    buttonHeight,
                    Image.SCALE_SMOOTH
            );

                
                libroDisplay.setIcon(new ImageIcon(imagenEscalada));
            }

            
            botonConLibro.put(libroDisplay, libro);
            libroDisplay.addActionListener(new LibroListener());
            panelLibros.add(libroDisplay);
        }

        panelLibros.revalidate();
        panelLibros.repaint();
    }

    private class LibroListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton cual = (JButton) e.getSource();

            Libro libro = botonConLibro.get(cual);

            if (libro != null) {
                JOptionPane.showMessageDialog(null,

                        "Título: " + libro.getTitulo() + "\n"
                        + "Autor: " + libro.getAutor() + "\n"
                        + "ISBN: " + libro.getIsbn() + "\n" 
                        + "Editorial: " + libro.getEditorial().getNombreEditorial() + "\n"
                        + "Genero: " + libro.getGenero().getNombreGenero() + "\n"
                        + "Precio: " + libro.getPrecioVenta() +" $ " + "\n" 
                        + "Quedan: " + libro.getStock() + "\n" 
                        ,
                        "Detalles del Libro", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JLabel lblAutor;
    private javax.swing.JLabel lblAutorBuscado;
    private javax.swing.JLabel lblBusquedaPor;
    private javax.swing.JLabel lblGenero;
    private javax.swing.JLabel lblGeneroBuscado;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloBuscado;
    private javax.swing.JPanel panelBusqueda;
    private javax.swing.JPanel panelLibros;
    private javax.swing.JTextField txtAutor;
    private javax.swing.JTextField txtGenero;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables

}

