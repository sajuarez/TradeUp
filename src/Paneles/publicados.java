package Paneles;
import Clases.Servicios;
import Clases.Usuario;
import Servicios.Produccion;
import java.awt.BorderLayout;
import java.awt.Image;
import static java.awt.SystemColor.window;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class publicados extends javax.swing.JPanel {
    
    public publicados() {
        initComponents();
        if (Login.useractual.getPublicados().size()==0) {
            jTable1.setVisible(false);
            jScrollPane1.setVisible(false);
            no.setVisible(true);
            carro.setVisible(true);
        } else {
            no.setVisible(false);
            carro.setVisible(false);
        }
        configurarTabla();
        cargarServicios();
        
         jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = jTable1.getSelectedRow();

                if (fila != -1) {
                    abrirServicio(fila);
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
        panel.setSize(990, 500);
        panel.setLocation(0, 0);
        content.removeAll();
        content.setLayout(new BorderLayout());
        content.add(panel, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }

    public JPanel getContent() {
        return content;
    }

    public void setContent(JPanel content) {
        this.content = content;
    }
    
    public void repintarTodo(JPanel panel) {
        this.setContent(panel); 
        this.revalidate();
        this.repaint();
    }

    
    private void abrirServicio(int fila) {
        Servicios s = Login.useractual.getPublicados().get(fila); 
        String ruta = Login.useractual.getImgpub().get(fila); 
        vender1 panel = new vender1();
        panel.modificar(s, ruta, fila);
        java.awt.Window window = SwingUtilities.getWindowAncestor(this);
        Interfaz.Dashboard dash = (Interfaz.Dashboard) window;
        dash.repintar(panel);
    }
    
    private void configurarTabla() {
        jTable1.getTableHeader().setUI(null);
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Imagen", "Descripción", "Precio"}, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                switch (columnIndex) {
                    case 0:
                        return ImageIcon.class;  
                    case 2:
                        return String.class;    
                    default:
                        return String.class;
                }
            }
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        jTable1.setModel(modelo);
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(170);
        jTable1.getColumnModel().getColumn(0).setMaxWidth(170);
        jTable1.getColumnModel().getColumn(0).setMinWidth(170);    
        jTable1.getColumnModel().getColumn(1).setMaxWidth(500);
        jTable1.getColumnModel().getColumn(1).setMinWidth(500);
        jTable1.setRowHeight(170);
    }
    
    public void cargarServicios() {
        resultados.setText(Login.useractual.getPublicados().size() + " servicios publicados");

        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0);
        int indexImagen = 0;
        for (Object obj : Login.useractual.getPublicados()) {
            if (obj instanceof Servicios s) {
                if (indexImagen < Login.useractual.getImgpub().size()) {
                    String ruta = Login.useractual.getImgpub().get(indexImagen);
                    int ancho = 160;
                    int alto = 160;
                    ImageIcon icono = new ImageIcon(ruta);
                    Image img = icono.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
                    ImageIcon iconoEscalada = new ImageIcon(img);
                    String descripcion = "<html>"
                            + "<span style='font-size:17px; font-weight:bold;'>" + s.getNombreServicio() + "</span><br>"
                            + "<span style='font-size:12px;'>" + s.getDescripcion() + "</span>"
                            + "</html>";
                    String precioHTML = "<html><span style='font-size:16px; font-weight:bold;'>$" + s.getPrecio() + "</span><br>" + "<span style='font-size:12px;'>" +" Por hora"+ "</span></html>";
                    modelo.addRow(new Object[]{
                        iconoEscalada,
                        descripcion,
                        precioHTML
                    });
                }
                indexImagen++;
            }
        }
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
        jLabel7 = new javax.swing.JLabel();
        carro = new javax.swing.JLabel();
        no = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        resultados = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setForeground(new java.awt.Color(255, 255, 255));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        content.setBackground(new java.awt.Color(255, 255, 255));
        content.setForeground(new java.awt.Color(255, 255, 255));
        content.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));
        jLabel7.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Servicios publicados");
        content.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        carro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/carro-vacio.png"))); // NOI18N
        content.add(carro, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 170, -1, -1));

        no.setBackground(new java.awt.Color(0, 0, 0));
        no.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        no.setForeground(new java.awt.Color(0, 0, 0));
        no.setText("No haz publicado ningun servicio");
        content.add(no, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 300, 390, -1));

        jScrollPane1.setBorder(null);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Imagen", "Descripción", "Precio"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        content.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 990, 450));
        content.add(resultados, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 14, 160, 20));

        add(content, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 990, 500));
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel carro;
    private javax.swing.JPanel content;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel no;
    private javax.swing.JLabel resultados;
    // End of variables declaration//GEN-END:variables
}
