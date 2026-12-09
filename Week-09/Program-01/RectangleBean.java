import java.awt.*;
import javax.swing.*;

public class RectangleBean extends JPanel {
    public RectangleBean() { setPreferredSize(new Dimension(320, 180)); }
    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillRect(40, 40, 240, 100);
    }
}
