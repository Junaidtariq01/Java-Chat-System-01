package client;

import database.UserDAO;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private JTextField usernameField;

    private JPasswordField passwordField;

    public RegisterFrame() {

        setTitle("Register");

        setSize(350,200);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Username"));

        usernameField = new JTextField();

        add(usernameField);

        add(new JLabel("Password"));

        passwordField = new JPasswordField();

        add(passwordField);

        JButton registerBtn =
                new JButton("Register");

        add(registerBtn);

        registerBtn.addActionListener(
                e -> registerUser());

        setVisible(true);
    }

    private void registerUser() {

        String username =
                usernameField.getText();

        String password =
                new String(
                        passwordField.getPassword());

        UserDAO dao = new UserDAO();

        boolean success =
                dao.registerUser(
                        username,
                        password);

        if(success){

            JOptionPane.showMessageDialog(
                    this,
                    "Registration Successful");

            dispose();

        }else{

            JOptionPane.showMessageDialog(
                    this,
                    "Registration Failed");
        }
    }
}