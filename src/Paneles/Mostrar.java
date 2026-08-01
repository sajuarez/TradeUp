package Paneles;
import Clases.*;
import Clases.Servicios;
import Interfaz.Dashboard;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import Servicios.*;
import javax.swing.SwingUtilities;
public class Mostrar extends javax.swing.JPanel {
    private Servicios service;
    private String ruta2;
    private boolean tipo;
    private boolean reseña;
    public Mostrar(Servicios s, String ruta) {
        initComponents();
        this.service = s;
        this.ruta2 = ruta;
        reseña=false;
        
        if (Login.useractual instanceof Administrador admin7) {
            agregar.setVisible(false);
            comprar.setVisible(false);
        }

        
        ImageIcon icon = new ImageIcon(ruta);
        Image img = icon.getImage().getScaledInstance(400, 400, Image.SCALE_SMOOTH);
        imagen.setIcon(new ImageIcon(img));
        titulo.setText(s.getNombreServicio());
        desc.setText(s.getDescripcion());
        precio.setText("$"+String.valueOf(s.getPrecio()));
        direccion.setText(s.getCalleServicio()+", "+s.getNumeroServicio()+", "+s.getCiudadServicio()+", "+s.getEstadoServicio()+", "+s.getCpServicio());
        direccion2.setText("Coordenadas: "+s.getCoordenadas());
        reco.setText(s.getRecomendaciones());
        reco1.setText("Edad recomendada: "+s.getEdad()+", Horario recomendado: "+s.getHorario());
        publicado.setText("Publicado por "+s.getUser().nombrecompleto());
        
        if (s instanceof Belleza) {
            j1.setText("Material: "+((Belleza) s).getMaterialBelleza());
            j2.setText("Servicio: "+((Belleza) s).getTipoBelleza());
            j3.setText("Locación: "+((Belleza) s).getLugarBelleza());
            j4.setText("");
            j5.setText("");
        } else if (s instanceof Deportes) {
            j1.setText("Deporte: "+((Deportes) s).getTipoDeporte());
            j2.setText("Material: "+((Deportes) s).getMaterialDeporte());
            j3.setText("Nivel: "+((Deportes) s).getNivelDeporte());
            j4.setText("Locación: "+((Deportes) s).getLugarDeporte());
            j5.setText("");
        } else if (s instanceof Educativo) {
            j1.setText("Asignatura: "+((Educativo) s).getMateria());
            j2.setText("Nivel: "+((Educativo) s).getNivelEducativo());
            j3.setText("Modalidad: "+((Educativo) s).getModalidad());
            j4.setText("Material: "+((Educativo) s).getMaterialEducativo());
            j5.setText("Escolaridad: "+((Educativo) s).getNivelAcademico());
        } else if (s instanceof Entretenimiento) {
            j1.setText("Tipo: "+((Entretenimiento) s).getTipoShow());
            j2.setText("Requisitos: "+((Entretenimiento) s).getRequisitosShow());
            j3.setText("Material: "+((Entretenimiento) s).getMaterialShow());
            j4.setText("");
            j5.setText("");
        } else if (s instanceof Eventos) {
            j1.setText("Tipo: "+((Eventos) s).getTipoEvento());
            j2.setText("Capacidad: "+((Eventos) s).getCapacidadEvento());
            j3.setText("Locación: "+((Eventos) s).getLugarEvento());
            j4.setText("Paquetes: "+((Eventos) s).getPaquetesEvento());
            j5.setText("");
        } else if (s instanceof MYR) {
            j1.setText("Servcio: "+((MYR) s).getTipomyr());
            j2.setText("Garantía: "+((MYR) s).getGarantia());
            j3.setText("Material: "+((MYR) s).getMaterialmyr());
            j4.setText("");
            j5.setText("");
        } else if (s instanceof Produccion) {
            j1.setText("Proyecto: "+((Produccion) s).getProyecto());
            j2.setText("Formato: "+((Produccion) s).getFormato());
            j3.setText("Requisitos: "+((Produccion) s).getRequisitosProdu());
            j4.setText("Uso comercial: "+((Produccion) s).getUsocomercial());
            j5.setText("Copyright: "+((Produccion) s).getCopyright());
        } else if (s instanceof Salud) {
            j1.setText("Servicio: "+((Salud) s).getTipoSalud());
            j2.setText("Requisitos: "+((Salud) s).getRequisitosSalud());
            j3.setText("Locación: "+((Salud) s).getUbicacionSalud());
            j4.setText("");
            j5.setText("");
        }
        
        redondearLabel2(imagen, 20);
        redondearPanel(agregar, 50);
        redondearPanel(comprar, 50);
        redondearPanel(mostrar, 20);
        redondearPanel(reseñas, 50);
        
        agregar.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            agregar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            agregar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        agregar.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(255,153,0); 
            Color colorHover = new Color(255, 187, 0); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                agregar.setBackground(colorHover);
                agregar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                agregar.setBackground(colorNormal);
                agregar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
        
        comprar.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            comprar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            comprar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
         comprar.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(255,153,0); 
            Color colorHover = new Color(255, 187, 0); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                comprar.setBackground(colorHover);
                comprar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                comprar.setBackground(colorNormal);
                comprar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
         
        reseñas.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            reseñas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            reseñas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        });
        
        reseñas.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorNormal = new Color(204, 204, 204); 
            Color colorHover = new Color(175, 175, 175); 

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                reseñas.setBackground(colorHover);
                reseñas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                reseñas.setBackground(colorNormal);
                reseñas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });
    }
    
    public void repintar(JPanel panel) {
        panel.setSize(1280, 600);
        panel.setLocation(0, 0);
        content.removeAll();
        content.setLayout(new BorderLayout());
        content.add(panel, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }
    
    public void repintar2(JPanel panel) {
        panel.setSize(1280, 600);
        panel.setLocation(0, 0);
        mostrar.removeAll();
        mostrar.setLayout(new BorderLayout());
        mostrar.add(panel, BorderLayout.CENTER);
        mostrar.revalidate();
        mostrar.repaint();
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
     
    
   public void repintar3(JPanel nuevo) {
    mostrar.removeAll();
    mostrar.setLayout(new BorderLayout());
    mostrar.add(nuevo, BorderLayout.CENTER);
    mostrar.revalidate();
    mostrar.repaint();
    SwingUtilities.invokeLater(() -> {
        redondearPanel(nuevo, 20);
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
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        content = new javax.swing.JPanel();
        mostrar = new javax.swing.JPanel();
        imagen = new javax.swing.JLabel();
        publicado = new javax.swing.JLabel();
        titulo2 = new javax.swing.JLabel();
        desc = new javax.swing.JLabel();
        precio = new javax.swing.JLabel();
        desc1 = new javax.swing.JLabel();
        titulo = new javax.swing.JLabel();
        direccion = new javax.swing.JLabel();
        direccion2 = new javax.swing.JLabel();
        titulo3 = new javax.swing.JLabel();
        reco = new javax.swing.JLabel();
        reco1 = new javax.swing.JLabel();
        titulo4 = new javax.swing.JLabel();
        j1 = new javax.swing.JLabel();
        j2 = new javax.swing.JLabel();
        j3 = new javax.swing.JLabel();
        j4 = new javax.swing.JLabel();
        j5 = new javax.swing.JLabel();
        agregar = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        comprar = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        reseñas = new javax.swing.JPanel();
        namej = new javax.swing.JLabel();

        content.setBackground(new java.awt.Color(255, 255, 255));
        content.setForeground(new java.awt.Color(255, 255, 255));
        content.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        mostrar.setBackground(new java.awt.Color(204, 204, 204));

        imagen.setBackground(new java.awt.Color(255, 255, 255));
        imagen.setForeground(new java.awt.Color(255, 255, 255));

        publicado.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        publicado.setForeground(new java.awt.Color(0, 0, 0));
        publicado.setText("Publicado por");

        titulo2.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        titulo2.setForeground(new java.awt.Color(0, 0, 0));
        titulo2.setText("Recomendaciones");

        desc.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        desc.setForeground(new java.awt.Color(0, 0, 0));
        desc.setText("Descripcion");

        precio.setFont(new java.awt.Font("Helvetica Neue", 1, 36)); // NOI18N
        precio.setForeground(new java.awt.Color(0, 0, 0));
        precio.setText("Precio");

        desc1.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        desc1.setForeground(new java.awt.Color(0, 0, 0));
        desc1.setText("Por hora");

        titulo.setFont(new java.awt.Font("Helvetica Neue", 1, 36)); // NOI18N
        titulo.setForeground(new java.awt.Color(0, 0, 0));
        titulo.setText("Titulo");

        direccion.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        direccion.setForeground(new java.awt.Color(0, 0, 0));
        direccion.setText("jLabel1");

        direccion2.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        direccion2.setForeground(new java.awt.Color(0, 0, 0));
        direccion2.setText("jLabel1");

        titulo3.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        titulo3.setForeground(new java.awt.Color(0, 0, 0));
        titulo3.setText("Dirección");

        reco.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        reco.setForeground(new java.awt.Color(0, 0, 0));
        reco.setText("jLabel1");

        reco1.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        reco1.setForeground(new java.awt.Color(0, 0, 0));
        reco1.setText("jLabel1");

        titulo4.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        titulo4.setForeground(new java.awt.Color(0, 0, 0));
        titulo4.setText("Información adicional");

        j1.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j1.setForeground(new java.awt.Color(0, 0, 0));
        j1.setText("jLabel1");

        j2.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j2.setForeground(new java.awt.Color(0, 0, 0));
        j2.setText("jLabel1");

        j3.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j3.setForeground(new java.awt.Color(0, 0, 0));
        j3.setText("jLabel1");

        j4.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j4.setForeground(new java.awt.Color(0, 0, 0));
        j4.setText("jLabel1");

        j5.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        j5.setForeground(new java.awt.Color(0, 0, 0));
        j5.setText("jLabel1");

        javax.swing.GroupLayout mostrarLayout = new javax.swing.GroupLayout(mostrar);
        mostrar.setLayout(mostrarLayout);
        mostrarLayout.setHorizontalGroup(
            mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mostrarLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(imagen, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mostrarLayout.createSequentialGroup()
                        .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(titulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(desc)
                            .addComponent(direccion)
                            .addComponent(direccion2)
                            .addComponent(titulo3, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(reco)
                            .addComponent(reco1)
                            .addComponent(titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 506, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                        .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(precio, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(desc1)))
                    .addGroup(mostrarLayout.createSequentialGroup()
                        .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(publicado)
                            .addComponent(titulo4, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(mostrarLayout.createSequentialGroup()
                                .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(j1)
                                    .addComponent(j2)
                                    .addComponent(j3))
                                .addGap(126, 126, 126)
                                .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(j5)
                                    .addComponent(j4))))
                        .addGap(0, 401, Short.MAX_VALUE)))
                .addContainerGap())
        );
        mostrarLayout.setVerticalGroup(
            mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mostrarLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(imagen, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(mostrarLayout.createSequentialGroup()
                        .addComponent(publicado)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(precio, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(desc)
                            .addComponent(desc1))
                        .addGap(18, 18, 18)
                        .addComponent(titulo3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(direccion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(direccion2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(titulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(reco)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(reco1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(titulo4, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(j1)
                            .addComponent(j4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(mostrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(j2)
                            .addComponent(j5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(j3)))
                .addContainerGap(36, Short.MAX_VALUE))
        );

        content.add(mostrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, 1180, 470));

        agregar.setBackground(new java.awt.Color(255, 153, 0));
        agregar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                agregarMouseClicked(evt);
            }
        });

        jLabel10.setBackground(new java.awt.Color(0, 0, 0));
        jLabel10.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Agregar al carrito");

        javax.swing.GroupLayout agregarLayout = new javax.swing.GroupLayout(agregar);
        agregar.setLayout(agregarLayout);
        agregarLayout.setHorizontalGroup(
            agregarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, agregarLayout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel10)
                .addGap(23, 23, 23))
        );
        agregarLayout.setVerticalGroup(
            agregarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, agregarLayout.createSequentialGroup()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        content.add(agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 520, 150, 50));

        comprar.setBackground(new java.awt.Color(255, 153, 0));
        comprar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                comprarMouseClicked(evt);
            }
        });

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Comprar");

        javax.swing.GroupLayout comprarLayout = new javax.swing.GroupLayout(comprar);
        comprar.setLayout(comprarLayout);
        comprarLayout.setHorizontalGroup(
            comprarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, comprarLayout.createSequentialGroup()
                .addContainerGap(52, Short.MAX_VALUE)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        comprarLayout.setVerticalGroup(
            comprarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, comprarLayout.createSequentialGroup()
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        content.add(comprar, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 520, 150, 50));

        reseñas.setBackground(new java.awt.Color(204, 204, 204));
        reseñas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reseñasMouseClicked(evt);
            }
        });
        reseñas.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        namej.setBackground(new java.awt.Color(0, 0, 0));
        namej.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        namej.setForeground(new java.awt.Color(0, 0, 0));
        namej.setText("Reseñas");
        reseñas.add(namej, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, 50));

        content.add(reseñas, new org.netbeans.lib.awtextra.AbsoluteConstraints(565, 520, 150, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(content, javax.swing.GroupLayout.PREFERRED_SIZE, 1280, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(content, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void agregarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_agregarMouseClicked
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
        tipo=true;
        Agregar panel = new Agregar(service, ruta2, tipo);
        repintar(panel);
    }//GEN-LAST:event_agregarMouseClicked

    private void comprarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_comprarMouseClicked
        tipo=false;
        Agregar panel = new Agregar(service, ruta2, tipo);
        repintar(panel);
    }//GEN-LAST:event_comprarMouseClicked

    private void reseñasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reseñasMouseClicked
        if (reseña) {
            reseña = false;
            namej.setText("Reseñas");
            Mostrar panel = new Mostrar(service, ruta2);
            repintar(panel);
        } else {
            reseña = true;
            namej.setText("Regresar");
            MostrarRes nuevo = new MostrarRes(service);
            repintar3(nuevo);
            redondearPanel(mostrar, 20);
        }
    }//GEN-LAST:event_reseñasMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel agregar;
    private javax.swing.JPanel comprar;
    private javax.swing.JPanel content;
    private javax.swing.JLabel desc;
    private javax.swing.JLabel desc1;
    private javax.swing.JLabel direccion;
    private javax.swing.JLabel direccion2;
    private javax.swing.JLabel imagen;
    private javax.swing.JLabel j1;
    private javax.swing.JLabel j2;
    private javax.swing.JLabel j3;
    private javax.swing.JLabel j4;
    private javax.swing.JLabel j5;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JPanel mostrar;
    private javax.swing.JLabel namej;
    private javax.swing.JLabel precio;
    private javax.swing.JLabel publicado;
    private javax.swing.JLabel reco;
    private javax.swing.JLabel reco1;
    private javax.swing.JPanel reseñas;
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel titulo2;
    private javax.swing.JLabel titulo3;
    private javax.swing.JLabel titulo4;
    // End of variables declaration//GEN-END:variables
}
