package Paneles;
import Clases.Usuario;
import Clases.*;
import Interfaz.Dashboard;
import Servicios.Belleza;
import Servicios.Deportes;
import Servicios.Educativo;
import Servicios.Entretenimiento;
import Servicios.Eventos;
import Servicios.MYR;
import Servicios.Produccion;
import Servicios.Salud;
import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Principal extends javax.swing.JPanel {
    
    private boolean imagen1;
    private Sbelleza panelb = new Sbelleza();
    private Seduca panele = new Seduca();
    private Descuento paneld = new Descuento();
    
    private String[] rutas = {
        "/Imagenes/Ilustración_sin_título (1).jpg",
        "/Imagenes/ingles2.png",
        "/Imagenes/Ilustración_sin_título 7.png"
    };
    private int indice = 0;
    private int desplazamiento = 0;  
    private Timer timerSlide;
    private Timer timerCambio;
    
    public Principal() {
        initComponents();
        ImageIcon fot2 = new ImageIcon(getClass().getResource("/Imagenes/IMG_1012.jpg"));
        Icon icono2 = new ImageIcon(fot2.getImage().getScaledInstance(640, 320, Image.SCALE_DEFAULT));
        anuncio2.setIcon(icono2);
        
        redondearPanel(anuncio12, 20);
        redondearPanel(abe9, 20);
        redondearPanel(aed9, 20);
        this.repaint();
        redondearLabel2(anuncio2, 20);
        iniciarSlider();
        ImageIcon fot = new ImageIcon(getClass().getResource("/Imagenes/ingles2.png"));
        Icon icono = new ImageIcon(fot.getImage().getScaledInstance(1280, 210, Image.SCALE_DEFAULT));
        anuncio1.setIcon(icono);
        this.repaint();
        imagen1 = true;
        abe9.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            abe9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            abe9.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        aed9.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            aed9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            aed9.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        anuncio2.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            anuncio2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            anuncio2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        anuncio1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            anuncio1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            anuncio1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }
    
    public void redondearLabel(JLabel label, int radio) {
        label.setOpaque(false);
        label.setUI(new javax.swing.plaf.basic.BasicLabelUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(c.getBackground());
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), radio, radio);
                g2.dispose();
                super.paint(g, c);
            }
        });
    }
    
    public void redondearLabel2(JLabel label, int radio) {
        label.setOpaque(false);
        label.setBorder(null);
        label.setUI(new javax.swing.plaf.basic.BasicLabelUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                java.awt.geom.RoundRectangle2D.Float clip
                        = new java.awt.geom.RoundRectangle2D.Float(
                                0, 0, c.getWidth(), c.getHeight(), radio, radio
                        );
                g2.setClip(clip);
                super.paint(g2, c);
                g2.dispose();
            }
        });
    }
    
    private void iniciarSlider() {
        timerSlide = new Timer(5, e -> {
            desplazamiento -= 10; 
            if (desplazamiento <= -1280) {
                desplazamiento = 0;
                indice++;
                if (indice >= rutas.length) {
                    indice = 0;
                }
                ImageIcon fot = new ImageIcon(getClass().getResource(rutas[indice]));
                Icon icono = new ImageIcon(fot.getImage().getScaledInstance(1280, 210, Image.SCALE_SMOOTH));
                anuncio1.setIcon(icono);
                timerSlide.stop();
            }

            anuncio1.repaint();
        });
        timerCambio = new Timer(3000, e -> {
            timerSlide.start();
        });

        ImageIcon fot = new ImageIcon(getClass().getResource(rutas[indice]));
        Icon icono = new ImageIcon(fot.getImage().getScaledInstance(1280, 210, Image.SCALE_SMOOTH));
        anuncio1.setIcon(icono);
        timerCambio.start();
    }
    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.translate(desplazamiento, 0);
        anuncio1.paint(g2);
    }
    
    private void repintar(JPanel panel) {
        panel.setSize(1280, 720);
        panel.setLocation(0, 0);
        anuncio1.removeAll();
        anuncio1.add(panel, BorderLayout.CENTER);
        anuncio1.revalidate();
        anuncio1.repaint();
    }
    
    private void repintar2(JPanel panel) {
    panel.setSize(1280, 600);
    panel.setLocation(0, 0);

    content1.removeAll();

    content1.setLayout(new BorderLayout());
    content1.add(panel, BorderLayout.CENTER);

    content1.revalidate();
    content1.repaint();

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


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        content1 = new javax.swing.JPanel();
        anuncio1 = new javax.swing.JLabel();
        content = new javax.swing.JPanel();
        anuncio2 = new javax.swing.JLabel();
        anuncio12 = new javax.swing.JPanel();
        jLabel82 = new javax.swing.JLabel();
        aed9 = new javax.swing.JPanel();
        jLabel83 = new javax.swing.JLabel();
        jLabel84 = new javax.swing.JLabel();
        jLabel85 = new javax.swing.JLabel();
        jLabel86 = new javax.swing.JLabel();
        abe9 = new javax.swing.JPanel();
        jLabel87 = new javax.swing.JLabel();
        jLabel88 = new javax.swing.JLabel();
        jLabel89 = new javax.swing.JLabel();
        jLabel90 = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(1280, 590));

        content1.setBackground(new java.awt.Color(255, 255, 255));
        content1.setForeground(new java.awt.Color(255, 255, 255));
        content1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        anuncio1.setBackground(new java.awt.Color(0, 0, 0));
        anuncio1.setForeground(new java.awt.Color(0, 0, 0));
        anuncio1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        content1.add(anuncio1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 210));

        content.setBackground(new java.awt.Color(255, 255, 255));
        content.setForeground(new java.awt.Color(255, 255, 255));
        content.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        anuncio2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        anuncio2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IMG_1012.jpg"))); // NOI18N
        anuncio2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                anuncio2MouseClicked(evt);
            }
        });
        content.add(anuncio2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 640, 320));

        anuncio12.setBackground(new java.awt.Color(204, 204, 204));
        anuncio12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel82.setBackground(new java.awt.Color(0, 0, 0));
        jLabel82.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        jLabel82.setForeground(new java.awt.Color(0, 0, 0));
        jLabel82.setText("Descuentos de la semana");
        anuncio12.add(jLabel82, new org.netbeans.lib.awtextra.AbsoluteConstraints(151, 12, -1, -1));

        aed9.setBackground(new java.awt.Color(255, 255, 255));
        aed9.setForeground(new java.awt.Color(255, 255, 255));
        aed9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                aed9MouseClicked(evt);
            }
        });
        aed9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel83.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/20-por-ciento (1).png"))); // NOI18N
        aed9.add(jLabel83, new org.netbeans.lib.awtextra.AbsoluteConstraints(76, 117, -1, 100));

        jLabel84.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/educacion-en-linea.png"))); // NOI18N
        aed9.add(jLabel84, new org.netbeans.lib.awtextra.AbsoluteConstraints(76, 57, -1, -1));

        jLabel85.setBackground(new java.awt.Color(0, 0, 0));
        jLabel85.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        jLabel85.setForeground(new java.awt.Color(0, 0, 0));
        jLabel85.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel85.setText("Educación");
        aed9.add(jLabel85, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, 100, -1));

        jLabel86.setBackground(new java.awt.Color(0, 0, 0));
        jLabel86.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        jLabel86.setForeground(new java.awt.Color(0, 0, 0));
        jLabel86.setText("En la compra \nde tu primer servicio.\n");
        aed9.add(jLabel86, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, -1, 20));

        anuncio12.add(aed9, new org.netbeans.lib.awtextra.AbsoluteConstraints(287, 47, 220, 250));

        abe9.setBackground(new java.awt.Color(255, 255, 255));
        abe9.setForeground(new java.awt.Color(255, 255, 255));
        abe9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                abeMouseClicked(evt);
            }
        });

        jLabel87.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/15-por-ciento (1).png"))); // NOI18N

        jLabel88.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/maquillaje.png"))); // NOI18N

        jLabel89.setBackground(new java.awt.Color(0, 0, 0));
        jLabel89.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        jLabel89.setForeground(new java.awt.Color(0, 0, 0));
        jLabel89.setText("Belleza");

        jLabel90.setBackground(new java.awt.Color(0, 0, 0));
        jLabel90.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        jLabel90.setForeground(new java.awt.Color(0, 0, 0));
        jLabel90.setText("En la compra \nde tu primer servicio.\n");

        javax.swing.GroupLayout abe9Layout = new javax.swing.GroupLayout(abe9);
        abe9.setLayout(abe9Layout);
        abe9Layout.setHorizontalGroup(
            abe9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, abe9Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(abe9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel90, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, abe9Layout.createSequentialGroup()
                        .addGroup(abe9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel87)
                            .addComponent(jLabel88)
                            .addComponent(jLabel89))
                        .addGap(64, 64, 64)))
                .addGap(14, 14, 14))
        );
        abe9Layout.setVerticalGroup(
            abe9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(abe9Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel89)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel88)
                .addGap(14, 14, 14)
                .addComponent(jLabel87)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel90)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        anuncio12.add(abe9, new org.netbeans.lib.awtextra.AbsoluteConstraints(38, 47, 220, 250));

        content.add(anuncio12, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 30, 540, 320));

        content1.add(content, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 1280, 380));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(content1, javax.swing.GroupLayout.PREFERRED_SIZE, 1280, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(content1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void abeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_abeMouseClicked
        // TODO add your handling code here:
        panelb.cargarServicios();
        repintar2(panelb);
    }//GEN-LAST:event_abeMouseClicked

    private void aed9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_aed9MouseClicked
        panele.cargarServicios();
        repintar2(panele);
    }//GEN-LAST:event_aed9MouseClicked

    private void anuncio2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_anuncio2MouseClicked
        // TODO add your handling code here:
        repintar2(paneld);
    }//GEN-LAST:event_anuncio2MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel abe9;
    private javax.swing.JPanel aed9;
    private javax.swing.JLabel anuncio1;
    private javax.swing.JPanel anuncio12;
    private javax.swing.JLabel anuncio2;
    private javax.swing.JPanel content;
    private javax.swing.JPanel content1;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel86;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel88;
    private javax.swing.JLabel jLabel89;
    private javax.swing.JLabel jLabel90;
    // End of variables declaration//GEN-END:variables
}
