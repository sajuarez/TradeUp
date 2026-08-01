package Clases;
import java.awt.*;
import javax.swing.*;
public class PanelReporte extends JPanel {
    public PanelReporte(String texto) {
        setLayout(new BorderLayout());

        JTextArea area = new JTextArea(texto);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14)); 
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(null);

        add(scroll, BorderLayout.CENTER);
        setPreferredSize(new Dimension(510, 420));
    }
}
