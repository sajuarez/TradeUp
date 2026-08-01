package Paneles;

import Clases.Servicios;
import java.awt.BorderLayout;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

public class AdminService extends javax.swing.JPanel {
    
    public AdminService() {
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
        panel.setSize(990, 500);
        panel.setLocation(0, 0);
        Contenido.removeAll();
        Contenido.setLayout(new BorderLayout());
        Contenido.add(panel, BorderLayout.CENTER);
        Contenido.revalidate();
        Contenido.repaint();
    }
    
    private void abrirServicio(int fila) {
        Servicios s = Servicios.generales.get(fila); 
        String ruta = Servicios.imagenes.get(fila); 
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");

        int opcion = JOptionPane.showConfirmDialog(
                null,
                "¿Desea eliminar el servicio?",
                "Advertencia",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        if (opcion == JOptionPane.YES_OPTION) {
            Servicios.deleteservice(s, ruta);
            cargarServicios();
        }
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
        resultados.setText(Servicios.generales.size() + " servicios registrados");

        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0);
        int indexImagen = 0;
        for (Object obj : Servicios.generales) {
            if (obj instanceof Servicios s) {
                if (indexImagen < Servicios.imagenes.size()) {
                    String ruta = Servicios.imagenes.get(indexImagen);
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
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        resultados = new javax.swing.JLabel();

        Contenido.setBackground(new java.awt.Color(255, 255, 255));
        Contenido.setForeground(new java.awt.Color(255, 255, 255));
        Contenido.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));
        jLabel7.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Administrar servicios");
        Contenido.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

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

        Contenido.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 990, 460));
        Contenido.add(resultados, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 13, 160, 20));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 990, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(Contenido, javax.swing.GroupLayout.PREFERRED_SIZE, 990, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(Contenido, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenido;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel resultados;
    // End of variables declaration//GEN-END:variables
}
