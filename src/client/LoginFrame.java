package client;

import database.UserDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;

    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Login");

        setSize(350,250);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new GridLayout(4,2,10,10));

        add(new JLabel("Username"));

        usernameField = new JTextField();

        add(usernameField);

        add(new JLabel("Password"));

        passwordField = new JPasswordField();

        add(passwordField);

        JButton loginBtn =
                new JButton("Login");

        JButton registerBtn =
                new JButton("Register");

        add(loginBtn);

        add(registerBtn);

        loginBtn.addActionListener(
                e -> login());

        registerBtn.addActionListener(
                e -> new RegisterFrame());

        setVisible(true);
    }

    private void login() {

        String username =
                usernameField.getText();

        String password =
                new String(
                        passwordField.getPassword());

        UserDAO dao =
                new UserDAO();

        boolean success =
                dao.loginUser(
                        username,
                        password);

        if(success){

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful");

            dispose();

            new ChatClientGUI(username);

        }else{

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Credentials");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                LoginFrame::new);
    }
}