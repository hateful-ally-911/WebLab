import javax.swing.*;
import java.awt.event.*;
import java.util.HashMap;
import org.mindrot.jbcrypt.BCrypt;

public class PasswordHashGUI extends JFrame implements ActionListener {

    JLabel userLabel, passLabel;
    JTextField userField;
    JPasswordField passField;
    JButton registerBtn, loginBtn;

    HashMap<String, String> database = new HashMap<>();

    PasswordHashGUI() {

        setTitle("Password Hashing System");
        setSize(400, 250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 50, 100, 30);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 50, 150, 30);
        add(userField);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 30);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 100, 150, 30);
        add(passField);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(70, 160, 100, 30);
        add(registerBtn);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(200, 160, 100, 30);
        add(loginBtn);

        registerBtn.addActionListener(this);
        loginBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String username = userField.getText();
        String password = new String(passField.getPassword());

        if(e.getSource() == registerBtn) {

            String hashed = BCrypt.hashpw(password, BCrypt.gensalt());

            database.put(username, hashed);

            JOptionPane.showMessageDialog(this,
                    "User Registered Successfully");

        }

        if(e.getSource() == loginBtn) {

            if(database.containsKey(username)) {

                String storedHash = database.get(username);

                if(BCrypt.checkpw(password, storedHash)) {

                    JOptionPane.showMessageDialog(this,
                            "Login Successful");

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Invalid Password");

                }

            } else {

                JOptionPane.showMessageDialog(this,
                        "User not found");

            }

        }

    }

    public static void main(String[] args) {

        new PasswordHashGUI();

    }
}