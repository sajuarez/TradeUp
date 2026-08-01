package Paneles;
import Interfaz.Dashboard;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import Clases.*;
import Servicios.*;
import javax.swing.JOptionPane;
import Interfaz.*;
import java.awt.BorderLayout;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JTextPane;

public class Login extends javax.swing.JPanel {

    public static Usuario useractual;
    
    public Login() {
        initComponents();
        redondearPanel(panellogin, 20);
        redondearPanel(continuar, 30);
        redondearPanel(back, 50);
        redondeartext(correo, 15);
        redondearcontra(contraseña, 15);
        ImageIcon fot = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/pngegg.png");
        Icon icono = new ImageIcon(fot.getImage().getScaledInstance(130, 60, Image.SCALE_DEFAULT));
        sonrisa.setIcon(icono);
        setOpaque(false);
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

    public JPasswordField getContraseña() {
        return contraseña;
    }

    public void setContraseña(JPasswordField contraseña) {
        this.contraseña = contraseña;
    }

    public JTextField getCorreo() {
        return correo;
    }

    public void setCorreo(JTextField correo) {
        this.correo = correo;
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
        textField.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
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

    public void redondearcontra(JPasswordField passwordField, int radio) {
        passwordField.setOpaque(false);
        passwordField.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));

        passwordField.setUI(new javax.swing.plaf.basic.BasicPasswordFieldUI() {
            @Override
            protected void paintSafely(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(passwordField.getBackground());
                g2.fillRoundRect(0, 0, passwordField.getWidth(), passwordField.getHeight(), radio, radio);
                g2.drawRoundRect(0, 0, passwordField.getWidth() - 1, passwordField.getHeight() - 1, radio, radio);

                g2.dispose();

                super.paintSafely(g);
            }
        });
    }

