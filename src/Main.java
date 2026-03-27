import ui.LoginDialog;
import ui.MainMenu;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginDialog login = new LoginDialog();
            login.setVisible(true);
            if (login.isAuthenticated()) {
                MainMenu menu = new MainMenu();
                menu.setVisible(true);
            }
        });
    }
}