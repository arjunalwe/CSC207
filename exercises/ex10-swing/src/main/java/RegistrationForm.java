import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class RegistrationForm {

    public static JPanel buildForm() {
        JPanel firstNamePanel = new JPanel();
        firstNamePanel.add(new JLabel("First name:"));
        firstNamePanel.add(new JTextField(12));

        JPanel lastNamePanel = new JPanel();
        lastNamePanel.add(new JLabel("Last name:"));
        lastNamePanel.add(new JTextField(12));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(new JButton("Submit"));
        buttonPanel.add(new JButton("Cancel"));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(firstNamePanel);
        mainPanel.add(lastNamePanel);
        mainPanel.add(buttonPanel);
        return mainPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> {
                    JFrame frame = new JFrame("Registration");
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.setContentPane(buildForm());
                    frame.pack();
                    frame.setVisible(true);
                });
    }
}