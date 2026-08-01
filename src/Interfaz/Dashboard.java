package Interfaz;
import Clases.Administrador;
import Clases.Usuario;
import Paneles.Configuracion;
import Paneles.Principal;
import java.awt.BorderLayout;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import Paneles.*;
import Servicios.Belleza;
import Servicios.Deportes;
import Servicios.Educativo;
import Servicios.Entretenimiento;
import Servicios.Eventos;
import Servicios.MYR;
import Servicios.Produccion;
import Servicios.Salud;
import java.awt.Taskbar;
import java.awt.Toolkit;
import javax.swing.JOptionPane;
import Clases.*;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;

public class Dashboard extends javax.swing.JFrame {
    private Principal panelPrincipal;
    private Configuracion panelConfig;
    private Sbelleza panelbelleza = new Sbelleza();;
    private Sdeportes paneldepo = new Sdeportes();
    private Seduca paneleduca = new Seduca();
    private Sentre panelentre = new Sentre();
    private Seventos paneleve = new Seventos();
    private Smyr panelmyr = new Smyr();
    private Sprodu panelprodu = new Sprodu();
    private Ssalud panelsalud = new Ssalud();
    private Sservicios panels = new Sservicios();
    private buscador buscadorPanel;
    
    public static boolean sesion=false;
    
    public Dashboard() {
        initComponents();
        setSize(1280, 740);
        setTitle("TradeUp");
        setIconImage(new ImageIcon(getClass().getResource("/Imagenes/bienes.png")).getImage());
        setLocationRelativeTo(null);
        try {
            Image dockIcon = Toolkit.getDefaultToolkit().getImage(
                    getClass().getResource("/Imagenes/bienes.png")
            );
            Taskbar.getTaskbar().setIconImage(dockIcon);
        } catch (Exception e) {
            System.out.println("No se pudo asignar el ícono del Dock: " + e.getMessage());
        }
        setResizable(false);  
        Usuario.predeterminadosU();
        Administrador.predeterminadosA();
        Belleza.predeterminados(); 
        Deportes.predeterminados();
        Educativo.predeterminados();
        Entretenimiento.predeterminados();
        Eventos.Predeterinados();
        MYR.Predeterminados();
        Produccion.Predeterminados();
        Salud.Predeterminados();
        Usuario.aggreseñas();
        
        ImageIcon fot = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/pngegg.png");
        Icon icono = new ImageIcon(fot.getImage().getScaledInstance(sonrisa.getWidth(), sonrisa.getHeight(), Image.SCALE_DEFAULT));
        sonrisa.setIcon(icono);
        ImageIcon fo2 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/menu.png");
        Icon icono2 = new ImageIcon(fo2.getImage().getScaledInstance(menu.getWidth(), menu.getHeight(), Image.SCALE_DEFAULT));
        menu.setIcon(icono2);
        ImageIcon fo3 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/carro-de-la-compra128.png");
        Icon icono3 = new ImageIcon(fo3.getImage().getScaledInstance(carrito.getWidth(), carrito.getHeight(), Image.SCALE_DEFAULT));
        carrito.setIcon(icono3);
        ImageIcon fo4 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/buscando (1).png");
        panelPrincipal = new Principal();
        repintar(panelPrincipal);
        
        
        
        menu.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            menu.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            menu.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
      
        
        buscar.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            buscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            buscar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        carrito.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            carrito.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            carrito.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        vender.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            vender.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            vender.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        reco.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            reco.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            reco.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j2.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j3.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j4.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j4.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j5.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j6.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j6.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j7.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j7.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j8.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j8.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        j9.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            j9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            j9.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        trade.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            trade.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            trade.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
    }

    public void actualizarComponentesPorUsuario() {
        if (Login.useractual instanceof Administrador) {
            carrito.setVisible(false);
            vender.setVisible(false);
        } else {
            carrito.setVisible(true);
            vender.setVisible(true);
        }
    }
    
