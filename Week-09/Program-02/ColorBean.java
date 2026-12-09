import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ColorBean extends JPanel {
    private Color beanColor = Color.RED;
    public ColorBean() {
        setPreferredSize(new Dimension(320, 180));
        addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { setBeanColor(Color.RED.equals(beanColor) ? Color.BLUE : Color.RED); }
        });
    }
    public Color getBeanColor() { return beanColor; }
    public void setBeanColor(Color color) {
        if (color == null) throw new IllegalArgumentException("Color required");
        Color old = beanColor; beanColor = color; firePropertyChange("beanColor", old, color); repaint();
    }
    @Override protected void paintComponent(Graphics g) { super.paintComponent(g); g.setColor(beanColor); g.fillRect(40,40,240,100); }
}
