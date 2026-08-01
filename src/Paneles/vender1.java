package Paneles;
import Interfaz.*;
import Servicios.*;
import Clases.*;
import Interfaz.Dashboard;
import Servicios.Belleza;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
public class vender1 extends javax.swing.JPanel {
    //paneles
    private Pbelleza panel1 = new Pbelleza();
    private Pdeportes panel2 = new Pdeportes();
    private Peducativo panel3 = new Peducativo();
    private Pentre panel4 = new Pentre();
    private Peventos panel5 = new Peventos();
    private Pmyr panel6 = new Pmyr();
    private Pprodu panel7 = new Pprodu();
    private Psalud panel8 = new Psalud();
    private String ruta2;
    private String ruta3;
    private boolean modificar=false;
    private Servicios servicioactual = null;
    private int fila;
    private int indiceg;
    
    public vender1() {
        initComponents();
        redondearLabel(jLabel1, 20);
        redondearPanel(back, 50);
        redondearPanel(publicar, 50);
        redondearPanel(basic, 20);
        redondearPanel(add, 20);
        redondearPanel(spec, 20);
        redondearPanel(delete, 30);
        delete.setVisible(false);
        
        name.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        name.setOpaque(false);
        name.setBackground(new Color(0, 0, 0, 0));

        desc.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        desc.setOpaque(false);
        desc.setBackground(new Color(0, 0, 0, 0));
        
        precio.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        precio.setOpaque(false);
        precio.setBackground(new Color(0, 0, 0, 0));
        
        number.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        number.setOpaque(false);
        number.setBackground(new Color(0, 0, 0, 0));
        
        calle.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        calle.setOpaque(false);
        calle.setBackground(new Color(0, 0, 0, 0));
        
        municipio.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        municipio.setOpaque(false);
        municipio.setBackground(new Color(0, 0, 0, 0));
        
        cpp.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        cpp.setOpaque(false);
        cpp.setBackground(new Color(0, 0, 0, 0));
        
        estado.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        estado.setOpaque(false);
        estado.setBackground(new Color(0, 0, 0, 0));
        
        coord.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        coord.setOpaque(false);
        coord.setBackground(new Color(0, 0, 0, 0));
        
        reco.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        reco.setOpaque(false);
        reco.setBackground(new Color(0, 0, 0, 0));
        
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
        
        publicar.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            publicar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            publicar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        publicar.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(255,153,0); 
            Color colorHover = new Color(255, 187, 0); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                publicar.setBackground(colorHover);
                publicar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                publicar.setBackground(colorNormal);
                publicar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        }); 
        
        subir.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            subir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            subir.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        delete.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            delete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            delete.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        delete.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(153,153,153); 
            Color colorHover = new Color(102, 102, 102); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                delete.setBackground(colorHover);
                delete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                delete.setBackground(colorNormal);
                delete.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        }); 
    }
    
    public void modificar(Servicios s, String ruta, int fila2) {
        indiceg=0;
        modificar=true;
        servicioactual = s;
        ruta3 = ruta;
        ruta2 = ruta;
        fila = Servicios.generales.indexOf(servicioactual);
        ImageIcon icon = new ImageIcon(ruta);
        Image img = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        jLabel1.setIcon(new ImageIcon(img));
        jLabel1.setText("");
        redondearLabel2(jLabel1, 20);
        subir.setVisible(false);
        delete.setVisible(true);
        jLabel1.repaint();
        jLabel10.setText("Actualizar");
        
        name.setText(s.getNombreServicio());
        desc.setText(s.getDescripcion());
        precio.setText(String.valueOf(s.getPrecio()));
        calle.setText(s.getCalleServicio());
        number.setText(s.getNumeroServicio());
        municipio.setText(s.getCiudadServicio());
        estado.setText(s.getEstadoServicio());
        cpp.setText(s.getCpServicio());
        coord.setText(s.getCoordenadas());
        reco.setText(s.getRecomendaciones());
        
        categoria.setSelectedItem(s.getTipo());
        categoria.setVisible(false);
        servicio10.setText(s.getTipo());
        horario.setSelectedItem(s.getHorario());
        edad.setSelectedItem(s.getEdad());
        
        
        if (s instanceof Belleza) {
            panel1.info((Belleza) s);
            repintar(panel1);
        } else if (s instanceof Deportes) {
            panel2.info((Deportes) s);
            repintar(panel2);
        } else if (s instanceof Educativo) {
            panel3.info((Educativo) s);
            repintar(panel3);
        } else if (s instanceof Entretenimiento) {
            panel4.info((Entretenimiento) s);
            repintar(panel4);
        } else if (s instanceof Eventos) {
            panel5.info((Eventos) s);
            repintar(panel5);
        } else if (s instanceof MYR) {
            panel6.info((MYR) s);
            repintar(panel6);
        } else if (s instanceof Produccion) {
            panel7.info((Produccion) s);
            repintar(panel7);
        } else if (s instanceof Salud) {
            panel8.info((Salud) s);
            repintar(panel8);
        }
        
        indiceg= Servicios.generales.indexOf(s);
  
    }
    
    public void reset() {
        name.setText("");
        desc.setText("");
        precio.setText("");
        calle.setText("");
        number.setText("");
        municipio.setText("");
        estado.setText("");
        cpp.setText("");
        coord.setText("");
        reco.setText("");
        edad.setSelectedItem("Sin especificar");
        horario.setSelectedItem("Sin especificar");
        categoria.setSelectedItem("Seleccione una categoría");
        
        ruta2 = "";
        jLabel1.setIcon(null);
        jLabel1.setText("");
        jLabel1.setBackground(Color.WHITE);
        jLabel1.setOpaque(true); 
        jLabel1.repaint();
        jLabel1.revalidate();
        redondearLabel(jLabel1, 20);
        subir.setVisible(true);
        delete.setVisible(false);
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
    
    public void repintar(JPanel panel) {
        panel.setSize(358, 223);
        panel.setLocation(0, 0);
        content2.removeAll();
        content2.add(panel, BorderLayout.CENTER);
        content2.revalidate();
        content2.repaint();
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Contenido = new javax.swing.JPanel();
        jlabellll = new javax.swing.JLabel();
        back = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        publicar = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        basic = new javax.swing.JPanel();
        subir = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        delete = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        servicio = new javax.swing.JLabel();
        name = new javax.swing.JTextField();
        add = new javax.swing.JPanel();
        desc = new javax.swing.JTextField();
        servicio1 = new javax.swing.JLabel();
        servicio2 = new javax.swing.JLabel();
        precio = new javax.swing.JTextField();
        servicio3 = new javax.swing.JLabel();
        calle = new javax.swing.JTextField();
        servicio4 = new javax.swing.JLabel();
        number = new javax.swing.JTextField();
        servicio5 = new javax.swing.JLabel();
        municipio = new javax.swing.JTextField();
        servicio6 = new javax.swing.JLabel();
        estado = new javax.swing.JTextField();
        servicio7 = new javax.swing.JLabel();
        cpp = new javax.swing.JTextField();
        servicio8 = new javax.swing.JLabel();
        coord = new javax.swing.JTextField();
        spec = new javax.swing.JPanel();
        content2 = new javax.swing.JPanel();
        servicio9 = new javax.swing.JLabel();
        reco = new javax.swing.JTextField();
        servicio10 = new javax.swing.JLabel();
        servicio11 = new javax.swing.JLabel();
        edad = new javax.swing.JComboBox<>();
        horario = new javax.swing.JComboBox<>();
        jlabellll1 = new javax.swing.JLabel();
        servicio12 = new javax.swing.JLabel();
        categoria = new javax.swing.JComboBox<>();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Contenido.setBackground(new java.awt.Color(255, 255, 255));
        Contenido.setForeground(new java.awt.Color(255, 255, 255));
        Contenido.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jlabellll.setBackground(new java.awt.Color(0, 0, 0));
        jlabellll.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jlabellll.setForeground(new java.awt.Color(0, 0, 0));
        jlabellll.setText("Ofrecer un servicio");
        Contenido.add(jlabellll, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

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

        Contenido.add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 520, 150, 50));

        publicar.setBackground(new java.awt.Color(255, 153, 0));
        publicar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                publicarMouseClicked(evt);
            }
        });

        jLabel10.setBackground(new java.awt.Color(0, 0, 0));
        jLabel10.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Publicar");

        javax.swing.GroupLayout publicarLayout = new javax.swing.GroupLayout(publicar);
        publicar.setLayout(publicarLayout);
        publicarLayout.setHorizontalGroup(
            publicarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, publicarLayout.createSequentialGroup()
                .addContainerGap(52, Short.MAX_VALUE)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        publicarLayout.setVerticalGroup(
            publicarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, publicarLayout.createSequentialGroup()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        Contenido.add(publicar, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 520, 150, 50));

        basic.setBackground(new java.awt.Color(204, 204, 204));
        basic.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        subir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/subir.png"))); // NOI18N
        subir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                subirMouseClicked(evt);
            }
        });
        basic.add(subir, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, -1, -1));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        basic.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 22, 300, 300));

        delete.setBackground(new java.awt.Color(153, 153, 153));
        delete.setForeground(new java.awt.Color(153, 153, 153));
        delete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                deleteMouseClicked(evt);
            }
        });

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Eliminar");

        javax.swing.GroupLayout deleteLayout = new javax.swing.GroupLayout(delete);
        delete.setLayout(deleteLayout);
        deleteLayout.setHorizontalGroup(
            deleteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(deleteLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel11)
                .addContainerGap(28, Short.MAX_VALUE))
        );
        deleteLayout.setVerticalGroup(
            deleteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
        );

        basic.add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 334, -1, 30));

        servicio.setBackground(new java.awt.Color(0, 0, 0));
        servicio.setForeground(new java.awt.Color(0, 0, 0));
        servicio.setText("Servicio:");
        basic.add(servicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, 50, -1));

        name.setForeground(new java.awt.Color(0, 0, 0));
        basic.add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 390, 300, -1));

        Contenido.add(basic, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 370, 450));

        add.setBackground(new java.awt.Color(204, 204, 204));

        desc.setForeground(new java.awt.Color(0, 0, 0));
        desc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descActionPerformed(evt);
            }
        });

        servicio1.setBackground(new java.awt.Color(0, 0, 0));
        servicio1.setForeground(new java.awt.Color(0, 0, 0));
        servicio1.setText("Descripción:");

        servicio2.setBackground(new java.awt.Color(0, 0, 0));
        servicio2.setForeground(new java.awt.Color(0, 0, 0));
        servicio2.setText("Precio por hora:");

        precio.setForeground(new java.awt.Color(0, 0, 0));
        precio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                precioActionPerformed(evt);
            }
        });

        servicio3.setBackground(new java.awt.Color(0, 0, 0));
        servicio3.setForeground(new java.awt.Color(0, 0, 0));
        servicio3.setText("Calle:");

        calle.setForeground(new java.awt.Color(0, 0, 0));

        servicio4.setBackground(new java.awt.Color(0, 0, 0));
        servicio4.setForeground(new java.awt.Color(0, 0, 0));
        servicio4.setText("Número de casa:");

        number.setForeground(new java.awt.Color(0, 0, 0));

        servicio5.setBackground(new java.awt.Color(0, 0, 0));
        servicio5.setForeground(new java.awt.Color(0, 0, 0));
        servicio5.setText("Municipio:");

        municipio.setForeground(new java.awt.Color(0, 0, 0));

        servicio6.setBackground(new java.awt.Color(0, 0, 0));
        servicio6.setForeground(new java.awt.Color(0, 0, 0));
        servicio6.setText("Estado:");

        estado.setForeground(new java.awt.Color(0, 0, 0));

        servicio7.setBackground(new java.awt.Color(0, 0, 0));
        servicio7.setForeground(new java.awt.Color(0, 0, 0));
        servicio7.setText("Código postal:");

        cpp.setForeground(new java.awt.Color(0, 0, 0));

        servicio8.setBackground(new java.awt.Color(0, 0, 0));
        servicio8.setForeground(new java.awt.Color(0, 0, 0));
        servicio8.setText("Coordenadas:");

        coord.setForeground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout addLayout = new javax.swing.GroupLayout(add);
        add.setLayout(addLayout);
        addLayout.setHorizontalGroup(
            addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(coord)
                    .addComponent(servicio8, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(servicio7, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(estado)
                    .addComponent(servicio6, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(number)
                    .addComponent(servicio5, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(servicio4, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(servicio3, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(servicio1, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(servicio2, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(precio)
                    .addComponent(calle)
                    .addComponent(municipio)
                    .addComponent(cpp, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                    .addComponent(desc))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        addLayout.setVerticalGroup(
            addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(servicio1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(desc, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(precio, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(calle, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(number, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(municipio, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(estado, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cpp, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(coord, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        Contenido.add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 50, 370, 450));

        spec.setBackground(new java.awt.Color(204, 204, 204));

        content2.setBackground(new java.awt.Color(204, 204, 204));
        content2.setForeground(new java.awt.Color(255, 255, 255));
        content2.setLayout(new java.awt.BorderLayout());

        servicio9.setBackground(new java.awt.Color(0, 0, 0));
        servicio9.setForeground(new java.awt.Color(0, 0, 0));
        servicio9.setText("Recomendaciones:");

        reco.setForeground(new java.awt.Color(0, 0, 0));
        reco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                recoActionPerformed(evt);
            }
        });

        servicio10.setBackground(new java.awt.Color(0, 0, 0));
        servicio10.setForeground(new java.awt.Color(0, 0, 0));
        servicio10.setText("Categoría");

        servicio11.setBackground(new java.awt.Color(0, 0, 0));
        servicio11.setForeground(new java.awt.Color(0, 0, 0));
        servicio11.setText("Horario recomendado");

        edad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sin especificar", "1-10", "11-20", "21-30", "31-40", "41-50", "51-60", "61-70", "71-80", "81-90", "91-100", "+100" }));

        horario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sin especificar", "Mañana", "Mediodía", "Tarde", "Noche" }));

        jlabellll1.setBackground(new java.awt.Color(0, 0, 0));
        jlabellll1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jlabellll1.setForeground(new java.awt.Color(0, 0, 0));
        jlabellll1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlabellll1.setText("Información adicional");

        servicio12.setBackground(new java.awt.Color(0, 0, 0));
        servicio12.setForeground(new java.awt.Color(0, 0, 0));
        servicio12.setText("Edad recomendada");

        categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione una categoría", "Belleza", "Deportes", "Educación", "Entretenimiento", "Eventos", "Mantenimiento y reparación", "Producción", "Salud y bienestar" }));
        categoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout specLayout = new javax.swing.GroupLayout(spec);
        spec.setLayout(specLayout);
        specLayout.setHorizontalGroup(
            specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(specLayout.createSequentialGroup()
                .addGroup(specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(specLayout.createSequentialGroup()
                        .addGroup(specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(specLayout.createSequentialGroup()
                                .addGap(34, 34, 34)
                                .addGroup(specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(servicio9)
                                    .addGroup(specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(reco, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(specLayout.createSequentialGroup()
                                            .addComponent(servicio12)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(servicio11))
                                        .addComponent(edad, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(specLayout.createSequentialGroup()
                                .addGap(78, 78, 78)
                                .addGroup(specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(specLayout.createSequentialGroup()
                                        .addGap(72, 72, 72)
                                        .addComponent(servicio10))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, specLayout.createSequentialGroup()
                                        .addComponent(jlabellll1)
                                        .addGap(12, 12, 12))
                                    .addComponent(categoria, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, specLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(horario, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 30, Short.MAX_VALUE))
                    .addGroup(specLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(content2, javax.swing.GroupLayout.DEFAULT_SIZE, 358, Short.MAX_VALUE)))
                .addContainerGap())
        );
        specLayout.setVerticalGroup(
            specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(specLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(servicio9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(reco, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(servicio11)
                    .addComponent(servicio12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(specLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(edad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(horario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jlabellll1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(servicio10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(categoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(content2, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        Contenido.add(spec, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 50, 370, 450));

        add(Contenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 600));
    }// </editor-fold>//GEN-END:initComponents

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        Dashboard padre = (Dashboard) SwingUtilities.getWindowAncestor(this);
        padre.mostrarPrincipal();
        Principal panel = new Principal();
        repintar(panel);
    }//GEN-LAST:event_backMouseClicked

    private void subirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_subirMouseClicked
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Selecciona una imagen");
        fc.setFileFilter(new FileNameExtensionFilter("Imágenes", "jpg", "jpeg", "png", "gif"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String ruta = fc.getSelectedFile().getAbsolutePath();
            ruta2 = fc.getSelectedFile().getAbsolutePath();
            ImageIcon icon = new ImageIcon(ruta);
            Image img = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            jLabel1.setIcon(new ImageIcon(img));
            subir.setVisible(false);
            delete.setVisible(true);
            jLabel1.setText("");
            redondearLabel2(jLabel1, 20);
            jLabel1.repaint();
        }
    }//GEN-LAST:event_subirMouseClicked

    private void deleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deleteMouseClicked
        ruta2 = "";
        jLabel1.setIcon(null);
        jLabel1.setText("");
        jLabel1.setBackground(Color.WHITE);
        jLabel1.setOpaque(true); 
        jLabel1.repaint();
        jLabel1.revalidate();
        redondearLabel(jLabel1, 20);
        subir.setVisible(true);
        delete.setVisible(false);
    }//GEN-LAST:event_deleteMouseClicked

    private void precioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_precioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_precioActionPerformed

    private void descActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_descActionPerformed

    private void recoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_recoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_recoActionPerformed

    private void categoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriaActionPerformed
        if (categoria.getSelectedItem().toString().equals("Belleza")) {
            repintar(panel1);
        } else if (categoria.getSelectedItem().toString().equals("Deportes")) {
            repintar(panel2);
        } else if (categoria.getSelectedItem().toString().equals("Educación")) {
            repintar(panel3);
        } else if (categoria.getSelectedItem().toString().equals("Entretenimiento")) {
            repintar(panel4);
        } else if (categoria.getSelectedItem().toString().equals("Eventos")) {
            repintar(panel5);
        } else if (categoria.getSelectedItem().toString().equals("Mantenimiento y reparación")) {
            repintar(panel6);
        } else if (categoria.getSelectedItem().toString().equals("Producción")) {
            repintar(panel7);
        } else if (categoria.getSelectedItem().toString().equals("Salud y bienestar")) {
            repintar(panel8);
        } else if (categoria.getSelectedItem().toString().equals("Seleccione una categoría")) {
            content2.removeAll();
            content2.revalidate();
            content2.repaint();
        }
    }//GEN-LAST:event_categoriaActionPerformed

    private void publicarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_publicarMouseClicked
        //Publicar el servicio
        
        if (Dashboard.isSesion()==false) {
            Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
            JOptionPane.showMessageDialog(
                    null,
                    "Inicia sesión antes de publicar",
                    "Advertencia",
                    JOptionPane.PLAIN_MESSAGE,
                    iconmsg1
            );
            reset();
        } else {
            
            if (name.getText().isEmpty()||desc.getText().isEmpty()||precio.getText().isEmpty()||calle.getText().isEmpty()||number.getText().isEmpty()||
                municipio.getText().isEmpty()||estado.getText().isEmpty()||cpp.getText().isEmpty()||coord.getText().isEmpty()||reco.getText().isEmpty()) {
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
            
            String nombre = name.getText().toString();
            String descripcion = desc.getText().toString();
            double precio2 = Double.parseDouble(precio.getText());
            String calle2 = calle.getText().toString();
            String numero = number.getText().toString();
            String municipio2 = municipio.getText().toString();
            String estado2 = estado.getText().toString();
            String cp = cpp.getText().toString();
            String coordenadas = coord.getText().toString();
            String recomendaciones = reco.getText().toString();
            String edad2 = edad.getSelectedItem().toString();
            String horario2 = horario.getSelectedItem().toString();
            String categoria2 = categoria.getSelectedItem().toString();
            Usuario usuariop = Login.useractual;
            LocalDate fecha = LocalDate.now();
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String fecha2 = fecha.format(formato);
            switch(categoria2) {
                case "Seleccione una categoría":
                    Icon iconmsg1 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Complete todos los campos",
                            "Advertencia",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg1
                    );
                    break;
                case "Belleza":
                    panel1.getinfo();
                    String tipo = Pbelleza.getTipobelleza();
                    String material = Pbelleza.getMaterialbelleza();
                    String lugar = Pbelleza.getLocacionbe();
                    
                    if (ruta2.isEmpty()) {
                        Icon iconmsg3 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Complete todos los campos",
                                "Advertencia",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg3
                        );
                        return;
                    }
                    
                    
                    
                    if (servicioactual == null) {
                        Belleza servicio = new Belleza(tipo, material, lugar, nombre, descripcion, precio2, categoria2,
                                calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones,
                                horario2, edad2, usuariop);
                        Belleza.aggBelleza(servicio);
                        Servicios.generales.add(servicio);
                        Belleza.aggimagenBelleza(ruta2);
                    } else if (servicioactual instanceof Belleza) {
                        panel1.info((Belleza) servicioactual); 
                        
                        Belleza actual = (Belleza) servicioactual;
                        
                        actual.modificacionBelleza(nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, tipo, material, lugar);
                        Belleza.getImagenes().get(fila);
                        
                        int indice = Belleza.getBellezas().indexOf(actual);
                        Login.useractual.imgpub.set(indice, ruta2);
                        Belleza.imagenes.set(indice, ruta2);
                        Servicios.imagenes.set(indiceg, ruta2);
                    }
                    
                    
                    reset();
                    Icon iconmsg2 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(null, "Servicio publicado", "Éxito", JOptionPane.PLAIN_MESSAGE, iconmsg2);
                    
                    
                    break;
                case "Deportes":
                    panel2.getinfo();
                    String tipo2 = Pdeportes.getTipo();
                    String material2 = Pdeportes.getMaterial();
                    String locacion2 = Pdeportes.getLocacion();
                    String nivel2 = Pdeportes.getNivel();
                    
                    if (ruta2.isEmpty()) {
                        Icon iconmsg3 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Complete todos los campos",
                                "Advertencia",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg3
                        );
                        return;
                    }
                    
                    
                     
                    if (servicioactual == null) {
                        Deportes servicio = new Deportes(tipo2, material2, nivel2, locacion2, nombre, descripcion, precio2, categoria2,
                                calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones,
                                horario2, edad2, usuariop);
                        
                        
                        Deportes.aggDeportes(servicio);
                        Servicios.generales.add(servicio);
                        Deportes.imagenes.add(ruta2);

                        
                    } else if (servicioactual instanceof Deportes) {
                        panel2.info((Deportes) servicioactual);
                        Deportes actual = (Deportes) servicioactual;
                        actual.modificacionDeportes(nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, tipo2, material2, locacion2, nivel2);
                        Deportes.getImagenes().get(fila);
                        
                        
                        int indice = Deportes.getDeportes().indexOf(actual);
                        Login.useractual.imgpub.set(fila, ruta2);
                        Login.useractual.imgpub.set(indice, ruta2);
                        Servicios.imagenes.set(indiceg, ruta2);
                    }
                    
                    reset();
                    
                    Icon iconmsg3 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Servicio publicado",
                            "Éxito",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg3
                    );
                    break;
                case "Educación":
                    panel3.getinfo();
                    String asignatura = Peducativo.getAsigntura();
                    String materiale = Peducativo.getMaterial32();
                    String modalidad = Peducativo.getModeladiad2();
                    String nivela = Peducativo.getNivela();
                    String nivele = Peducativo.getNiveld();
                    
                    if (ruta2.isEmpty()) {
                        Icon iconmsg4 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Complete todos los campos",
                                "Advertencia",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg4
                        );
                        return;
                    }
                    
                    
                    if (servicioactual == null) {
                        Educativo servicio3 = new Educativo(asignatura, nivele, modalidad, materiale, nivela, nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, usuariop);
                        Educativo.aggEducativos(servicio3);
                        Servicios.generales.add(servicio3);
                        Educativo.imagenes.add(ruta2);
                    } else if (servicioactual instanceof Educativo) {
                        panel3.info((Educativo) servicioactual); 
                        Educativo actual = (Educativo) servicioactual;
                        actual.modificacionEducativo(nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, asignatura, nivele, modalidad, materiale, nivela);
                        Educativo.getImagenes().get(fila);
                        
                        int indice = Educativo.getEducativos().indexOf(actual);
                        Login.useractual.imgpub.set(indice, ruta2);
                        Educativo.imagenes.set(indice, ruta2);
                        Servicios.imagenes.set(indiceg, ruta2);
                    }
                    
                    reset();
                    
                    Icon iconmsg5 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Servicio publicado",
                            "Éxito",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg5
                    );
                    break;
                case "Entretenimiento":
                    panel4.getinfo();
                    String tiposhow = Pentre.getShoww();
                    String reque = Pentre.getRequi();
                    String materialen = Pentre.getMaterial();
                    
                    if (ruta2.isEmpty()) {
                        Icon iconmsg4 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Complete todos los campos",
                                "Advertencia",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg4
                        );
                        return;
                    }
                    
                    
                    panel4.info((Entretenimiento) servicioactual); 
                    if (servicioactual == null) {
                        Entretenimiento servicio4 = new Entretenimiento(tiposhow, reque, materialen, nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, usuariop);
                        Entretenimiento.aggShows(servicio4);
                        Servicios.generales.add(servicio4);
                        Entretenimiento.imagenes.add(ruta2);
                    } else if (servicioactual instanceof Entretenimiento) {
                        panel4.info((Entretenimiento) servicioactual); 
                        Entretenimiento actual = (Entretenimiento) servicioactual;
                        actual.modificacionShows(nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, tiposhow, reque, materialen);
                        Entretenimiento.getImagenes().get(fila);
                        
                        int indice = Entretenimiento.getShows().indexOf(actual);
                       
                        Login.useractual.imgpub.set(indice, ruta2);
                        Entretenimiento.imagenes.set(indice, ruta2);
                        Servicios.imagenes.set(indiceg, ruta2);
                    }
                    
                    reset();
                    
                    Icon iconmsg6 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Servicio publicado",
                            "Éxito",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg6
                    );
                    break;
                case "Eventos":
                    panel5.getinfo();
                    String paquete = Peventos.getMaterial();
                    String capacity = Peventos.getCapacity();
                    String locacionev = Peventos.getLocacion();
                    String evento = Peventos.getEvento1();
                    
                    if (ruta2.isEmpty()) {
                        Icon iconmsg4 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Complete todos los campos",
                                "Advertencia",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg4
                        );
                        return;
                    }
                    
                    
                    if (servicioactual == null) {
                        Eventos servicio5 = new Eventos(evento, capacity, locacionev, paquete, nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, usuariop);
                        Eventos.aggEventos(servicio5);
                        Servicios.generales.add(servicio5);
                        Eventos.imagenes.add(ruta2);
                    } else if (servicioactual instanceof Eventos) {
                        panel5.info((Eventos) servicioactual);
                        Eventos actual = (Eventos) servicioactual;
                        actual.modificacionEventos(nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, evento, capacity, locacionev, paquete);
                        Eventos.getImagenes().get(fila);
                        
                        int indice = Eventos.getEventos().indexOf(actual);
                        Login.useractual.imgpub.set(indice, ruta2);
                        
                        Eventos.imagenes.set(indice, ruta2);
                        Servicios.imagenes.set(indiceg, ruta2);
                        
                    }
                    
                    reset();
                    
                    Icon iconmsg7 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Servicio publicado",
                            "Éxito",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg7
                    );
                    break;
                case "Mantenimiento y reparación":
                    panel6.getinfo();
                    String tipomyr = Pmyr.getTipo();
                    String materialmyr = Pmyr.getMaterial();
                    String garantia = Pmyr.getGara();
                    
                    if (ruta2.isEmpty()) {
                        Icon iconmsg4 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Complete todos los campos",
                                "Advertencia",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg4
                        );
                        return;
                    }
                                      
                    
                    if (servicioactual == null) {
                        MYR servicio6 = new MYR(tipomyr, garantia, materialmyr, nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, usuariop);
                        MYR.aggMyr(servicio6);
                        Servicios.generales.add(servicio6);
                        MYR.imagenes.add(ruta2);
                    } else if (servicioactual instanceof MYR) {
                        panel6.info((MYR) servicioactual);
                        MYR actual = (MYR) servicioactual;
                        actual.modificacionMYR(nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, tipomyr, garantia, materialmyr);
                        MYR.getImagenes().get(fila);
                        
                        int indice = MYR.getMyr().indexOf(actual);
                        Login.useractual.imgpub.set(indice, ruta2);
                        MYR.imagenes.set(indice, ruta2);
                        Servicios.imagenes.set(indiceg, ruta2);
                    }
                    
                    reset();
                    
                    
                    
                    Icon iconmsg8 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Servicio publicado",
                            "Éxito",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg8
                    );
                    break;
                case "Producción":
                    panel7.getinfo();
                    String ressq = Pprodu.getRequisitos();
                    String proyecto = Pprodu.getProyect();
                    String copy = Pprodu.getCopy2();
                    String comercial = Pprodu.getComercial2();
                    String formato2 = Pprodu.getFormat();
                    
                    if (ruta2.isEmpty()) {
                        Icon iconmsg4 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Complete todos los campos",
                                "Advertencia",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg4
                        );
                        return;
                    }
                    
                    
                    
                    if (servicioactual == null) {
                        Produccion servicio7 = new Produccion(proyecto, formato2, ressq, comercial, copy, nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, usuariop);
                        Produccion.aggProducciones(servicio7);
                        Servicios.generales.add(servicio7);
                        Produccion.imagenes.add(ruta2);
                    } else if (servicioactual instanceof Produccion) {
                        panel7.info((Produccion) servicioactual);
                        Produccion actual = (Produccion) servicioactual;
                        actual.modificacionProdu(nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, proyecto, formato2, ressq, comercial, copy);
                        Produccion.getImagenes().get(fila);
                        
                        int indice = Produccion.getProducciones().indexOf(actual);
                        Login.useractual.imgpub.set(indice, ruta2);
                        Produccion.imagenes.set(indice, ruta2);
                        Servicios.imagenes.set(indiceg, ruta2);
                    }
                    
                    reset();
                    
                    Icon iconmsg9 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Servicio publicado",
                            "Éxito",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg9
                    );
                    break;
                case "Salud y bienestar":
                    panel8.getinfo();
                    String requis = Psalud.getRequisitos();
                    String tiposalud = Psalud.getTipo();
                    String locacionsal = Psalud.getLocacion();
                    
                    if (ruta2.isEmpty()) {
                        Icon iconmsg4 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/advertencia (2).png");
                        JOptionPane.showMessageDialog(
                                null,
                                "Complete todos los campos",
                                "Advertencia",
                                JOptionPane.PLAIN_MESSAGE,
                                iconmsg4
                        );
                        return;
                    }
                    
                    
                    
                    if (servicioactual == null) {
                        Salud servicio8 = new Salud(tiposalud, requis, locacionsal, nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, usuariop);
                        Salud.aggSalud(servicio8);
                        Servicios.generales.add(servicio8);
                        Salud.imagenes.add(ruta2);
                    } else if (servicioactual instanceof Salud) {
                        panel8.info((Salud) servicioactual);
                        Salud actual = (Salud) servicioactual;
                        actual.modificacionSalud(nombre, descripcion, precio2, categoria2, calle2, municipio2, estado2, numero, cp, coordenadas, recomendaciones, horario2, edad2, tiposalud, requis, locacionsal);
                        Salud.getImagenes().get(fila);
                        
                        int indice = Salud.getSalud().indexOf(actual);
                        Login.useractual.imgpub.set(indice, ruta2);
                        Salud.imagenes.set(indice, ruta2);
                        Servicios.imagenes.set(indiceg, ruta2);
                    }
                    
                    reset();
                    
                    Icon iconmsg10 = new ImageIcon("/Users/santi/Desktop/TradeUp/src/Imagenes/signo-de-verificacion (1).png");
                    JOptionPane.showMessageDialog(
                            null,
                            "Servicio publicado",
                            "Éxito",
                            JOptionPane.PLAIN_MESSAGE,
                            iconmsg10
                    );
                    break;
            }
        }
    }//GEN-LAST:event_publicarMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenido;
    private javax.swing.JPanel add;
    private javax.swing.JPanel back;
    private javax.swing.JPanel basic;
    private javax.swing.JTextField calle;
    private javax.swing.JComboBox<String> categoria;
    private javax.swing.JPanel content2;
    private javax.swing.JTextField coord;
    private javax.swing.JTextField cpp;
    private javax.swing.JPanel delete;
    private javax.swing.JTextField desc;
    private javax.swing.JComboBox<String> edad;
    private javax.swing.JTextField estado;
    private javax.swing.JComboBox<String> horario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jlabellll;
    private javax.swing.JLabel jlabellll1;
    private javax.swing.JTextField municipio;
    private javax.swing.JTextField name;
    private javax.swing.JTextField number;
    private javax.swing.JTextField precio;
    private javax.swing.JPanel publicar;
    private javax.swing.JTextField reco;
    private javax.swing.JLabel servicio;
    private javax.swing.JLabel servicio1;
    private javax.swing.JLabel servicio10;
    private javax.swing.JLabel servicio11;
    private javax.swing.JLabel servicio12;
    private javax.swing.JLabel servicio2;
    private javax.swing.JLabel servicio3;
    private javax.swing.JLabel servicio4;
    private javax.swing.JLabel servicio5;
    private javax.swing.JLabel servicio6;
    private javax.swing.JLabel servicio7;
    private javax.swing.JLabel servicio8;
    private javax.swing.JLabel servicio9;
    private javax.swing.JPanel spec;
    private javax.swing.JLabel subir;
    // End of variables declaration//GEN-END:variables
}
