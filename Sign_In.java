package com.hr.test;

import com.hr.dao.logindao;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class Sign_In extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField usernameField;
    private JPasswordField passwordField;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Sign_In frame = new Sign_In();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Sign_In() {
        setTitle("Login");
        setSize(800, 510);
        setLocation(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JPanel loginPanel = new JPanel();
        loginPanel.setBounds(0, 0, 800, 510);
        loginPanel.setLayout(null);
        loginPanel.setBackground(new Color(192, 192, 192));
        contentPane.add(loginPanel);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblUsername.setBounds(200, 150, 100, 25);
        loginPanel.add(lblUsername);

        usernameField = new JTextField();
        usernameField.setBounds(320, 150, 200, 25);
        loginPanel.add(usernameField);
        usernameField.setColumns(10);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblPassword.setBounds(200, 200, 100, 25);
        loginPanel.add(lblPassword);

        passwordField = new JPasswordField();
        passwordField.setBounds(320, 200, 200, 25);
        loginPanel.add(passwordField);

        final JLabel lblMessage = new JLabel("");
        lblMessage.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblMessage.setForeground(Color.RED);
        lblMessage.setBounds(320, 240, 200, 25);
        loginPanel.add(lblMessage);

        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnLogin.setBounds(380, 275, 100, 25);
        loginPanel.add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                Sign_In s = new Sign_In();
                boolean isAuthenticated = s.authenticateUser(username, password);
				if (isAuthenticated) {
				    lblMessage.setText("Login successful!");
				    Home frame = new Home();
				    frame.setVisible(true);
				    dispose(); // Close the login window
				} else {
				    lblMessage.setText("Invalid username or password!");
				}
            }
        });
    }

	protected boolean authenticateUser(String username, String password) {
		// TODO Auto-generated method stub
		return false;
	}
}
