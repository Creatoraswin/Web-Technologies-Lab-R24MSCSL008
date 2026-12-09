import java.awt.*;
import javax.swing.*;

public class RectangleBean extends JPanel {
    public RectangleBean() { setPreferredSize(new Dimension(520, 250)); }
    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillRect(getWidth()/8, getHeight()/5, getWidth()*3/4, getHeight()*3/5);
    }
}
