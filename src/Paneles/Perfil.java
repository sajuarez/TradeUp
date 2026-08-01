package Paneles;

import Clases.Usuario;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextPane;

public class Perfil extends javax.swing.JPanel {
    
    public Perfil() {
        initComponents();
        uno.setVisible(false);
        dos.setVisible(false);
        tres.setVisible(false);
        cuatro.setVisible(false);
        cinco.setVisible(false);
        seis.setVisible(false);
        siete.setVisible(false);
        ocho.setVisible(false);
        nueve.setVisible(false);
        diez.setVisible(false);
        
        if (Login.useractual != null) {
            Usuario u = (Usuario) Login.useractual;
            nombre2.setText(u.getNombre());
            app2.setText(u.getApp());
            apm2.setText(u.getApm());
            telefono2.setText(u.getTelefono());
            contra2.setText(u.getContraseña());
            calle2.setText(u.getCalle());
            numero2.setText(u.getNumero());
            ciudad2.setText(u.getCiudad());
            estado2.setText(u.getEstado());
            cp2.setText(u.getCp());
            
            nombre2.setEditable(false);
            app2.setEditable(false);
            apm2.setEditable(false);
            telefono2.setEditable(false);
            contra2.setEditable(false);
            calle2.setEditable(false);
            numero2.setEditable(false);
            ciudad2.setEditable(false);
            estado2.setEditable(false);
            cp2.setEditable(false);
        }
        
        redondearPanel(info, 20);
        redondearPanel(contraseña, 20);
        redondearPanel(nombre, 20);
        redondearPanel(app, 20);
        redondearPanel(apm, 20);
        redondearPanel(telefono, 20);
        redondearPanel(calle, 20);
        redondearPanel(numero, 20);
        redondearPanel(ciudad, 20);
        redondearPanel(estado, 20);
        redondearPanel(cp, 20);
        
        contra1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            contra1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            contra1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        nombre3.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            nombre3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            nombre3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        cinco.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            cinco.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            cinco.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        app1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            app1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            app1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        apm1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            apm1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            apm1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        telefono1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            telefono1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            telefono1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        calle1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            calle1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            calle1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        numero1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            numero1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            numero1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        ciudad1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            ciudad1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            ciudad1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        estado1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            estado1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            estado1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        cp1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            cp1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            cp1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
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

    public void redondearText(JTextPane textPane, int radio) {
        textPane.setOpaque(false);
        textPane.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10)); 

