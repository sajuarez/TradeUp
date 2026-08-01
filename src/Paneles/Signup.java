package Paneles;
import Clases.Administrador;
import Clases.Usuario;
import Interfaz.Dashboard;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.time.LocalDate;
import java.util.Random;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Signup extends javax.swing.JPanel {
    
    private String correosave;
    private String contraseñasave;
    private LocalDate fechaAlta;
    
    public Signup(String correo, String contraseña) {
        initComponents();
        this.correosave = correo;
        this.contraseñasave = contraseña;
        
        ImageIcon fot = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/pngegg.png");
        Icon icono = new ImageIcon(fot.getImage().getScaledInstance(130, 60, Image.SCALE_DEFAULT));
        sonrisa.setIcon(icono);
        setOpaque(false);
        
        redondearPanel(panellogin, 20);
        redondearPanel(continuar, 30);
        redondearPanel(back, 50);
        redondeartext(user1, 15);
        redondeartext(name1, 15);
        redondeartext(app1, 15);
        redondeartext(apm1, 15);
        redondeartext(telefono, 15);
        redondeartext(calle, 15);
        redondeartext(numero, 15);
        redondeartext(ciudad, 15);
        redondeartext(estado, 15);
        redondeartext(cp, 15);
        
        continuar.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            continuar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            continuar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        continuar.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(255,153,0); 
            Color colorHover = new Color(255, 187, 0); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                continuar.setBackground(colorHover);
                continuar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                continuar.setBackground(colorNormal);
                continuar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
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

    public void redondeartext(JTextField textField, int radio) {
        textField.setOpaque(false);
        textField.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)); // margen interior opcional

        textField.setUI(new javax.swing.plaf.basic.BasicTextFieldUI() {
            @Override
            protected void paintSafely(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(textField.getBackground());
                g2.fillRoundRect(0, 0, textField.getWidth(), textField.getHeight(), radio, radio);
                g2.drawRoundRect(0, 0, textField.getWidth() - 1, textField.getHeight() - 1, radio, radio);
                g2.dispose();
                super.paintSafely(g);
            }
        });
    }
    
    public JTextField getApm1() {
        return apm1;
    }

    public void setApm1(JTextField apm1) {
        this.apm1 = apm1;
    }

    public JTextField getApp1() {
        return app1;
    }

    public void setApp1(JTextField app1) {
        this.app1 = app1;
    }

    public JTextField getCalle() {
        return calle;
    }

    public void setCalle(JTextField calle) {
        this.calle = calle;
    }

    public JTextField getCiudad() {
        return ciudad;
    }

    public void setCiudad(JTextField ciudad) {
        this.ciudad = ciudad;
    }

    public JTextField getCp() {
        return cp;
    }

    public void setCp(JTextField cp) {
        this.cp = cp;
    }

    public JTextField getEstado() {
        return estado;
    }

    public void setEstado(JTextField estado) {
        this.estado = estado;
    }

    public JTextField getName1() {
        return name1;
    }

    public void setName1(JTextField name1) {
        this.name1 = name1;
    }

    public JTextField getNumero() {
        return numero;
    }

    public void setNumero(JTextField numero) {
        this.numero = numero;
    }

    public JTextField getTelefono() {
        return telefono;
    }

    public void setTelefono(JTextField telefono) {
        this.telefono = telefono;
    }

    public JTextField getUser1() {
        return user1;
    }

    public void setUser1(JTextField user1) {
        this.user1 = user1;
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        panellogin = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        cp = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        continuar = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        telefono = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        calle = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        numero = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        ciudad = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        estado = new javax.swing.JTextField();
        user1 = new javax.swing.JTextField();
        name1 = new javax.swing.JTextField();
        app1 = new javax.swing.JTextField();
        apm1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        sonrisa = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        back = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        jTextField1.setText("jTextField1");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panellogin.setBackground(new java.awt.Color(204, 204, 204));
        panellogin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Completar el registro");
        panellogin.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(344, 18, -1, -1));

        cp.setBackground(new java.awt.Color(255, 255, 255));
        cp.setForeground(new java.awt.Color(0, 0, 0));
        panellogin.add(cp, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 280, 230, -1));

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Crea un usuario");
        panellogin.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 60, 168, -1));

        continuar.setBackground(new java.awt.Color(255, 153, 0));
        continuar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                continuarMouseClicked(evt);
            }
        });

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Continuar");

        javax.swing.GroupLayout continuarLayout = new javax.swing.GroupLayout(continuar);
        continuar.setLayout(continuarLayout);
        continuarLayout.setHorizontalGroup(
            continuarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, continuarLayout.createSequentialGroup()
                .addContainerGap(52, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(50, 50, 50))
        );
        continuarLayout.setVerticalGroup(
            continuarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, continuarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 18, Short.MAX_VALUE)
                .addContainerGap())
        );

        panellogin.add(continuar, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 330, -1, -1));

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));
        jLabel6.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Ingresa tu nombre");
        panellogin.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 110, 168, -1));

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));
        jLabel7.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Al continuar, aceptas las Condiciones de uso y el Aviso de privacidad de TradeUp.");
        panellogin.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 370, 465, -1));

        jLabel10.setBackground(new java.awt.Color(0, 0, 0));
        jLabel10.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Ingresa tu apellido paterno");
        panellogin.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 168, -1));

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Ingresa tu apellido materno");
        panellogin.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 210, 168, -1));

        jLabel12.setBackground(new java.awt.Color(0, 0, 0));
        jLabel12.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Ingresa tu numero de telefono");
        panellogin.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 260, 168, -1));

        jLabel13.setBackground(new java.awt.Color(0, 0, 0));
        jLabel13.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Calle");
        panellogin.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 60, 168, -1));

        telefono.setBackground(new java.awt.Color(255, 255, 255));
        telefono.setForeground(new java.awt.Color(0, 0, 0));
        telefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                telefonoActionPerformed(evt);
            }
        });
        panellogin.add(telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, 230, -1));

        jLabel14.setBackground(new java.awt.Color(0, 0, 0));
        jLabel14.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 0, 0));
        jLabel14.setText("Codigo postal");
        panellogin.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 260, 168, -1));

        calle.setBackground(new java.awt.Color(255, 255, 255));
        calle.setForeground(new java.awt.Color(0, 0, 0));
        panellogin.add(calle, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 80, 230, -1));

        jLabel15.setBackground(new java.awt.Color(0, 0, 0));
        jLabel15.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("Número");
        panellogin.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 110, 168, -1));

        numero.setBackground(new java.awt.Color(255, 255, 255));
        numero.setForeground(new java.awt.Color(0, 0, 0));
        panellogin.add(numero, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 130, 230, -1));

        jLabel16.setBackground(new java.awt.Color(0, 0, 0));
        jLabel16.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 0, 0));
        jLabel16.setText("Ciudad");
        panellogin.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 160, 168, -1));

        ciudad.setBackground(new java.awt.Color(255, 255, 255));
        ciudad.setForeground(new java.awt.Color(0, 0, 0));
        panellogin.add(ciudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 180, 230, -1));

        jLabel17.setBackground(new java.awt.Color(0, 0, 0));
        jLabel17.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(0, 0, 0));
        jLabel17.setText("Estado");
        panellogin.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 210, 168, -1));

        estado.setBackground(new java.awt.Color(255, 255, 255));
        estado.setForeground(new java.awt.Color(0, 0, 0));
        panellogin.add(estado, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 230, 230, -1));

        user1.setBackground(new java.awt.Color(255, 255, 255));
        user1.setForeground(new java.awt.Color(0, 0, 0));
        user1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                user1ActionPerformed(evt);
            }
        });
        panellogin.add(user1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 80, 230, -1));

        name1.setBackground(new java.awt.Color(255, 255, 255));
        name1.setForeground(new java.awt.Color(0, 0, 0));
        name1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                name1ActionPerformed(evt);
            }
        });
        panellogin.add(name1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 130, 230, -1));

        app1.setBackground(new java.awt.Color(255, 255, 255));
        app1.setForeground(new java.awt.Color(0, 0, 0));
        app1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                app1ActionPerformed(evt);
            }
        });
        panellogin.add(app1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 180, 230, -1));

        apm1.setBackground(new java.awt.Color(255, 255, 255));
        apm1.setForeground(new java.awt.Color(0, 0, 0));
        apm1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apm1ActionPerformed(evt);
            }
        });
        panellogin.add(apm1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 230, 230, -1));

        jPanel1.add(panellogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, 890, 410));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Telugu MN", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("TradeUp");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 10, -1, -1));
        jPanel1.add(sonrisa, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 30, 130, 60));

        jLabel2.setBackground(new java.awt.Color(0, 0, 0));
        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText(".com.mx");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 30, -1, -1));

        back.setBackground(new java.awt.Color(204, 204, 204));
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                backMouseClicked(evt);
            }
        });
        back.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha-hacia-atras (1).png"))); // NOI18N
        back.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 30, 30));

        jLabel9.setBackground(new java.awt.Color(0, 0, 0));
        jLabel9.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Regresar");
        back.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, 90, 50));

        jPanel1.add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 520, 150, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void continuarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_continuarMouseClicked
        String user2 = user1.getText();
        String nombre2 = name1.getText();
        String app = app1.getText();
        String apm = apm1.getText();
        String telefono2 = telefono.getText();
        String calle2 = calle.getText();
        String numero2 = numero.getText();
        String ciudad2 = ciudad.getText();
        String estado2 = estado.getText();
        String cp2 = cp.getText();
        String tipouser = "Usuario";
        Random nuevo = new Random();
        int id = nuevo.nextInt(10000);
        String identificador = String.valueOf(id);
        this.fechaAlta = LocalDate.now();
        
        if (user2.isEmpty() || nombre2.isEmpty() || app.isEmpty() || apm.isEmpty()
                || telefono2.isEmpty() || calle2.isEmpty() || numero2.isEmpty()
                || ciudad2.isEmpty() || estado2.isEmpty() || cp2.isEmpty()) {

            Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
            JOptionPane.showMessageDialog(
                    null,
                    "LLena todos los campos",
                    "Campos incompletos",
                    JOptionPane.PLAIN_MESSAGE,
                    iconmsg1
            );
            return;
        }
        
        boolean disponible = true;

        for (Usuario u : Usuario.getUsuarios()) {
            if (u.getUsuario().equalsIgnoreCase(user2)) {
                disponible = false;
                break;
            }
        }

        if (disponible) {
            for (Administrador a : Administrador.getAdministradores()) {
                if (a.getUsuario().equalsIgnoreCase(user2)) {
                    disponible = false;
                    break;
                }
            }
        }

        if (!disponible) {
            Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/error.png");
            JOptionPane.showMessageDialog(
                    null,
                    "Elige otro nombre de usuario",
                    "Usuario en uso",
                    JOptionPane.PLAIN_MESSAGE,
                    iconmsg1
            );
            user1.setText("");
            user1.requestFocus(); 
            return;
        }
        
        Usuario nuevo1 = new Usuario(user2, contraseñasave, nombre2, app, apm, calle2, numero2, ciudad2, estado2, cp2, telefono2, correosave, identificador, tipouser);
        Usuario.aggUsuario(nuevo1);
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Inicio de sesión exitoso",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        Login.useractual = nuevo1;
        Dashboard.setSesion(true);
        
        java.awt.Window window = SwingUtilities.getWindowAncestor(this);
        if (window instanceof Interfaz.Dashboard) {
            Interfaz.Dashboard dash = (Interfaz.Dashboard) window;
            Configuracion panelConfig = new Configuracion();
            dash.repintar(panelConfig);
        }  
    }//GEN-LAST:event_continuarMouseClicked

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        Dashboard padre = (Dashboard) SwingUtilities.getWindowAncestor(this);
        padre.mostrarPrincipal();
    }//GEN-LAST:event_backMouseClicked

    private void telefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_telefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_telefonoActionPerformed

    private void user1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_user1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_user1ActionPerformed

    private void name1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_name1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_name1ActionPerformed

    private void app1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_app1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_app1ActionPerformed

    private void apm1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apm1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_apm1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField apm1;
    private javax.swing.JTextField app1;
    private javax.swing.JPanel back;
    private javax.swing.JTextField calle;
    private javax.swing.JTextField ciudad;
    private javax.swing.JPanel continuar;
    private javax.swing.JTextField cp;
    private javax.swing.JTextField estado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField name1;
    private javax.swing.JTextField numero;
    private javax.swing.JPanel panellogin;
    private javax.swing.JLabel sonrisa;
    private javax.swing.JTextField telefono;
    private javax.swing.JTextField user1;
    // End of variables declaration//GEN-END:variables
}
