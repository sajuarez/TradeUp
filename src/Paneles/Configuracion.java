package Paneles;
import Interfaz.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;

/**
 *
 * @author santi
 */
public class Configuracion extends javax.swing.JPanel {
    private comprados panelnuevo = new comprados();
    public Configuracion() {
        initComponents();
        redondearPanel(perfil, 20);
        redondearPanel(publicadosp, 20);
        redondearPanel(compradosp, 20);
        redondearPanel(review, 20);
        redondearPanel(saldotrade, 20);
        redondearPanel(exit, 50);
        redondearPanel(back, 50);
        
        
        exit.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            exit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            exit.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        exit.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exit.setBackground(colorHover);
                exit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                exit.setBackground(colorNormal);
                exit.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        review.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            review.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            review.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        review.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175);  

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                review.setBackground(colorHover);
                review.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                review.setBackground(colorNormal);
                review.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        compradosp.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            compradosp.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            compradosp.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        compradosp.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175);  

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                compradosp.setBackground(colorHover);
                compradosp.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                compradosp.setBackground(colorNormal);
                compradosp.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        publicadosp.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            publicadosp.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            publicadosp.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        publicadosp.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175);  

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                publicadosp.setBackground(colorHover);
                publicadosp.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                publicadosp.setBackground(colorNormal);
                publicadosp.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        perfil.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            perfil.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            perfil.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        perfil.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175);  

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                perfil.setBackground(colorHover);
                perfil.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                perfil.setBackground(colorNormal);
                perfil.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        back.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            back.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                back.setBackground(colorHover);
                back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                back.setBackground(colorNormal);
                back.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        saldotrade.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            saldotrade.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            saldotrade.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        saldotrade.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175);  

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                saldotrade.setBackground(colorHover);
                saldotrade.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                saldotrade.setBackground(colorNormal);
                saldotrade.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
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

    public JPanel getContenido2() {
        return Contenido2;
    }

    public void setContenido2(JPanel Contenido2) {
        this.Contenido2 = Contenido2;
    }
    
    public void repintar(JPanel panel) {
        panel.setSize(990, 500);
        panel.setLocation(0, 0);
        botones.removeAll();
        botones.add(panel, BorderLayout.CENTER);
        botones.revalidate();
        botones.repaint();
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Contenido2 = new javax.swing.JPanel();
        exit = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        compradosp = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        publicadosp = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        perfil = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        review = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        back = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        botones = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        saldotrade = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        divisa = new javax.swing.JLabel();

        Contenido2.setBackground(new java.awt.Color(255, 255, 255));
        Contenido2.setForeground(new java.awt.Color(255, 255, 255));
        Contenido2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        exit.setBackground(new java.awt.Color(204, 204, 204));
        exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                exitMouseClicked(evt);
            }
        });
        exit.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setBackground(new java.awt.Color(0, 0, 0));
        jLabel12.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Cerrar sesión");
        exit.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, -1, 30));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrarsesion.png"))); // NOI18N
        jLabel13.setText("jLabel8");
        exit.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 40, -1));

        Contenido2.add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 520, 150, 50));

        compradosp.setBackground(new java.awt.Color(204, 204, 204));
        compradosp.setToolTipText("Mi perfil");
        compradosp.setMinimumSize(new java.awt.Dimension(227, 52));
        compradosp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                compradospMouseClicked(evt);
            }
        });
        compradosp.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Servicios comprados");
        compradosp.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 12, -1, 50));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/bolsa-de-la-compra.png"))); // NOI18N
        jLabel10.setText("jLabel10");
        compradosp.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 2, 29, 60));

        Contenido2.add(compradosp, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 250, 70));
        compradosp.getAccessibleContext().setAccessibleDescription("");

        publicadosp.setBackground(new java.awt.Color(204, 204, 204));
        publicadosp.setMinimumSize(new java.awt.Dimension(230, 52));
        publicadosp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                publicadosppMouseClicked(evt);
            }
        });
        publicadosp.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Servicios publicados");
        publicadosp.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 12, 170, 40));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ventas.png"))); // NOI18N
        jLabel9.setText("jLabel9");
        publicadosp.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 2, 32, 60));

        Contenido2.add(publicadosp, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 250, 70));

        perfil.setBackground(new java.awt.Color(204, 204, 204));
        perfil.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                perfilMouseClicked(evt);
            }
        });
        perfil.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Mi perfil");
        perfil.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 22, 70, 30));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/user.png"))); // NOI18N
        jLabel8.setText("jLabel8");
        perfil.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 31, -1));

        Contenido2.add(perfil, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 250, 70));

        review.setBackground(new java.awt.Color(204, 204, 204));
        review.setMinimumSize(new java.awt.Dimension(210, 52));
        review.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reviewMouseClicked(evt);
            }
        });
        review.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));
        jLabel6.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Mis reseñas");
        review.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 150, 50));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/clasificacion.png"))); // NOI18N
        review.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 40, 40));

        Contenido2.add(review, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 250, 70));

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));
        jLabel7.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Mi cuenta");
        Contenido2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        back.setBackground(new java.awt.Color(204, 204, 204));
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                backMouseClicked(evt);
            }
        });
        back.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha-hacia-atras (1).png"))); // NOI18N
        back.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, 30, 50));

        jLabel2.setBackground(new java.awt.Color(0, 0, 0));
        jLabel2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Regresar");
        back.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 90, 30));

        Contenido2.add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 520, 150, 50));

        botones.setBackground(new java.awt.Color(255, 255, 255));
        botones.setForeground(new java.awt.Color(255, 255, 255));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/bienvenido-de-nuevo.png"))); // NOI18N

        jLabel15.setBackground(new java.awt.Color(0, 0, 0));
        jLabel15.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("¡Empieza a comprar ahora!");

        javax.swing.GroupLayout botonesLayout = new javax.swing.GroupLayout(botones);
        botones.setLayout(botonesLayout);
        botonesLayout.setHorizontalGroup(
            botonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, botonesLayout.createSequentialGroup()
                .addContainerGap(356, Short.MAX_VALUE)
                .addGroup(botonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, botonesLayout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(93, 93, 93)))
                .addGap(327, 327, 327))
        );
        botonesLayout.setVerticalGroup(
            botonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(botonesLayout.createSequentialGroup()
                .addGap(121, 121, 121)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel15)
                .addContainerGap(211, Short.MAX_VALUE))
        );

        Contenido2.add(botones, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 0, 990, 500));

        saldotrade.setBackground(new java.awt.Color(204, 204, 204));
        saldotrade.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                saldotradeMouseClicked(evt);
            }
        });
        saldotrade.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setBackground(new java.awt.Color(0, 0, 0));
        jLabel16.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 0, 0));
        jLabel16.setText("Saldo TradeUp");
        saldotrade.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 150, 50));

        divisa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/divisa.png"))); // NOI18N
        saldotrade.add(divisa, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 40, 40));

        Contenido2.add(saldotrade, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 410, 250, 70));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Contenido2, javax.swing.GroupLayout.PREFERRED_SIZE, 1280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Contenido2, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void exitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exitMouseClicked
        Login.useractual = null;
        Interfaz.Dashboard.sesion = false;

        java.awt.Window window = SwingUtilities.getWindowAncestor(this);
        if (window instanceof Interfaz.Dashboard) {
            Interfaz.Dashboard dashboard = (Interfaz.Dashboard) window;
            Login loginPanel = new Login();
            dashboard.repintar(loginPanel);
        }
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/bot-conversacional.png");
        JOptionPane.showMessageDialog(
                null,
                "¡Nos vemos pronto!",
                "Sesión cerrada",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
    }//GEN-LAST:event_exitMouseClicked

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        Dashboard padre = (Dashboard) SwingUtilities.getWindowAncestor(this);
        padre.mostrarPrincipal();
    }//GEN-LAST:event_backMouseClicked

    private void perfilMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_perfilMouseClicked
        //Codigo para cambiar al panel de perfil
        Perfil panel = new Perfil();
        repintar(panel);
    }//GEN-LAST:event_perfilMouseClicked

    private void publicadosppMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_publicadosppMouseClicked
        publicados panel = new publicados();
        repintar(panel);
    }//GEN-LAST:event_publicadosppMouseClicked

    private void compradospMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_compradospMouseClicked

        repintar(panelnuevo);
    }//GEN-LAST:event_compradospMouseClicked

    private void reviewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reviewMouseClicked
        reseñas panel = new reseñas();
        repintar(panel);
    }//GEN-LAST:event_reviewMouseClicked

    private void saldotradeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_saldotradeMouseClicked
        saldot panel = new saldot();
        repintar(panel);
    }//GEN-LAST:event_saldotradeMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenido2;
    private javax.swing.JPanel back;
    private javax.swing.JPanel botones;
    private javax.swing.JPanel compradosp;
    private javax.swing.JLabel divisa;
    private javax.swing.JPanel exit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel perfil;
    private javax.swing.JPanel publicadosp;
    private javax.swing.JPanel review;
    private javax.swing.JPanel saldotrade;
    // End of variables declaration//GEN-END:variables
}
