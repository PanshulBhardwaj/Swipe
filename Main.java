import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Always launch Swing on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            SwipeApp app = new SwipeApp();
            app.setVisible(true);
        });
    }
}