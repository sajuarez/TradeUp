package Paneles;
import Clases.PanelReporte;
import Clases.Reporte;
import Clases.ReportesC;
import Clases.Servicios;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.time.format.DateTimeFormatter;
import java.util.Vector;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

public class Reportes extends javax.swing.JPanel {
    
    public Reportes() {
        initComponents();
        redondearPanel(pantalla, 20);
        redondearPanel(generar, 20);
        configurarTabla();
        cargarReportes();
        
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = jTable1.getSelectedRow();

                if (fila != -1) {
                    abrirReporte(fila);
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
        
        generar.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            generar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            generar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
         generar.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(255,153,0); 
            Color colorHover = new Color(255, 187, 0); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                generar.setBackground(colorHover);
                generar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                generar.setBackground(colorNormal);
                generar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
    }

    public void redondearPanel(JPanel panel, int radio) {
        panel.setOpaque(false);
        panel.setUI(new javax.swing.plaf.basic.BasicPanelUI() {
            @Override
            public void update(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(c.getBackground());
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), radio, radio);
                g2.dispose();
            }
        });
    }
    
    private void configurarTabla() {
        jTable1.getTableHeader().setUI(null);
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Fecha", "Tipo"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTable1.setModel(modelo);

        jTable1.getColumnModel().getColumn(0).setPreferredWidth(250);
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(500);

        jTable1.setRowHeight(30);
    }


    private void cargarReportes() {

        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0); 

        Vector<Reporte> historial = ReportesC.getHistorial(); 

        for (Reporte r : historial) {
            String fecha = r.getFecha().format(DateTimeFormatter.ofPattern(
                    "dd/MM/yyyy HH:mm"
            ));

            modelo.addRow(new Object[]{
                fecha,
                r.getTipo()
            });
        }
    }


    private void abrirReporte(int fila) {

        Vector<Reporte> historial = ReportesC.getHistorial();
        if (fila < 0 || fila >= historial.size()) {
            JOptionPane.showMessageDialog(null, "Error: reporte no encontrado.");
            return;
        }
        Reporte r = historial.get(fila);
        String texto = r.getContenido();
        PanelReporte panel = new PanelReporte(texto);
        repintar(panel);
    }

    
    public void repintar(JPanel panel) {
        panel.setSize(1280, 600);
        panel.setLocation(0, 0);
        pantalla2.removeAll();
        pantalla2.setLayout(new BorderLayout());
        pantalla2.add(panel, BorderLayout.CENTER);
        pantalla2.revalidate();
        pantalla2.repaint();
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        pantalla = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        servicio1 = new javax.swing.JLabel();
        combo = new javax.swing.JComboBox<>();
        generar = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        pantalla2 = new javax.swing.JPanel();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));
        jLabel7.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Reportes");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        pantalla.setBackground(new java.awt.Color(204, 204, 204));

        jLabel8.setBackground(new java.awt.Color(0, 0, 0));
        jLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Generar reporte");

        servicio1.setBackground(new java.awt.Color(0, 0, 0));
        servicio1.setForeground(new java.awt.Color(0, 0, 0));
        servicio1.setText("¿Qué tipo de reporte deseas generar?");

        combo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Elija una opción", "Tipo de servicios", "Precio (mayor a menor)", "Precio (menor a mayor)", "Ciudad", "Calificación (mayor a menor)", "Calificación (menor a mayor)", "Usuarios (mejor a peor)", "Usuarios (peor a mejor)" }));

        generar.setBackground(new java.awt.Color(255, 153, 0));
        generar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                generarMouseClicked(evt);
            }
        });

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Generar");

        javax.swing.GroupLayout generarLayout = new javax.swing.GroupLayout(generar);
        generar.setLayout(generarLayout);
        generarLayout.setHorizontalGroup(
            generarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, generarLayout.createSequentialGroup()
                .addContainerGap(52, Short.MAX_VALUE)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        generarLayout.setVerticalGroup(
            generarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(generarLayout.createSequentialGroup()
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jLabel9.setBackground(new java.awt.Color(0, 0, 0));
        jLabel9.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Historial");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Fecha", "Tipo"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout pantallaLayout = new javax.swing.GroupLayout(pantalla);
        pantalla.setLayout(pantallaLayout);
        pantallaLayout.setHorizontalGroup(
            pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pantallaLayout.createSequentialGroup()
                .addGroup(pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pantallaLayout.createSequentialGroup()
                        .addGap(124, 124, 124)
                        .addComponent(jLabel8))
                    .addGroup(pantallaLayout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addGroup(pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(combo, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(servicio1, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pantallaLayout.createSequentialGroup()
                        .addGap(116, 116, 116)
                        .addGroup(pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(generar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pantallaLayout.createSequentialGroup()
                                .addGap(39, 39, 39)
                                .addComponent(jLabel9)))))
                .addContainerGap(74, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );
        pantallaLayout.setVerticalGroup(
            pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pantallaLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(combo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(generar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 232, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel1.add(pantalla, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 390, 420));

        pantalla2.setBackground(new java.awt.Color(255, 255, 255));
        pantalla2.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout pantalla2Layout = new javax.swing.GroupLayout(pantalla2);
        pantalla2.setLayout(pantalla2Layout);
        pantalla2Layout.setHorizontalGroup(
            pantalla2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 510, Short.MAX_VALUE)
        );
        pantalla2Layout.setVerticalGroup(
            pantalla2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 420, Short.MAX_VALUE)
        );

        jPanel1.add(pantalla2, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 50, 510, 420));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 990, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 990, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void generarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_generarMouseClicked
       String tipos = combo.getSelectedItem().toString();
       switch (tipos) {
           case "Elija una opcion":
               Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Elije una opción",
                       "Advertencia",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg1
               );
               break;
           case "Tipo de servicios":
               String reporte2 = ReportesC.serviciostipo(Servicios.generales);
               PanelReporte p2 = new PanelReporte(reporte2);
               repintar(p2);
               
               Icon iconmsg2 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Reporte generado",
                       "Éxito",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg2
               );
               break;
           case "Precio (mayor a menor)":
               String reporte = ReportesC.serviciosprecio2(Servicios.generales);
               PanelReporte p = new PanelReporte(reporte);
               repintar(p);
               
               Icon iconmsg3 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Reporte generado",
                       "Éxito",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg3
               );
               break;
           case "Precio (menor a mayor)":
               String reporte3 = ReportesC.serviciosprecio(Servicios.generales);
               PanelReporte p3 = new PanelReporte(reporte3);
               repintar(p3);
               
               Icon iconmsg4 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Reporte generado",
                       "Éxito",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg4
               );
               break;
           case "Ciudad":
               String reporte4 = ReportesC.serviciosciudad(Servicios.generales);
               PanelReporte p4 = new PanelReporte(reporte4);
               repintar(p4);
               
               Icon iconmsg5 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Reporte generado",
                       "Éxito",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg5
               );
               break;
           case "Calificación (mayor a menor)":
               String reporte5 = ReportesC.servicioscalificacion(Servicios.generales);
               PanelReporte p5 = new PanelReporte(reporte5);
               repintar(p5);
               
               Icon iconmsg6 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Reporte generado",
                       "Éxito",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg6
               );
               break;
           case "Calificación (menor a mayor)":
               String reporte6 = ReportesC.serviciocalificacion2(Servicios.generales);
               PanelReporte p6 = new PanelReporte(reporte6);
               repintar(p6);
               
               Icon iconmsg7 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Reporte generado",
                       "Éxito",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg7
               );
               break;
           case "Usuarios (mejor a peor)":
               String reporte7 = ReportesC.usuarios1();
               PanelReporte p7 = new PanelReporte(reporte7);
               repintar(p7);
               
               Icon iconmsg8 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Reporte generado",
                       "Éxito",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg8
               );
               break;
           case "Usuarios (peor a mejor)":
               String reporte8 = ReportesC.usuarios2();
               PanelReporte p8 = new PanelReporte(reporte8);
               repintar(p8);
               
               Icon iconmsg9 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
               JOptionPane.showMessageDialog(
                       null,
                       "Reporte generado",
                       "Éxito",
                       JOptionPane.PLAIN_MESSAGE,
                       iconmsg9
               );
               break;
       }
       cargarReportes();
    }//GEN-LAST:event_generarMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> combo;
    private javax.swing.JPanel generar;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel pantalla;
    private javax.swing.JPanel pantalla2;
    private javax.swing.JLabel servicio1;
    // End of variables declaration//GEN-END:variables
}
