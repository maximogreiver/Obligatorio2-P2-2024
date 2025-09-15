
package interfaz;
import dominio.*;
import java.io.File;


/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */
public class VentanaMenu extends javax.swing.JFrame {

    private Libreria modelo;
    
    public VentanaMenu(Libreria unaLibreria) {
        this.modelo = unaLibreria;
        initComponents();
        
        VentanaInicial inicio = new VentanaInicial(this,true,modelo);
        inicio.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelInfo = new javax.swing.JPanel();
        lblTituloMenu = new javax.swing.JLabel();
        menuBar = new javax.swing.JMenuBar();
        fileRegistros = new javax.swing.JMenu();
        opRegistrarEditorial = new javax.swing.JMenuItem();
        opRegistrarGenero = new javax.swing.JMenuItem();
        opRegistarAutor = new javax.swing.JMenuItem();
        opRegistrarLibro = new javax.swing.JMenuItem();
        fileVentas = new javax.swing.JMenu();
        opRegistrarVenta = new javax.swing.JMenuItem();
        opAnularVenta = new javax.swing.JMenuItem();
        fileConsultas = new javax.swing.JMenu();
        opConsultaLibros = new javax.swing.JMenuItem();
        opConsultaVentas = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestión de Librerías - Realizado por: Agustín Fraygola (291184) y Máximo Greiver (290017)");
        setName("MenuPrincipal"); // NOI18N
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });
        getContentPane().setLayout(null);

        lblTituloMenu.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lblTituloMenu.setText("Obligatorio 2 - Programación 2");

        javax.swing.GroupLayout panelInfoLayout = new javax.swing.GroupLayout(panelInfo);
        panelInfo.setLayout(panelInfoLayout);
        panelInfoLayout.setHorizontalGroup(
            panelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInfoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTituloMenu)
                .addContainerGap(489, Short.MAX_VALUE))
        );
        panelInfoLayout.setVerticalGroup(
            panelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInfoLayout.createSequentialGroup()
                .addComponent(lblTituloMenu)
                .addContainerGap(292, Short.MAX_VALUE))
        );

        getContentPane().add(panelInfo);
        panelInfo.setBounds(10, 10, 690, 310);

        fileRegistros.setMnemonic('f');
        fileRegistros.setText("Registros");

        opRegistrarEditorial.setMnemonic('o');
        opRegistrarEditorial.setText("Registrar editorial");
        opRegistrarEditorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opRegistrarEditorialActionPerformed(evt);
            }
        });
        fileRegistros.add(opRegistrarEditorial);

        opRegistrarGenero.setMnemonic('s');
        opRegistrarGenero.setText("Registrar género");
        opRegistrarGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opRegistrarGeneroActionPerformed(evt);
            }
        });
        fileRegistros.add(opRegistrarGenero);

        opRegistarAutor.setMnemonic('a');
        opRegistarAutor.setText("Registrar autor");
        opRegistarAutor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opRegistarAutorActionPerformed(evt);
            }
        });
        fileRegistros.add(opRegistarAutor);

        opRegistrarLibro.setMnemonic('x');
        opRegistrarLibro.setText("Registrar libro");
        opRegistrarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opRegistrarLibroActionPerformed(evt);
            }
        });
        fileRegistros.add(opRegistrarLibro);

        menuBar.add(fileRegistros);

        fileVentas.setMnemonic('e');
        fileVentas.setText("Ventas");

        opRegistrarVenta.setMnemonic('t');
        opRegistrarVenta.setText("Registro de ventas");
        opRegistrarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opRegistrarVentaActionPerformed(evt);
            }
        });
        fileVentas.add(opRegistrarVenta);

        opAnularVenta.setMnemonic('d');
        opAnularVenta.setText("Anular venta");
        opAnularVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opAnularVentaActionPerformed(evt);
            }
        });
        fileVentas.add(opAnularVenta);

        menuBar.add(fileVentas);

        fileConsultas.setMnemonic('h');
        fileConsultas.setText("Consultas");

        opConsultaLibros.setMnemonic('c');
        opConsultaLibros.setText("Consulta de libros");
        opConsultaLibros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opConsultaLibrosActionPerformed(evt);
            }
        });
        fileConsultas.add(opConsultaLibros);

        opConsultaVentas.setMnemonic('a');
        opConsultaVentas.setText("Consulta de ventas");
        opConsultaVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opConsultaVentasActionPerformed(evt);
            }
        });
        fileConsultas.add(opConsultaVentas);

        menuBar.add(fileConsultas);

        setJMenuBar(menuBar);

        setSize(new java.awt.Dimension(731, 392));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void opRegistrarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opRegistrarLibroActionPerformed
        VentanaRegistrarLibro ventanaRegistrarLibro= new VentanaRegistrarLibro(this.modelo);
        ventanaRegistrarLibro.setVisible(true);
    }//GEN-LAST:event_opRegistrarLibroActionPerformed

    private void opRegistrarEditorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opRegistrarEditorialActionPerformed
       VentanaRegistrarEditorial ventanaRegistrarEditorial= new VentanaRegistrarEditorial(this.modelo);
       ventanaRegistrarEditorial.setVisible(true);
    }//GEN-LAST:event_opRegistrarEditorialActionPerformed

    private void opRegistrarGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opRegistrarGeneroActionPerformed
        VentanaRegistrarGenero ventanaRegistrarGenero= new VentanaRegistrarGenero(this.modelo);
        ventanaRegistrarGenero.setVisible(true);
    }//GEN-LAST:event_opRegistrarGeneroActionPerformed

    private void opRegistarAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opRegistarAutorActionPerformed
        VentanaRegistrarAutor ventanaRegistrarAutor= new VentanaRegistrarAutor(this.modelo);
        ventanaRegistrarAutor.setVisible(true);
    }//GEN-LAST:event_opRegistarAutorActionPerformed

    private void opAnularVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opAnularVentaActionPerformed
        // TODO add your handling code here:
        VentanaAnularVenta ventanaAnularVenta = new VentanaAnularVenta(this.modelo);
        ventanaAnularVenta.setVisible(true);
    }//GEN-LAST:event_opAnularVentaActionPerformed

    private void opRegistrarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opRegistrarVentaActionPerformed
        // TODO add your handling code here:
        VentanaVentas ventanaVenta = new VentanaVentas(this.modelo);
        ventanaVenta.setVisible(true);
    }//GEN-LAST:event_opRegistrarVentaActionPerformed

    private void opConsultaLibrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opConsultaLibrosActionPerformed
        // TODO add your handling code here:
        VentanaConsultaLibros ventanaConsultaLibros = new VentanaConsultaLibros(this.modelo);
        ventanaConsultaLibros.setVisible(true);
    }//GEN-LAST:event_opConsultaLibrosActionPerformed

    private void opConsultaVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opConsultaVentasActionPerformed
        VentanaConsultaVenta ventanaConsultaVenta = new VentanaConsultaVenta(this.modelo);
        ventanaConsultaVenta.setVisible(true);
    }//GEN-LAST:event_opConsultaVentasActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        String datos=".." + File.separator + "Carpeta código" + File.separator + "src" + File.separator + "prueba" + File.separator + "datos.ser";
        this.modelo.guardarUltimosDatos(datos);
    }//GEN-LAST:event_formWindowClosing


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu fileConsultas;
    private javax.swing.JMenu fileRegistros;
    private javax.swing.JMenu fileVentas;
    private javax.swing.JLabel lblTituloMenu;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenuItem opAnularVenta;
    private javax.swing.JMenuItem opConsultaLibros;
    private javax.swing.JMenuItem opConsultaVentas;
    private javax.swing.JMenuItem opRegistarAutor;
    private javax.swing.JMenuItem opRegistrarEditorial;
    private javax.swing.JMenuItem opRegistrarGenero;
    private javax.swing.JMenuItem opRegistrarLibro;
    private javax.swing.JMenuItem opRegistrarVenta;
    private javax.swing.JPanel panelInfo;
    // End of variables declaration//GEN-END:variables

}
