//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Interfaz;

import Dominio.*;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Menu extends javax.swing.JFrame {

    private Sistema sistema;

    public Menu() {
        initComponents();
        
        consultar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextPane2 = new javax.swing.JTextPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextPane3 = new javax.swing.JTextPane();
        jComboBox1 = new javax.swing.JComboBox<>();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        BotonVentas = new javax.swing.JButton();
        BotonConsulta = new javax.swing.JButton();
        BotonRegistro = new javax.swing.JButton();
        jCheckBoxMenuItem2 = new javax.swing.JCheckBoxMenuItem();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        MenuEditorial = new javax.swing.JMenuItem();
        MenuAutor = new javax.swing.JMenuItem();
        MenuLibro = new javax.swing.JMenuItem();
        MenuGenero = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        MenuVenta = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        ConsLibroMenu = new javax.swing.JMenuItem();
        ConsVentaMenu = new javax.swing.JMenuItem();

        jTextPane1.setContentType("idRegistros"); // NOI18N
        jTextPane1.setForeground(new java.awt.Color(51, 51, 51));
        jTextPane1.setText("Registros");
        jScrollPane1.setViewportView(jTextPane1);

        jTextPane2.setText("Ventas");
        jScrollPane2.setViewportView(jTextPane2);

        jScrollPane3.setViewportView(jTextPane3);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jTextField1.setText("jTextField1");

        jButton1.setText("Editorial");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        BotonVentas.setText("Ventas");
        BotonVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonVentasActionPerformed(evt);
            }
        });

        BotonConsulta.setText("Consultas");

        BotonRegistro.setText("Registro");
        BotonRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonRegistroActionPerformed(evt);
            }
        });

        jCheckBoxMenuItem2.setSelected(true);
        jCheckBoxMenuItem2.setText("jCheckBoxMenuItem2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestion de Librerias - Realizado por Nicolás Seoane (325313) - Ignacio Gutiérrez (251779)");
        setBackground(new java.awt.Color(255, 0, 0));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jMenu1.setText("Registrar");

        MenuEditorial.setText("Editorial");
        MenuEditorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenuEditorialActionPerformed(evt);
            }
        });
        jMenu1.add(MenuEditorial);

        MenuAutor.setText("RegistroAutor");
        MenuAutor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenuAutorActionPerformed(evt);
            }
        });
        jMenu1.add(MenuAutor);

        MenuLibro.setText("Registrar Libro");
        MenuLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenuLibroActionPerformed(evt);
            }
        });
        jMenu1.add(MenuLibro);

        MenuGenero.setText("RegistrarGenero");
        MenuGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenuGeneroActionPerformed(evt);
            }
        });
        jMenu1.add(MenuGenero);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Ventas");

        MenuVenta.setText("Registrar Venta");
        MenuVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenuVentaActionPerformed(evt);
            }
        });
        jMenu2.add(MenuVenta);

        jMenuItem1.setText("Anular Venta");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem1);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Consultas");

        ConsLibroMenu.setText("Consulta Libros");
        ConsLibroMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConsLibroMenuActionPerformed(evt);
            }
        });
        jMenu3.add(ConsLibroMenu);

        ConsVentaMenu.setText("Consulta Ventas");
        ConsVentaMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConsVentaMenuActionPerformed(evt);
            }
        });
        jMenu3.add(ConsVentaMenu);

        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 793, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 277, Short.MAX_VALUE)
        );

        getAccessibleContext().setAccessibleName("Gestion de Librerias- Realizado por Nicolas Seoane e Ignacio Gutiérrez");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BotonRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonRegistroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonRegistroActionPerformed

    private void BotonVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonVentasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonVentasActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed


    }//GEN-LAST:event_jButton1ActionPerformed

    private void MenuEditorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuEditorialActionPerformed
        RegistroEditorial registrarEditorial = new RegistroEditorial(sistema);
        registrarEditorial.setVisible(true);
    }//GEN-LAST:event_MenuEditorialActionPerformed

    private void MenuGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuGeneroActionPerformed
        RegistrarGenero registrarGenero = new RegistrarGenero(sistema);
        registrarGenero.setVisible(true);
    }//GEN-LAST:event_MenuGeneroActionPerformed

    private void MenuAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuAutorActionPerformed
        if (sistema.hayGenero()) {

            RegistrarAutor registrarAutor = new RegistrarAutor(sistema);
            sistema.addObserver(registrarAutor);
            registrarAutor.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Primero hay que registrar genero");
        }
    }//GEN-LAST:event_MenuAutorActionPerformed

    private void MenuLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuLibroActionPerformed
        if (!sistema.hayGenero()) {
            JOptionPane.showMessageDialog(this, "No hay genero");
        } else {
            if (!sistema.existeGeneroConAutor()) {
                JOptionPane.showMessageDialog(this, "Hay generos pero ningun asociado con autor");
            }
            if (!sistema.hayEditorial()) {
                JOptionPane.showMessageDialog(this, "No hay editorial");
            } else {
                RegistrarLibro registrarLibro = new RegistrarLibro(sistema);
                registrarLibro.setVisible(true);
            }
        }

    }//GEN-LAST:event_MenuLibroActionPerformed

    private void MenuVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuVentaActionPerformed
        Interfaz.RegistrarVenta interfazVenta = new RegistrarVenta(sistema);
        interfazVenta.setVisible(true); // Hace visible la interfaz de venta
    }//GEN-LAST:event_MenuVentaActionPerformed

    private void ConsLibroMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConsLibroMenuActionPerformed
        ConsultaLibros consultaLibros = new ConsultaLibros(sistema); // Crea la instancia
        consultaLibros.setVisible(true); // Hace visible la ventana
    }//GEN-LAST:event_ConsLibroMenuActionPerformed

    private void ConsVentaMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConsVentaMenuActionPerformed
        ConsultaVentas consultaVentas = new ConsultaVentas(sistema); // Crea la instancia
        consultaVentas.setVisible(true); // Hace visible la ventana
    }//GEN-LAST:event_ConsVentaMenuActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        AnularVenta anularVenta = new AnularVenta(sistema); // Pasa el objeto sistema
        anularVenta.setVisible(true); // Muestra la ventana    
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        try {
            sistema.guardar();
            JOptionPane.showMessageDialog(this, "Se guardo correctamente");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error en salvar");
            ex.printStackTrace();
        }
    }//GEN-LAST:event_formWindowClosing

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
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonConsulta;
    private javax.swing.JButton BotonRegistro;
    private javax.swing.JButton BotonVentas;
    private javax.swing.JMenuItem ConsLibroMenu;
    private javax.swing.JMenuItem ConsVentaMenu;
    private javax.swing.JMenuItem MenuAutor;
    private javax.swing.JMenuItem MenuEditorial;
    private javax.swing.JMenuItem MenuGenero;
    private javax.swing.JMenuItem MenuLibro;
    private javax.swing.JMenuItem MenuVenta;
    private javax.swing.JButton jButton1;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItem2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JTextPane jTextPane2;
    private javax.swing.JTextPane jTextPane3;
    // End of variables declaration//GEN-END:variables

    private void consultar() {
        Object[] opciones={"Iniciar Vacio","Anterior"};
        sistema=new Sistema();
        int seleccion=JOptionPane.showOptionDialog(null, "Como desea iniciar el sistema?","Sistema..",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,opciones,opciones[0]);
        if(seleccion!=0)
        {
            sistema=sistema.recuperar();
        }
        
    }
    
}
