import java.awt.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Red Rectangle JavaBean");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel root = new JPanel(new BorderLayout(12, 12));
            root.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
            root.setBackground(Color.WHITE);
            JLabel heading = new JLabel("Red Rectangle JavaBean");
            heading.setFont(new Font("SansSerif", Font.BOLD, 23));
            heading.setForeground(new Color(19, 44, 70));
            root.add(heading, BorderLayout.NORTH);
            RectangleBean bean = new RectangleBean();
            root.add(bean, BorderLayout.CENTER);
            JLabel status = new JLabel("A reusable Swing component draws a red rectangle.");
            root.add(status, BorderLayout.SOUTH);
            
            frame.setContentPane(root);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