    public static boolean isSesion() {
        return sesion;
    }

    public static void setSesion(boolean sesion) {
        Dashboard.sesion = sesion;
    }

    public void repintar(JPanel panel) {
        panel.setSize(1280, 600);
        panel.setLocation(0, 0);
        Contenido.removeAll();
        Contenido.add(panel, BorderLayout.CENTER);
        Contenido.revalidate();
        Contenido.repaint();
    }
    
    public void mostrarPrincipal() {
        Principal panel = new Principal();
        repintar(panel);
    }
    
    public void mostrarConfig() {
        panelConfig = new Configuracion();
        repintar(panelConfig);
    }

    public void actualizarPanelSesion() {
        if (!sesion) {
            Login panel2 = new Login();
            repintar(panel2);
        } else {
            if (Login.useractual instanceof Administrador) {
                ConfigAdmin panel2 = new ConfigAdmin();
                repintar(panel2);
            } else if (Login.useractual instanceof Usuario) {
                Configuracion panel = new Configuracion();
                repintar(panel);
            }
        }
    }
    public void mostrarPanel(JPanel panel) {
        Contenido.removeAll();
        Contenido.add(panel, BorderLayout.CENTER);
        Contenido.revalidate();
        Contenido.repaint();      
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
        jPanel2 = new javax.swing.JPanel();
        trade = new javax.swing.JLabel();
        sonrisa = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        carrito = new javax.swing.JLabel();
        menu = new javax.swing.JLabel();
        buscar = new javax.swing.JLabel();
        barra = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        buscador = new javax.swing.JTextPane();
        jPanel3 = new javax.swing.JPanel();
        vender = new javax.swing.JLabel();
        reco = new javax.swing.JLabel();
        j1 = new javax.swing.JLabel();
        j2 = new javax.swing.JLabel();
        j3 = new javax.swing.JLabel();
        j4 = new javax.swing.JLabel();
        j5 = new javax.swing.JLabel();
        j6 = new javax.swing.JLabel();
        j7 = new javax.swing.JLabel();
        j8 = new javax.swing.JLabel();
        j9 = new javax.swing.JLabel();
        Contenido = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(20, 33, 46));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        trade.setBackground(new java.awt.Color(255, 255, 255));
        trade.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        trade.setForeground(new java.awt.Color(255, 255, 255));
        trade.setText("TradeUp");
        trade.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tradeMouseClicked(evt);
            }
        });
        jPanel2.add(trade, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 10, -1, -1));
        jPanel2.add(sonrisa, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 130, 60));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText(".com.mx");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 30, -1, -1));

        carrito.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/carro-de-la-compra128.png"))); // NOI18N
        carrito.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                carritoMouseClicked(evt);
            }
        });
        jPanel2.add(carrito, new org.netbeans.lib.awtextra.AbsoluteConstraints(1150, 10, 50, 50));

        menu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/menu.png"))); // NOI18N
        menu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                menuMouseClicked(evt);
            }
        });
        jPanel2.add(menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(1210, 20, 50, 50));

        buscar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        buscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/lupa (1).png"))); // NOI18N
        buscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buscarMouseClicked(evt);
            }
        });
        jPanel2.add(buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 29, 40, -1));

        barra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Ilustración_sin_título 6.png"))); // NOI18N
        jPanel2.add(barra, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 13, -1, -1));

        jScrollPane1.setBorder(null);
        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        buscador.setBorder(null);
        buscador.setMargin(new java.awt.Insets(0, 0, 0, 0));
        buscador.setSelectionColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(buscador, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 30, 400, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 80));

        jPanel3.setBackground(new java.awt.Color(32, 57, 79));

        vender.setBackground(new java.awt.Color(255, 255, 255));
        vender.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        vender.setForeground(new java.awt.Color(255, 255, 255));
        vender.setText("Vender");
        vender.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                venderMouseClicked(evt);
            }
        });

        reco.setBackground(new java.awt.Color(255, 255, 255));
        reco.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        reco.setForeground(new java.awt.Color(255, 255, 255));
        reco.setText("Todos los servicios");
        reco.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                recoMouseClicked(evt);
            }
        });

        j1.setBackground(new java.awt.Color(255, 255, 255));
        j1.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j1.setForeground(new java.awt.Color(255, 255, 255));
        j1.setText("Belleza");
        j1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j1MouseClicked(evt);
            }
        });

        j2.setBackground(new java.awt.Color(255, 255, 255));
        j2.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j2.setForeground(new java.awt.Color(255, 255, 255));
        j2.setText("Deportes");
        j2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j2MouseClicked(evt);
            }
        });

        j3.setBackground(new java.awt.Color(255, 255, 255));
        j3.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j3.setForeground(new java.awt.Color(255, 255, 255));
        j3.setText("Educación");
        j3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j3MouseClicked(evt);
            }
        });

        j4.setBackground(new java.awt.Color(255, 255, 255));
        j4.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j4.setForeground(new java.awt.Color(255, 255, 255));
        j4.setText("Entretenimiento");
        j4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j4MouseClicked(evt);
            }
        });

        j5.setBackground(new java.awt.Color(255, 255, 255));
        j5.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j5.setForeground(new java.awt.Color(255, 255, 255));
        j5.setText("Eventos");
        j5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j5MouseClicked(evt);
            }
        });

        j6.setBackground(new java.awt.Color(255, 255, 255));
        j6.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j6.setForeground(new java.awt.Color(255, 255, 255));
        j6.setText("Mantenimiento y reparación");
        j6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j6MouseClicked(evt);
            }
        });

        j7.setBackground(new java.awt.Color(255, 255, 255));
        j7.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j7.setForeground(new java.awt.Color(255, 255, 255));
        j7.setText("Producción ");
        j7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j7MouseClicked(evt);
            }
        });

        j8.setBackground(new java.awt.Color(255, 255, 255));
        j8.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j8.setForeground(new java.awt.Color(255, 255, 255));
        j8.setText("Salud y bienestar");
        j8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j8MouseClicked(evt);
            }
        });

        j9.setBackground(new java.awt.Color(255, 255, 255));
        j9.setFont(new java.awt.Font("Helvetica Neue", 1, 20)); // NOI18N
        j9.setForeground(new java.awt.Color(255, 255, 255));
        j9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        j9.setText("Membresía TradeUp");
        j9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                j9MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(vender)
                .addGap(18, 18, 18)
                .addComponent(reco)
                .addGap(18, 18, 18)
                .addComponent(j1)
                .addGap(18, 18, 18)
                .addComponent(j2)
                .addGap(18, 18, 18)
                .addComponent(j3)
                .addGap(18, 18, 18)
                .addComponent(j4)
                .addGap(18, 18, 18)
                .addComponent(j5)
                .addGap(18, 18, 18)
                .addComponent(j6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(j7, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(j8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(j9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(vender)
                    .addComponent(reco)
                    .addComponent(j1)
                    .addComponent(j2)
                    .addComponent(j3)
                    .addComponent(j4)
                    .addComponent(j5)
                    .addComponent(j6)
                    .addComponent(j7)
                    .addComponent(j8)
                    .addComponent(j9))
                .addContainerGap(9, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 1280, 40));

        Contenido.setBackground(new java.awt.Color(255, 255, 255));
        Contenido.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout ContenidoLayout = new javax.swing.GroupLayout(Contenido);
        Contenido.setLayout(ContenidoLayout);
        ContenidoLayout.setHorizontalGroup(
            ContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1280, Short.MAX_VALUE)
        );
        ContenidoLayout.setVerticalGroup(
            ContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );

        jPanel1.add(Contenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 1280, 600));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1280, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 720, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void menuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuMouseClicked
        if (sesion == false) {
            Login panel2 = new Login();
            repintar(panel2);
        } else {
            if (Login.useractual instanceof Administrador) {
                ConfigAdmin panel2 = new ConfigAdmin();
                repintar(panel2);
            } else if (Login.useractual instanceof Usuario) {
                Configuracion panel = new Configuracion();
                repintar(panel);
            }
        }   
    }//GEN-LAST:event_menuMouseClicked

    private void carritoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_carritoMouseClicked
         if (Dashboard.isSesion()==false) {
            Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
            JOptionPane.showMessageDialog(
                    null,
                    "Inicia sesión antes de acceder al carrito",
                    "Advertencia",
                    JOptionPane.PLAIN_MESSAGE,
                    iconmsg1
            );
            return;
        }
        Carrito panel = new Carrito();
        repintar(panel);
    }//GEN-LAST:event_carritoMouseClicked

    private void venderMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_venderMouseClicked
        //codigooo
        vender1 panel = new vender1();
        repintar(panel);
    }//GEN-LAST:event_venderMouseClicked

    private void j1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j1MouseClicked
        //mostrar servicios de belleza
        Sbelleza nuevo = new Sbelleza();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_j1MouseClicked

    private void j2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j2MouseClicked
        //deportes
        Sdeportes nuevo = new Sdeportes();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_j2MouseClicked

    private void j3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j3MouseClicked
        Seduca nuevo = new Seduca();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_j3MouseClicked

    private void j4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j4MouseClicked
        // TODO add your handling code here:
        Sentre nuevo = new Sentre();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_j4MouseClicked

    private void j5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j5MouseClicked
        // TODO add your handling code here:
        Seventos nuevo = new Seventos();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_j5MouseClicked

    private void j6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j6MouseClicked
        // TODO add your handling code here:
        Smyr nuevo = new Smyr();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_j6MouseClicked

    private void j7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j7MouseClicked
        // TODO add your handling code here:
        Sprodu nuevo = new Sprodu();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_j7MouseClicked

    private void j8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j8MouseClicked
        // TODO add your handling code here:
        Ssalud nuevo = new Ssalud();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_j8MouseClicked

    private void tradeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tradeMouseClicked
        Principal panel = new Principal();
        repintar(panel);
    }//GEN-LAST:event_tradeMouseClicked

    private void j9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_j9MouseClicked
        // TODO add your handling code here:
        if (Dashboard.isSesion()==false) {
            return;
        }
        Membresia panel = new Membresia();
        repintar(panel);
    }//GEN-LAST:event_j9MouseClicked

    private void recoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_recoMouseClicked
        // TODO add your handling code here:
        Sservicios nuevo = new Sservicios();
        nuevo.cargarServicios();
        repintar(nuevo);
    }//GEN-LAST:event_recoMouseClicked

    private void buscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buscarMouseClicked

        buscadorPanel = new buscador();
        repintar(buscadorPanel);

        
        buscadorPanel.filtrarServicios(buscador.getText());
        buscador.setText("");
    }//GEN-LAST:event_buscarMouseClicked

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
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenido;
    private javax.swing.JLabel barra;
    private javax.swing.JTextPane buscador;
    private javax.swing.JLabel buscar;
    private javax.swing.JLabel carrito;
    private javax.swing.JLabel j1;
    private javax.swing.JLabel j2;
    private javax.swing.JLabel j3;
    private javax.swing.JLabel j4;
    private javax.swing.JLabel j5;
    private javax.swing.JLabel j6;
    private javax.swing.JLabel j7;
    private javax.swing.JLabel j8;
    private javax.swing.JLabel j9;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel menu;
    private javax.swing.JLabel reco;
    private javax.swing.JLabel sonrisa;
    private javax.swing.JLabel trade;
    private javax.swing.JLabel vender;
    // End of variables declaration//GEN-END:variables
}