        textPane.setUI(new javax.swing.plaf.basic.BasicTextPaneUI() {
            @Override
            public void paintSafely(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(textPane.getBackground());
                g2.fillRoundRect(0, 0, textPane.getWidth(), textPane.getHeight(), radio, radio);
                g2.dispose();
                super.paintSafely(g);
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

        jLabel7 = new javax.swing.JLabel();
        info = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        contraseña = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        contra2 = new javax.swing.JPasswordField();
        nombre = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        nombre2 = new javax.swing.JTextPane();
        app = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane11 = new javax.swing.JScrollPane();
        app2 = new javax.swing.JTextPane();
        apm = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        apm2 = new javax.swing.JTextPane();
        telefono = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane13 = new javax.swing.JScrollPane();
        telefono2 = new javax.swing.JTextPane();
        estado = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane9 = new javax.swing.JScrollPane();
        estado2 = new javax.swing.JTextPane();
        cp = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane18 = new javax.swing.JScrollPane();
        cp2 = new javax.swing.JTextPane();
        calle = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane15 = new javax.swing.JScrollPane();
        calle2 = new javax.swing.JTextPane();
        numero = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane16 = new javax.swing.JScrollPane();
        numero2 = new javax.swing.JTextPane();
        ciudad = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane17 = new javax.swing.JScrollPane();
        ciudad2 = new javax.swing.JTextPane();
        jLabel2 = new javax.swing.JLabel();
        cp1 = new javax.swing.JLabel();
        contra1 = new javax.swing.JLabel();
        cinco = new javax.swing.JLabel();
        app1 = new javax.swing.JLabel();
        apm1 = new javax.swing.JLabel();
        telefono1 = new javax.swing.JLabel();
        calle1 = new javax.swing.JLabel();
        numero1 = new javax.swing.JLabel();
        ciudad1 = new javax.swing.JLabel();
        estado1 = new javax.swing.JLabel();
        nombre3 = new javax.swing.JLabel();
        diez = new javax.swing.JLabel();
        dos = new javax.swing.JLabel();
        tres = new javax.swing.JLabel();
        cuatro = new javax.swing.JLabel();
        uno = new javax.swing.JLabel();
        seis = new javax.swing.JLabel();
        siete = new javax.swing.JLabel();
        ocho = new javax.swing.JLabel();
        nueve = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));
        jLabel7.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Mi perfil");
        add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        info.setBackground(new java.awt.Color(204, 204, 204));
        info.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Dirección");
        info.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 20, -1, -1));

        contraseña.setBackground(new java.awt.Color(255, 255, 255));
        contraseña.setForeground(new java.awt.Color(255, 255, 255));

        jLabel8.setBackground(new java.awt.Color(0, 0, 0));
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Contraseña");

        contra2.setBackground(new java.awt.Color(255, 255, 255));
        contra2.setForeground(new java.awt.Color(0, 0, 0));
        contra2.setBorder(null);
        contra2.setSelectionColor(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout contraseñaLayout = new javax.swing.GroupLayout(contraseña);
        contraseña.setLayout(contraseñaLayout);
        contraseñaLayout.setHorizontalGroup(
            contraseñaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contraseñaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(contraseñaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(contraseñaLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(0, 172, Short.MAX_VALUE))
                    .addComponent(contra2))
                .addContainerGap())
        );
        contraseñaLayout.setVerticalGroup(
            contraseñaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contraseñaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contra2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        info.add(contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 340, 250, 55));

        nombre.setBackground(new java.awt.Color(255, 255, 255));
        nombre.setForeground(new java.awt.Color(255, 255, 255));

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Nombre");

        jScrollPane1.setBorder(null);

        nombre2.setBorder(null);
        nombre2.setBounds(new java.awt.Rectangle(0, 0, 0, 0));
        nombre2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        nombre2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane1.setViewportView(nombre2);

        javax.swing.GroupLayout nombreLayout = new javax.swing.GroupLayout(nombre);
        nombre.setLayout(nombreLayout);
        nombreLayout.setHorizontalGroup(
            nombreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nombreLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(nombreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(nombreLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(0, 192, Short.MAX_VALUE)))
                .addContainerGap())
        );
        nombreLayout.setVerticalGroup(
            nombreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nombreLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        info.add(nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 60, 250, 55));

        app.setBackground(new java.awt.Color(255, 255, 255));
        app.setForeground(new java.awt.Color(255, 255, 255));

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Apellido paterno");

        jScrollPane11.setBorder(null);

        app2.setBorder(null);
        app2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        app2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane11.setViewportView(app2);

        javax.swing.GroupLayout appLayout = new javax.swing.GroupLayout(app);
        app.setLayout(appLayout);
        appLayout.setHorizontalGroup(
            appLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(appLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(appLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(appLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(0, 143, Short.MAX_VALUE))
                    .addComponent(jScrollPane11))
                .addContainerGap())
        );
        appLayout.setVerticalGroup(
            appLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(appLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        info.add(app, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 130, 250, 55));

        apm.setBackground(new java.awt.Color(255, 255, 255));
        apm.setForeground(new java.awt.Color(255, 255, 255));

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Apellido materno");

        jScrollPane12.setBorder(null);

        apm2.setBorder(null);
        apm2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        apm2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane12.setViewportView(apm2);

        javax.swing.GroupLayout apmLayout = new javax.swing.GroupLayout(apm);
        apm.setLayout(apmLayout);
        apmLayout.setHorizontalGroup(
            apmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(apmLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(apmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(apmLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(0, 140, Short.MAX_VALUE))
                    .addComponent(jScrollPane12))
                .addContainerGap())
        );
        apmLayout.setVerticalGroup(
            apmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(apmLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        info.add(apm, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 200, 250, 55));

        telefono.setBackground(new java.awt.Color(255, 255, 255));
        telefono.setForeground(new java.awt.Color(255, 255, 255));

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Telefono");

        jScrollPane13.setBorder(null);

        telefono2.setBorder(null);
        telefono2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        telefono2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane13.setViewportView(telefono2);

        javax.swing.GroupLayout telefonoLayout = new javax.swing.GroupLayout(telefono);
        telefono.setLayout(telefonoLayout);
        telefonoLayout.setHorizontalGroup(
            telefonoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(telefonoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(telefonoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(telefonoLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(0, 188, Short.MAX_VALUE))
                    .addComponent(jScrollPane13, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        telefonoLayout.setVerticalGroup(
            telefonoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(telefonoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 9, Short.MAX_VALUE))
        );

        info.add(telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 270, -1, 55));

        estado.setBackground(new java.awt.Color(255, 255, 255));
        estado.setForeground(new java.awt.Color(255, 255, 255));

        jLabel12.setBackground(new java.awt.Color(0, 0, 0));
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Estado");

        jScrollPane9.setBorder(null);

        estado2.setBorder(null);
        estado2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        estado2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane9.setViewportView(estado2);

        javax.swing.GroupLayout estadoLayout = new javax.swing.GroupLayout(estado);
        estado.setLayout(estadoLayout);
        estadoLayout.setHorizontalGroup(
            estadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(estadoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(estadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
                    .addGroup(estadoLayout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        estadoLayout.setVerticalGroup(
            estadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(estadoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 9, Short.MAX_VALUE))
        );

        info.add(estado, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 270, 250, 55));

        cp.setBackground(new java.awt.Color(255, 255, 255));
        cp.setForeground(new java.awt.Color(255, 255, 255));

        jLabel13.setBackground(new java.awt.Color(0, 0, 0));
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Código postal");

        jScrollPane18.setBorder(null);

        cp2.setBorder(null);
        cp2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        cp2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane18.setViewportView(cp2);

        javax.swing.GroupLayout cpLayout = new javax.swing.GroupLayout(cp);
        cp.setLayout(cpLayout);
        cpLayout.setHorizontalGroup(
            cpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cpLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(cpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(cpLayout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addGap(0, 157, Short.MAX_VALUE))
                    .addComponent(jScrollPane18))
                .addContainerGap())
        );
        cpLayout.setVerticalGroup(
            cpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cpLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 9, Short.MAX_VALUE))
        );

        info.add(cp, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 340, 250, 55));

        calle.setBackground(new java.awt.Color(255, 255, 255));
        calle.setForeground(new java.awt.Color(255, 255, 255));

        jLabel9.setBackground(new java.awt.Color(0, 0, 0));
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Calle");

        jScrollPane15.setBorder(null);

        calle2.setBorder(null);
        calle2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        calle2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane15.setViewportView(calle2);

        javax.swing.GroupLayout calleLayout = new javax.swing.GroupLayout(calle);
        calle.setLayout(calleLayout);
        calleLayout.setHorizontalGroup(
            calleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(calleLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(calleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(calleLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(0, 209, Short.MAX_VALUE))
                    .addComponent(jScrollPane15))
                .addContainerGap())
        );
        calleLayout.setVerticalGroup(
            calleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(calleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 9, Short.MAX_VALUE))
        );

        info.add(calle, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 60, 250, 55));

        numero.setBackground(new java.awt.Color(255, 255, 255));
        numero.setForeground(new java.awt.Color(255, 255, 255));

        jLabel10.setBackground(new java.awt.Color(0, 0, 0));
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Número");

        jScrollPane16.setBorder(null);

        numero2.setBorder(null);
        numero2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        numero2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane16.setViewportView(numero2);

        javax.swing.GroupLayout numeroLayout = new javax.swing.GroupLayout(numero);
        numero.setLayout(numeroLayout);
        numeroLayout.setHorizontalGroup(
            numeroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(numeroLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(numeroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(numeroLayout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addGap(0, 193, Short.MAX_VALUE))
                    .addComponent(jScrollPane16))
                .addContainerGap())
        );
        numeroLayout.setVerticalGroup(
            numeroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(numeroLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 9, Short.MAX_VALUE))
        );

        info.add(numero, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 130, 250, 55));

        ciudad.setBackground(new java.awt.Color(255, 255, 255));
        ciudad.setForeground(new java.awt.Color(255, 255, 255));

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Ciudad");

        jScrollPane17.setBorder(null);

        ciudad2.setBorder(null);
        ciudad2.setMargin(new java.awt.Insets(0, 0, 0, 0));
        ciudad2.setSelectionColor(new java.awt.Color(255, 255, 255));
        jScrollPane17.setViewportView(ciudad2);

        javax.swing.GroupLayout ciudadLayout = new javax.swing.GroupLayout(ciudad);
        ciudad.setLayout(ciudadLayout);
        ciudadLayout.setHorizontalGroup(
            ciudadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ciudadLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ciudadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ciudadLayout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(0, 196, Short.MAX_VALUE))
                    .addComponent(jScrollPane17))
                .addContainerGap())
        );
        ciudadLayout.setVerticalGroup(
            ciudadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ciudadLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 9, Short.MAX_VALUE))
        );

        info.add(ciudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 200, 250, 55));

        jLabel2.setBackground(new java.awt.Color(0, 0, 0));
        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Información y seguridad");
        info.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, -1, -1));

        cp1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        cp1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cp1MouseClicked(evt);
            }
        });
        info.add(cp1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 350, -1, -1));

        contra1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        contra1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                contra1MouseClicked(evt);
            }
        });
        info.add(contra1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 350, -1, -1));

        cinco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        cinco.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cincoMouseClicked(evt);
            }
        });
        info.add(cinco, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 350, -1, -1));

        app1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        app1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                app1MouseClicked(evt);
            }
        });
        info.add(app1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 140, -1, -1));

        apm1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        apm1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                apm1MouseClicked(evt);
            }
        });
        info.add(apm1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 210, -1, -1));

        telefono1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        telefono1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                telefono1MouseClicked(evt);
            }
        });
        info.add(telefono1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 280, -1, -1));

        calle1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        calle1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                calle1MouseClicked(evt);
            }
        });
        info.add(calle1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 70, -1, -1));

        numero1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        numero1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                numero1MouseClicked(evt);
            }
        });
        info.add(numero1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 140, -1, -1));

        ciudad1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        ciudad1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ciudad1MouseClicked(evt);
            }
        });
        info.add(ciudad1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 210, -1, -1));

        estado1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        estado1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                estado1MouseClicked(evt);
            }
        });
        info.add(estado1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 280, -1, -1));

        nombre3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/editar.png"))); // NOI18N
        nombre3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nombre3MouseClicked(evt);
            }
        });
        info.add(nombre3, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 70, -1, -1));

        diez.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        diez.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                diezMouseClicked(evt);
            }
        });
        info.add(diez, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 350, -1, -1));

        dos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        dos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dosMouseClicked(evt);
            }
        });
        info.add(dos, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, -1, -1));

        tres.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        tres.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tresMouseClicked(evt);
            }
        });
        info.add(tres, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 210, -1, -1));

        cuatro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        cuatro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cuatroMouseClicked(evt);
            }
        });
        info.add(cuatro, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        uno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        uno.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                unoMouseClicked(evt);
            }
        });
        info.add(uno, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 70, -1, -1));

        seis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        seis.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                seisMouseClicked(evt);
            }
        });
        info.add(seis, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 70, -1, -1));

        siete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        siete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sieteMouseClicked(evt);
            }
        });
        info.add(siete, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 140, -1, -1));

        ocho.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        ocho.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ochoMouseClicked(evt);
            }
        });
        info.add(ocho, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 210, -1, -1));

        nueve.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cheque.png"))); // NOI18N
        nueve.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nueveMouseClicked(evt);
            }
        });
        info.add(nueve, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 280, -1, -1));

        add(info, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 940, 430));
    }// </editor-fold>//GEN-END:initComponents

    private void cincoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cincoMouseClicked
        contra2.setEchoChar('*');
        Usuario u = (Usuario) Login.useractual;
        u.setContraseña(contra2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        cinco.setVisible(false);
        contra2.setEditable(false);
    }//GEN-LAST:event_cincoMouseClicked

    private void nombre3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nombre3MouseClicked
        nombre2.setEditable(true);
        uno.setVisible(true);
        uno.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            uno.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            uno.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_nombre3MouseClicked

    private void diezMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_diezMouseClicked
        // TODO add your handling code here:
        Usuario u = (Usuario) Login.useractual;
        u.setCp(cp2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        diez.setVisible(false);
        cp2.setEditable(false);
    }//GEN-LAST:event_diezMouseClicked

    private void dosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dosMouseClicked
        Usuario u = (Usuario) Login.useractual;
        u.setApp(app2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        dos.setVisible(false);
        app2.setEditable(false);
    }//GEN-LAST:event_dosMouseClicked

    private void tresMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tresMouseClicked
        Usuario u = (Usuario) Login.useractual;
        u.setApm(apm2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        tres.setVisible(false);
        apm2.setEditable(false);
    }//GEN-LAST:event_tresMouseClicked

    private void cuatroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cuatroMouseClicked
        Usuario u = (Usuario) Login.useractual;
        u.setTelefono(telefono2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        cuatro.setVisible(false);
        telefono2.setEditable(false);
    }//GEN-LAST:event_cuatroMouseClicked

    private void unoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_unoMouseClicked
        Usuario u = (Usuario) Login.useractual;
        u.setNombre(nombre2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        uno.setVisible(false);
        nombre2.setEditable(false);
    }//GEN-LAST:event_unoMouseClicked

    private void seisMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_seisMouseClicked
        Usuario u = (Usuario) Login.useractual;
        u.setCalle(calle2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        seis.setVisible(false);
        calle2.setEditable(false);
    }//GEN-LAST:event_seisMouseClicked

    private void sieteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sieteMouseClicked
        Usuario u = (Usuario) Login.useractual;
        u.setNumero(numero2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        siete.setVisible(false);
        numero2.setEditable(false);
    }//GEN-LAST:event_sieteMouseClicked

    private void ochoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ochoMouseClicked
        Usuario u = (Usuario) Login.useractual;
        u.setCiudad(ciudad2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        ocho.setVisible(false);
        ciudad2.setEditable(false);
    }//GEN-LAST:event_ochoMouseClicked

    private void nueveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nueveMouseClicked
        // TODO add your handling code here:
        Usuario u = (Usuario) Login.useractual;
        u.setEstado(estado2.getText());
        Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
        JOptionPane.showMessageDialog(
                null,
                "Información actualizada",
                "Éxito",
                JOptionPane.PLAIN_MESSAGE,
                iconmsg1
        );
        nueve.setVisible(false);
        estado2.setEditable(false);
    }//GEN-LAST:event_nueveMouseClicked

    private void app1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_app1MouseClicked
        app2.setEditable(true);
        dos.setVisible(true);
        dos.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            dos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            dos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_app1MouseClicked

    private void apm1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_apm1MouseClicked
        apm2.setEditable(true);
        tres.setVisible(true);
        tres.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            tres.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            tres.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_apm1MouseClicked

    private void telefono1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_telefono1MouseClicked
        telefono2.setEditable(true);
        cuatro.setVisible(true);
        cuatro.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            cuatro.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            cuatro.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_telefono1MouseClicked

    private void contra1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contra1MouseClicked

        contra2.setEditable(true);
        cinco.setVisible(true);
        
        contra2.setEchoChar((char) 0);
        
        cinco.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            cinco.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            cinco.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_contra1MouseClicked

    private void calle1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calle1MouseClicked
        calle2.setEditable(true);
        seis.setVisible(true);
        seis.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            seis.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            seis.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_calle1MouseClicked

    private void numero1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_numero1MouseClicked
        // TODO add your handling code here:
        numero2.setEditable(true);
        siete.setVisible(true);
        siete.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            siete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            siete.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_numero1MouseClicked

    private void ciudad1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ciudad1MouseClicked
        // TODO add your handling code here:
        ciudad2.setEditable(true);
        ocho.setVisible(true);
        ocho.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            ocho.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            ocho.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_ciudad1MouseClicked

    private void estado1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_estado1MouseClicked
        estado2.setEditable(true);
        nueve.setVisible(true);
        nueve.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            nueve.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            nueve.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_estado1MouseClicked

    private void cp1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cp1MouseClicked
        // TODO add your handling code here:
        cp2.setEditable(true);
        diez.setVisible(true);
        diez.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            diez.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            diez.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
    }//GEN-LAST:event_cp1MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel apm;
    private javax.swing.JLabel apm1;
    private javax.swing.JTextPane apm2;
    private javax.swing.JPanel app;
    private javax.swing.JLabel app1;
    private javax.swing.JTextPane app2;
    private javax.swing.JPanel calle;
    private javax.swing.JLabel calle1;
    private javax.swing.JTextPane calle2;
    private javax.swing.JLabel cinco;
    private javax.swing.JPanel ciudad;
    private javax.swing.JLabel ciudad1;
    private javax.swing.JTextPane ciudad2;
    private javax.swing.JLabel contra1;
    private javax.swing.JPasswordField contra2;
    private javax.swing.JPanel contraseña;
    private javax.swing.JPanel cp;
    private javax.swing.JLabel cp1;
    private javax.swing.JTextPane cp2;
    private javax.swing.JLabel cuatro;
    private javax.swing.JLabel diez;
    private javax.swing.JLabel dos;
    private javax.swing.JPanel estado;
    private javax.swing.JLabel estado1;
    private javax.swing.JTextPane estado2;
    private javax.swing.JPanel info;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JScrollPane jScrollPane16;
    private javax.swing.JScrollPane jScrollPane17;
    private javax.swing.JScrollPane jScrollPane18;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JPanel nombre;
    private javax.swing.JTextPane nombre2;
    private javax.swing.JLabel nombre3;
    private javax.swing.JLabel nueve;
    private javax.swing.JPanel numero;
    private javax.swing.JLabel numero1;
    private javax.swing.JTextPane numero2;
    private javax.swing.JLabel ocho;
    private javax.swing.JLabel seis;
    private javax.swing.JLabel siete;
    private javax.swing.JPanel telefono;
    private javax.swing.JLabel telefono1;
    private javax.swing.JTextPane telefono2;
    private javax.swing.JLabel tres;
    private javax.swing.JLabel uno;
    // End of variables declaration//GEN-END:variables
}
