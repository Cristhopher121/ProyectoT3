import view.Login;
public class Main {
    public static void main(String[] args) {
        try {
            javax.swing.UIManager.setLookAndFeel(
                javax.swing.UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception ignored) {}

        // Abrir la ventana de Login
        new Login().setVisible(true);
        
    }
}
