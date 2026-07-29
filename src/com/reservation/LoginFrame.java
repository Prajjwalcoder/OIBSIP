package com.reservation;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Online Reservation System - Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        userLabel.setBounds(50, 50, 100, 25);
        userField.setBounds(150, 50, 180, 25);

        passLabel.setBounds(50, 100, 100, 25);
        passField.setBounds(150, 100, 180, 25);

        loginButton.setBounds(150, 160, 100, 35);

        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                System.out.println("Login button clicked");

                String username = userField.getText().trim();
                String password = String.valueOf(passField.getPassword()).trim();

                try {

                    Connection con = DBConnection.getConnection();

                    if (con == null) {
                        JOptionPane.showMessageDialog(null, "Database Connection Failed!");
                        return;
                    }

                    String sql = "SELECT * FROM users WHERE username=? AND password=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, username);
                    ps.setString(2, password);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {

                        System.out.println("Login Successful");

                        JOptionPane.showMessageDialog(null, "Login Successful");

                        dispose();

                        new Dashboard();

                    } else {

                        System.out.println("Invalid Username or Password");

                        JOptionPane.showMessageDialog(null, "Invalid Username or Password");

                    }

                    rs.close();
                    ps.close();
                    con.close();

                } catch (Exception ex) {

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(null, "Error : " + ex.getMessage());

                }
            }
        });

        setVisible(true);
    }
}