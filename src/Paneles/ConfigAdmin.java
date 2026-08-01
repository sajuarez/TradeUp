package Paneles;
import Interfaz.Dashboard;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 *
 * @author santi
 */
public class ConfigAdmin extends javax.swing.JPanel {

    /**
     * Creates new form ConfigAdmin
     */
    public ConfigAdmin() {
        initComponents();
        
        redondearPanel(perfil, 20);
        redondearPanel(servicios, 20);
        redondearPanel(users, 20);
        redondearPanel(reportes, 20);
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
        
        reportes.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            reportes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            reportes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        reportes.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175);  

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                reportes.setBackground(colorHover);
                reportes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                reportes.setBackground(colorNormal);
                reportes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        users.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            users.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            users.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        users.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175);  

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                users.setBackground(colorHover);
                users.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                users.setBackground(colorNormal);
                users.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        servicios.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            servicios.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            servicios.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        servicios.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175);  

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                servicios.setBackground(colorHover);
                servicios.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                servicios.setBackground(colorNormal);
                servicios.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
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
        users = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        servicios = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        perfil = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        reportes = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        back = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        botones = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();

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
        exit.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 80, 30));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrarsesion.png"))); // NOI18N
        exit.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 40, -1));

        Contenido2.add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 520, 150, 50));

        users.setBackground(new java.awt.Color(204, 204, 204));
        users.setToolTipText("Mi perfil");
        users.setMinimumSize(new java.awt.Dimension(227, 52));
        users.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                usersMouseClicked(evt);
            }
        });
        users.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Usuarios");
        users.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 12, -1, 50));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/gestion-de-proyectos.png"))); // NOI18N
        jLabel10.setText("jLabel10");
        users.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 2, 29, 60));

        Contenido2.add(users, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 250, 70));

        servicios.setBackground(new java.awt.Color(204, 204, 204));
        servicios.setMinimumSize(new java.awt.Dimension(230, 52));
        servicios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                serviciosMouseClicked(evt);
            }
        });
        servicios.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Servicios");
        servicios.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 12, 170, 40));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/servicio-de-reparacion.png"))); // NOI18N
        jLabel9.setText("jLabel9");
        servicios.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 2, 32, 60));

        Contenido2.add(servicios, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 250, 70));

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

        reportes.setBackground(new java.awt.Color(204, 204, 204));
        reportes.setMinimumSize(new java.awt.Dimension(210, 52));
        reportes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reportesMouseClicked(evt);
            }
        });
        reportes.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));
        jLabel6.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Reportes");
        reportes.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 150, 50));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/informe-seo.png"))); // NOI18N
        reportes.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 40, 40));

        Contenido2.add(reportes, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 250, 70));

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
        jLabel15.setText("Bienvenido administrador");

        javax.swing.GroupLayout botonesLayout = new javax.swing.GroupLayout(botones);
        botones.setLayout(botonesLayout);
        botonesLayout.setHorizontalGroup(
            botonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, botonesLayout.createSequentialGroup()
                .addContainerGap(366, Short.MAX_VALUE)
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Contenido2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Contenido2, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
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
                "!Nos vemos pronto!",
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
        Perfil panel = new Perfil();
        repintar(panel);
    }//GEN-LAST:event_perfilMouseClicked

    private void serviciosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_serviciosMouseClicked
        AdminService panel = new AdminService();
        repintar(panel);
    }//GEN-LAST:event_serviciosMouseClicked

    private void usersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_usersMouseClicked
        AdminUsers panel = new AdminUsers();
        repintar(panel);
    }//GEN-LAST:event_usersMouseClicked

    private void reportesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportesMouseClicked
        Reportes panel = new Reportes();
        repintar(panel);
    }//GEN-LAST:event_reportesMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenido2;
    private javax.swing.JPanel back;
    private javax.swing.JPanel botones;
    private javax.swing.JPanel exit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel perfil;
    private javax.swing.JPanel reportes;
    private javax.swing.JPanel servicios;
    private javax.swing.JPanel users;
    // End of variables declaration//GEN-END:variables
}
