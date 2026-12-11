package Vista;

/**
 * @author IAN-B
 * @version ZX
 * Frame único y main de la agenda
 * Valida los campos y muestra interacciones por medio de JOptionPanes
 */
import controlador.Controlador;
import controlador.Controlador.ContactoDuplicadoException;
import controlador.Controlador.ContactoNoEncontradoException;
import controlador.Controlador.DatoInvalidoException;
import java.awt.Color;
import modelo.Contacto;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Menu extends javax.swing.JFrame {

    private final Controlador ctrl = new Controlador();
    private DefaultTableModel modeloTabla;

    private static final DateTimeFormatter FECHA_FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
    public Menu() {
        initComponents();
        configurarTabla();
        refrescarTabla();
        getContentPane().setBackground(Color.BLACK); 
    }

    
    
    private void configurarTabla() {
        String[] columnas = {"Nombre", "Apellidos", "Teléfono",
                             "Email", "Dirección", "F. Nacimiento"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        jTable1.setModel(modeloTabla);
        jTable1.setRowHeight(22);
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) cargarFilaSeleccionada();
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        TXNombre = new javax.swing.JTextField();
        TXTelefono = new javax.swing.JTextField();
        TXDireccion = new javax.swing.JTextField();
        TXBuscar = new javax.swing.JTextField();
        TXApellido = new javax.swing.JTextField();
        TXEmail = new javax.swing.JTextField();
        TXFecha = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setBackground(new java.awt.Color(0, 0, 0));
        setForeground(new java.awt.Color(0, 0, 0));

        jLabel1.setForeground(new java.awt.Color(153, 0, 255));
        jLabel1.setText("Nombre:");

        jLabel2.setForeground(new java.awt.Color(153, 0, 255));
        jLabel2.setText("Telefono:");

        jLabel3.setForeground(new java.awt.Color(153, 0, 255));
        jLabel3.setText("Direccion:");

        jLabel4.setForeground(new java.awt.Color(153, 0, 255));
        jLabel4.setText("Buscar:");

        jLabel5.setForeground(new java.awt.Color(153, 0, 255));
        jLabel5.setText("Apellido:");

        jLabel6.setForeground(new java.awt.Color(153, 0, 255));
        jLabel6.setText("Email:");

        jLabel7.setForeground(new java.awt.Color(153, 0, 255));
        jLabel7.setText("Nacimiento:");

        TXNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXNombreActionPerformed(evt);
            }
        });

        TXTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXTelefonoActionPerformed(evt);
            }
        });

        TXDireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXDireccionActionPerformed(evt);
            }
        });

        TXBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXBuscarActionPerformed(evt);
            }
        });

        TXApellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXApellidoActionPerformed(evt);
            }
        });

        TXEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXEmailActionPerformed(evt);
            }
        });

        TXFecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXFechaActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton1.setText("Buscar Nombre");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Añadir");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Modificar");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("Eliminar");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("Limpiar");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton7.setText("Cargar");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setText("Cumpleaños del mes...");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2))
                                .addGap(42, 42, 42)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(TXDireccion, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TXTelefono, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TXNombre, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel5))
                                .addGap(52, 52, 52))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TXApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TXEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TXFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton8))
                        .addGap(31, 31, 31))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 677, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(TXBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton1)))))
                .addGap(29, 29, 29))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel5)
                    .addComponent(TXNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel6)
                    .addComponent(TXTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel7)
                    .addComponent(TXDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton3)
                    .addComponent(jButton4)
                    .addComponent(jButton5)
                    .addComponent(jButton7)
                    .addComponent(jButton8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 362, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(TXBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TXBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXBuscarActionPerformed
    buscar();
    }//GEN-LAST:event_TXBuscarActionPerformed

    private void TXNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXNombreActionPerformed

    private void TXTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXTelefonoActionPerformed

    private void TXDireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXDireccionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXDireccionActionPerformed

    private void TXApellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXApellidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXApellidoActionPerformed

    private void TXEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXEmailActionPerformed

    private void TXFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXFechaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXFechaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    buscar();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
    anadir();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
    modificar();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
    eliminar();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
    limpiarCampos();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
    cargar();
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
    cumpleanios();
    }//GEN-LAST:event_jButton8ActionPerformed

  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TXApellido;
    private javax.swing.JTextField TXBuscar;
    private javax.swing.JTextField TXDireccion;
    private javax.swing.JTextField TXEmail;
    private javax.swing.JTextField TXFecha;
    private javax.swing.JTextField TXNombre;
    private javax.swing.JTextField TXTelefono;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

    private void anadir() {
        try {
            ctrl.agregarContacto(leerFormulario());
            refrescarTabla();
            limpiarCampos();
            info("Contacto añadido correctamente a la BD.");
        } catch (DatoInvalidoException | ContactoDuplicadoException e) {
            error(e.getMessage());
        }
    }

    private void modificar() {
        int fila = jTable1.getSelectedRow();
        if (fila == -1) { error("Selecciona un contacto en la tabla."); return; }
        String emailOriginal = (String) modeloTabla.getValueAt(fila, 3);
        try {
            ctrl.modificarContacto(emailOriginal, leerFormulario());
            refrescarTabla();
            limpiarCampos();
            info("Contacto modificado en la BD.");
        } catch (DatoInvalidoException | ContactoNoEncontradoException e) {
            error(e.getMessage());
        }
    }

    private void eliminar() {
        int fila = jTable1.getSelectedRow();
        if (fila == -1) { error("Selecciona un contacto en la tabla."); return; }
        String email = (String) modeloTabla.getValueAt(fila, 3);
        int resp = JOptionPane.showConfirmDialog(this,
                "¿Eliminar el contacto " + email + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resp != JOptionPane.YES_OPTION) return;
        try {
            ctrl.eliminarContacto(email);
            refrescarTabla();
            limpiarCampos();
            info("Contacto eliminado de la BD.");
        } catch (ContactoNoEncontradoException e) {
            error(e.getMessage());
        }
    }

    private void buscar() {
        String texto = TXBuscar.getText().trim();
        if (texto.isEmpty()) { refrescarTabla(); return; }
        List<Contacto> encontrados = ctrl.buscarPorNombre(texto);
        rellenarTabla(encontrados);
        if (encontrados.isEmpty()) info("No se encontraron contactos.");
    }

    private void guardar() {
        info("Los datos ya se guardan automáticamente en la Base de Datos.");
    }

    private void cargar() {
        refrescarTabla();
        info("Tabla actualizada desde la Base de Datos.");
    }

    private void cumpleanios() {
        String s = JOptionPane.showInputDialog(this, "Introduce el mes (1-12):");
        if (s == null) return;
        try {
            int mes = Integer.parseInt(s.trim());
            if (mes < 1 || mes > 12) { error("Mes inválido."); return; }
            List<Contacto> lista = ctrl.cumpleaniosEnMes(mes);
            rellenarTabla(lista);
            if (lista.isEmpty()) info("No hay cumpleaños en el mes " + mes + ".");
        } catch (NumberFormatException e) {
            error("Introduce un número válido.");
        }
    }

    private Contacto leerFormulario() throws DatoInvalidoException {
        String nombre    = TXNombre.getText().trim();
        String apellidos = TXApellido.getText().trim();
        String telefono  = TXTelefono.getText().trim();
        String email     = TXEmail.getText().trim();
        String direccion = TXDireccion.getText().trim();
        String fechaStr  = TXFecha.getText().trim();

        if (nombre.isEmpty() || apellidos.isEmpty())
            throw new DatoInvalidoException("Nombre y apellidos son obligatorios.");
        
        LocalDate fecha = ctrl.validarFecha(fechaStr);
        return new Contacto(nombre, apellidos, telefono, email, direccion, fecha);
    }

    private void refrescarTabla() { 
        rellenarTabla(ctrl.listar()); 
    }

    private void rellenarTabla(List<Contacto> lista) {
        modeloTabla.setRowCount(0);
        for (Contacto c : lista) {
            modeloTabla.addRow(new Object[]{
                    c.getNombre(), c.getApellidos(), c.getTelefono(),
                    c.getEmail(), c.getDireccion(),
                    c.getFechaNacimiento().format(FECHA_FMT)
            });
        }
    }

    private void cargarFilaSeleccionada() {
        int fila = jTable1.getSelectedRow();
        if (fila == -1) return;
        TXNombre.setText((String) modeloTabla.getValueAt(fila, 0));
        TXApellido.setText((String) modeloTabla.getValueAt(fila, 1));
        TXTelefono.setText((String) modeloTabla.getValueAt(fila, 2));
        TXEmail.setText((String) modeloTabla.getValueAt(fila, 3));
        TXDireccion.setText((String) modeloTabla.getValueAt(fila, 4));
        TXFecha.setText((String) modeloTabla.getValueAt(fila, 5));
    }

    private void limpiarCampos() {
        TXNombre.setText("");
        TXApellido.setText("");
        TXTelefono.setText("");
        TXEmail.setText("");
        TXDireccion.setText("");
        TXFecha.setText("");
        TXBuscar.setText("");
        jTable1.clearSelection();
    }

    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error",
                JOptionPane.ERROR_MESSAGE);
    }
    
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new Menu().setVisible(true));
    }
}
