import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Red Rectangle Bean");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new RectangleBean()); frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
