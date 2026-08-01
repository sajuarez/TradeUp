/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;
import Servicios.*;
import Clases.Servicios;
import Servicios.Deportes;
import java.awt.BorderLayout;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author santi
 */
public class Seduca extends javax.swing.JPanel {
    
    public Seduca() {
        initComponents();
        configurarTabla();
        cargarServicios();
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = jTable1.getSelectedRow();

                if (fila != -1) {
                    abrirServicio(fila);
                }
            }
        });
        
        jTable1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                int fila = jTable1.rowAtPoint(evt.getPoint());

                if (fila >= 0) {
                    jTable1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
                } else {
                    jTable1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
                }
            }
        });
    }
    
    public void repintar(JPanel panel) {
        panel.setSize(1280, 600);
        panel.setLocation(0, 0);
        Contenido.removeAll();
        Contenido.setLayout(new BorderLayout());
        Contenido.add(panel, BorderLayout.CENTER);
        Contenido.revalidate();
        Contenido.repaint();
    }
    
    private void abrirServicio(int fila) {
        Educativo s = Educativo.educativos.get(fila); 
        String ruta = Educativo.imagenes.get(fila); 
        Mostrar panel = new Mostrar(s, ruta);
        repintar(panel);
    }

    private void configurarTabla() {
        jTable1.getTableHeader().setUI(null);
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Imagen", "Descripción", "Precio"}, 0) {

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                switch (columnIndex) {
                    case 0:
                        return ImageIcon.class; 
                    case 2:
                        return String.class;    
                    default:
                        return String.class;
                }
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTable1.setModel(modelo);
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(170); 
        jTable1.getColumnModel().getColumn(0).setMaxWidth(170);
        jTable1.getColumnModel().getColumn(0).setMinWidth(170);
        
        jTable1.getColumnModel().getColumn(1).setMaxWidth(800);
        jTable1.getColumnModel().getColumn(1).setMinWidth(800);
        
        jTable1.setRowHeight(170);
    }
    
    public void cargarServicios() {
        resultados.setText(Educativo.getEducativos().size()+" servicios registrados");
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0);

        int indexImagen = 0; 

        for (Object obj : Servicios.generales) {

            if (obj instanceof Educativo s) {

                if (indexImagen < Educativo.imagenes.size()) {
                    String ruta = Educativo.imagenes.get(indexImagen);

                    
                    int ancho = 160;
                    int alto = 160;

                    ImageIcon icono = new ImageIcon(ruta);
                    Image img = icono.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
                    ImageIcon iconoEscalada = new ImageIcon(img);

                    String descripcion = "<html>"
                            + "<span style='font-size:17px; font-weight:bold;'>" + s.getNombreServicio() + "</span><br>"
                            + "<span style='font-size:12px;'>" + s.getDescripcion() + "</span>"
                            + "</html>";
                    
                    String precioHTML = "<html><span style='font-size:16px; font-weight:bold;'>$" + s.getPrecio() + "</span><br>" + "<span style='font-size:12px;'>" +" Por hora"+ "</span></html>";

                    modelo.addRow(new Object[]{
                        iconoEscalada,
                        descripcion,
                        precioHTML
                    });
                }

                indexImagen++;
            }
        }
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Contenido = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jlabellll = new javax.swing.JLabel();
        resultados = new javax.swing.JLabel();

        Contenido.setBackground(new java.awt.Color(255, 255, 255));
        Contenido.setForeground(new java.awt.Color(255, 255, 255));
        Contenido.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setBorder(null);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Imagen", "Descripción", "Precio"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        Contenido.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 1280, 520));

        jlabellll.setBackground(new java.awt.Color(0, 0, 0));
        jlabellll.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jlabellll.setForeground(new java.awt.Color(0, 0, 0));
        jlabellll.setText("Educación");
        Contenido.add(jlabellll, new org.netbeans.lib.awtextra.AbsoluteConstraints(575, 10, -1, -1));
        Contenido.add(resultados, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 40, 160, 20));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Contenido, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Contenido, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenido;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel jlabellll;
    private javax.swing.JLabel resultados;
    // End of variables declaration//GEN-END:variables
}
