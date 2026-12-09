import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Click to change color"); frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new ColorBean()); frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
