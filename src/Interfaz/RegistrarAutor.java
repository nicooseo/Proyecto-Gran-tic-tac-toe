//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Interfaz;

import javax.swing.JOptionPane;
import Dominio.Sistema;
import Dominio.Autor;
import Dominio.Genero;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.table.DefaultTableModel;

public class RegistrarAutor extends JFrame implements Observer{
    private Sistema sistema;

    public RegistrarAutor(Sistema sistema){
        initComponents();
        this.sistema = sistema;
        List<Genero>listaGeneroSistema=sistema.getGeneros();
        listaGenero.setListData(listaGeneroSistema.toArray());
        mostrarTabla();
    }

    public void registrarNuevoAutor() {
        String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del autor:", "Registrar Autor", JOptionPane.QUESTION_MESSAGE);
        
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registro cancelado.", "Cancelar", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String nacionalidad = JOptionPane.showInputDialog(null, "Ingrese la nacionalidad del autor:", "Registrar Autor", JOptionPane.QUESTION_MESSAGE);
        
        if (nacionalidad == null || nacionalidad.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registro cancelado.", "Cancelar", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        if (sistema.buscarAutorPorNombre(nombre) != null) {
            JOptionPane.showMessageDialog(null, "El autor con este nombre ya está registrado.", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            try {
                Autor nuevoAutor = new Autor(nombre, nacionalidad,new ArrayList<Genero>());
                sistema.agregar(nuevoAutor);
                JOptionPane.showMessageDialog(null, "Autor registrado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex);
            }
        }
    }

   
    // Variables declaration - do not modify                     
    // End of variables declaration                   


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane3 = new javax.swing.JScrollPane();
        jTextPane2 = new javax.swing.JTextPane();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextPane3 = new javax.swing.JTextPane();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTextPane4 = new javax.swing.JTextPane();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        NombreAutot = new javax.swing.JTextField();
        TextFieldNacionalidad = new javax.swing.JTextField();
        BotonAgregarAutor = new javax.swing.JButton();
        BotonSalirAutor = new javax.swing.JButton();
        jTextField2 = new javax.swing.JTextField();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane9 = new javax.swing.JScrollPane();
        listaGenero = new javax.swing.JList();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        jTextPane2.setText("hola");
        jScrollPane3.setViewportView(jTextPane2);

        jScrollPane4.setViewportView(jTextPane3);

        jScrollPane5.setViewportView(jTextPane4);

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane6.setViewportView(jTextArea1);

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registrar autor");

        NombreAutot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombreAutotActionPerformed(evt);
            }
        });

        BotonAgregarAutor.setText("Agregar");
        BotonAgregarAutor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonAgregarAutorActionPerformed(evt);
            }
        });

        BotonSalirAutor.setText("Salir");
        BotonSalirAutor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonSalirAutorActionPerformed(evt);
            }
        });

        jTextField2.setEditable(false);
        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField2.setForeground(new java.awt.Color(0, 0, 204));
        jTextField2.setText("RegistroAutor");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Nombre", "Nacionalidad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane7.setViewportView(jTable1);

        jScrollPane9.setViewportView(listaGenero);

        jLabel1.setText("Nombre");

        jLabel2.setText("Nacionalidad");

        jLabel3.setText("Genero");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTextField2)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(65, 65, 65)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TextFieldNacionalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NombreAutot, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(140, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(120, 120, 120))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(BotonAgregarAutor, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45)
                        .addComponent(BotonSalirAutor, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(173, 173, 173))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NombreAutot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextFieldNacionalidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonSalirAutor, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonAgregarAutor, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(62, 62, 62))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NombreAutotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreAutotActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NombreAutotActionPerformed

    private void BotonAgregarAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonAgregarAutorActionPerformed
        try {
            String nombre=NombreAutot.getText();
            String nacionalidad=TextFieldNacionalidad.getText();
            Object[] generosSeleccionado=listaGenero.getSelectedValues();
            if(generosSeleccionado.length==0)
            {
                 JOptionPane.showMessageDialog(this, "Primero seleccionar por lo mneos un genero");
            }
            else{
                ArrayList<Genero>generos=new ArrayList<>();
                for(int i=0;i<generosSeleccionado.length;i++)
                {
                    Genero genero=(Genero)generosSeleccionado[i];
                    generos.add(genero);
                }


                Autor autor=new Autor(nombre,nacionalidad,generos);
                sistema.agregar(autor);
                JOptionPane.showMessageDialog(this, "Se ingreso correctamente");
                mostrarTabla();
                limpiar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }//GEN-LAST:event_BotonAgregarAutorActionPerformed

    private void BotonSalirAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonSalirAutorActionPerformed
        dispose();
    }//GEN-LAST:event_BotonSalirAutorActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonAgregarAutor;
    private javax.swing.JButton BotonSalirAutor;
    private javax.swing.JTextField NombreAutot;
    private javax.swing.JTextField TextFieldNacionalidad;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JList<String> jList1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextPane jTextPane2;
    private javax.swing.JTextPane jTextPane3;
    private javax.swing.JTextPane jTextPane4;
    private javax.swing.JList listaGenero;
    // End of variables declaration//GEN-END:variables

    private void mostrarTabla() {
         DefaultTableModel modelo=new DefaultTableModel();
       modelo.addColumn("Nombre");
       modelo.addColumn("Nacionalidad");
       List<Autor>listaAutor=sistema.getAutores();
       for(Autor autor:listaAutor)
       {
           Object fila[]=new Object[2];
           fila[0]=autor.getNombre(); 
           fila[1]=autor.getNacionalidad();
           modelo.addRow(fila);
       }
       jTable1.setModel(modelo);
    }

    @Override
    public void update(Observable o, Object arg) {
         List<Genero>listaGeneroSistema=sistema.getGeneros();
        listaGenero.setListData(listaGeneroSistema.toArray());
        mostrarTabla();
    }

    private void limpiar() {
       NombreAutot.setText("");
       TextFieldNacionalidad.setText("");
        List<Genero>listaGeneroSistema=sistema.getGeneros();
        listaGenero.setListData(listaGeneroSistema.toArray());
    }

}