    private void repintar(JPanel panel) {
    panel.setSize(1280, 600);
    panel.setLocation(0, 0);

    content2.removeAll();

    content2.setLayout(new BorderLayout());
    content2.add(panel, BorderLayout.CENTER);

    content2.revalidate();
    content2.repaint();

    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        content2 = new javax.swing.JPanel();
        panellogin = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        correo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        continuar = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        contraseña = new javax.swing.JPasswordField();
        mostrar = new javax.swing.JRadioButton();
        jLabel1 = new javax.swing.JLabel();
        sonrisa = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        back = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        content2.setBackground(new java.awt.Color(255, 255, 255));
        content2.setForeground(new java.awt.Color(255, 255, 255));
        content2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panellogin.setBackground(new java.awt.Color(204, 204, 204));

        jLabel3.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Iniciar sesión o crear cuenta");

        correo.setBackground(new java.awt.Color(255, 255, 255));
        correo.setForeground(new java.awt.Color(0, 0, 0));
        correo.setBorder(null);

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Ingresa el correo electronico");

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

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));
        jLabel6.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Ingresa la contraseña");

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));
        jLabel7.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Al continuar, aceptas las Condiciones de uso y el Aviso de privacidad de TradeUp.");

        contraseña.setBackground(new java.awt.Color(255, 255, 255));
        contraseña.setForeground(new java.awt.Color(0, 0, 0));
        contraseña.setBorder(null);

        mostrar.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        mostrar.setForeground(new java.awt.Color(0, 0, 0));
        mostrar.setText("Mostrar contraseña");
        mostrar.setBorder(null);
        mostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mostrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelloginLayout = new javax.swing.GroupLayout(panellogin);
        panellogin.setLayout(panelloginLayout);
        panelloginLayout.setHorizontalGroup(
            panelloginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelloginLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(191, 191, 191))
            .addGroup(panelloginLayout.createSequentialGroup()
                .addGroup(panelloginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelloginLayout.createSequentialGroup()
                        .addGap(224, 224, 224)
                        .addComponent(continuar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelloginLayout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 465, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelloginLayout.createSequentialGroup()
                        .addGap(161, 161, 161)
                        .addGroup(panelloginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(correo)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(contraseña, javax.swing.GroupLayout.DEFAULT_SIZE, 289, Short.MAX_VALUE)))
                    .addGroup(panelloginLayout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(mostrar)))
                .addContainerGap(55, Short.MAX_VALUE))
        );
        panelloginLayout.setVerticalGroup(
            panelloginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelloginLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel3)
                .addGap(25, 25, 25)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(correo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contraseña, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mostrar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(continuar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        content2.add(panellogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 80, 610, 270));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("TradeUp");
        content2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 10, -1, -1));
        content2.add(sonrisa, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 30, 130, 60));

        jLabel2.setBackground(new java.awt.Color(0, 0, 0));
        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText(".com.mx");
        content2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(671, 30, -1, -1));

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

        content2.add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 520, 150, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(content2, javax.swing.GroupLayout.PREFERRED_SIZE, 1280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(content2, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        Dashboard padre = (Dashboard) SwingUtilities.getWindowAncestor(this);
        padre.mostrarPrincipal();
        Principal panel = new Principal();
        repintar(panel);
    }//GEN-LAST:event_backMouseClicked

    private void continuarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_continuarMouseClicked

        String correo2 = correo.getText();
        String contra = contraseña.getText();
        boolean encontrado = false;

        if (correo.getText().isEmpty() || contraseña.getText().isEmpty()) {
            Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
            JOptionPane.showMessageDialog(
                    null,
                    "Complete todos los campos",
                    "Advertencia",
                    JOptionPane.PLAIN_MESSAGE,
                    iconmsg1
            );
            return; 
        }
        if (!correo2.contains("@") || !correo2.contains(".")) {
            correo.setText("");
            contraseña.setText("");
            Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
            JOptionPane.showMessageDialog(
                    null,
                    "¡Correo inválido!",
                    "Advertencia",
                    JOptionPane.PLAIN_MESSAGE,
                    iconmsg1
            );
            return; 
        }
        
        for (Administrador admin : Administrador.getAdministradores()) {
            if (admin.getCorreo().equals(correo2)) {
                if (admin.getContraseña().equals(contra)) {
                    useractual = admin;
                    Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Inicio de sesión exitoso administrador",
                            "Éxito",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg1
                    );
                    encontrado = true;
                    Dashboard.setSesion(true);
                } else {
                    Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/error.png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Contraseña incorrecta",
                            "Error",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg1
                    );
                    encontrado = true;
                }
                break;
            }
        }

        if (!encontrado) {
            for (Usuario user : Usuario.getUsuarios()) {
                if (user.getCorreo().equals(correo2)) {
                    if (user.getContraseña().equals(contra)) {
                        useractual = user;
                        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Inicio de sesión exitoso",
                                "Éxito",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg1
                        );
                        encontrado = true;
                        Dashboard.setSesion(true);
                    } else {
                        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/error.png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Contraseña incorrecta",
                                "Error",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg1
                        );
                        encontrado = true; 
                    }
                    break; 
                }
            }
        }

        if (!encontrado) {
            String correo1 = correo.getText();
            String contraseña1 = contraseña.getText();
            Signup panel2 = new Signup(correo1, contraseña1);
            java.awt.Window window = SwingUtilities.getWindowAncestor(this);
            if (window instanceof Interfaz.Dashboard) {
                Interfaz.Dashboard dash = (Interfaz.Dashboard) window;
                dash.repintar(panel2);
            }
            Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
            JOptionPane.showMessageDialog(
                    null,
                    "Completa tu registro",
                    "Advertencia",
                    JOptionPane.PLAIN_MESSAGE,
                    iconmsg1
            );
        } else {
            java.awt.Window window = SwingUtilities.getWindowAncestor(this);
            if (window instanceof Interfaz.Dashboard) {
                Interfaz.Dashboard dash = (Interfaz.Dashboard) window;
                dash.actualizarPanelSesion();
                dash.actualizarComponentesPorUsuario();
            }
        }
    }//GEN-LAST:event_continuarMouseClicked

    private void mostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mostrarActionPerformed
        if (mostrar.isSelected()) {
            contraseña.setEchoChar((char) 0);
        } else {
            contraseña.setEchoChar('*'); 
        }
    }//GEN-LAST:event_mostrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel back;
    private javax.swing.JPanel content2;
    private javax.swing.JPanel continuar;
    private javax.swing.JPasswordField contraseña;
    private javax.swing.JTextField correo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JRadioButton mostrar;
    private javax.swing.JPanel panellogin;
    private javax.swing.JLabel sonrisa;
    // End of variables declaration//GEN-END:variables
}
