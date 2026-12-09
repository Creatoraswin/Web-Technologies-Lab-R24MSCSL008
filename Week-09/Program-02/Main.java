import java.awt.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Mouse Press Color JavaBean");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel root = new JPanel(new BorderLayout(12, 12));
            root.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
            root.setBackground(Color.WHITE);
            JLabel heading = new JLabel("Mouse Press Color JavaBean");
            heading.setFont(new Font("SansSerif", Font.BOLD, 23));
            heading.setForeground(new Color(19, 44, 70));
            root.add(heading, BorderLayout.NORTH);
            ColorBean bean = new ColorBean();
            root.add(bean, BorderLayout.CENTER);
            JLabel status = new JLabel("Press anywhere inside the rectangle panel to change its color.");
            root.add(status, BorderLayout.SOUTH);
            bean.addPropertyChangeListener("beanColor", e -> status.setText("Color changed: " + (Color.BLUE.equals(e.getNewValue()) ? "BLUE" : "RED")));
            frame.setContentPane(root);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
