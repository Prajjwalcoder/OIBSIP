package com.reservation;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Indian Railways Reservation System");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(230, 242, 255));

        // Header
        JLabel header = new JLabel("🚆 INDIAN RAILWAYS RESERVATION SYSTEM 🚆", SwingConstants.CENTER);
        header.setBounds(0, 0, 700, 70);
        header.setOpaque(true);
        header.setBackground(new Color(0, 51, 153));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 24));

        // Welcome
        JLabel welcome = new JLabel("Welcome to IRCTC Online Reservation Portal", SwingConstants.CENTER);
        welcome.setBounds(120, 90, 460, 30);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));
        welcome.setForeground(new Color(0, 51, 153));

        // Book Button
        JButton bookBtn = new JButton("🎫 Book Ticket");
        bookBtn.setBounds(240, 150, 220, 45);
        bookBtn.setBackground(new Color(0, 153, 76));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFont(new Font("Arial", Font.BOLD, 16));
        bookBtn.setFocusPainted(false);

        // Cancel Button
        JButton cancelBtn = new JButton("❌ Cancel Ticket");
        cancelBtn.setBounds(240, 215, 220, 45);
        cancelBtn.setBackground(new Color(204, 0, 0));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Arial", Font.BOLD, 16));
        cancelBtn.setFocusPainted(false);

        // Logout Button
        JButton logoutBtn = new JButton("🚪 Logout");
        logoutBtn.setBounds(240, 280, 220, 45);
        logoutBtn.setBackground(Color.DARK_GRAY);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("Arial", Font.BOLD, 16));
        logoutBtn.setFocusPainted(false);

        // Exit Button
        JButton exitBtn = new JButton("❌ Exit");
        exitBtn.setBounds(240, 345, 220, 45);
        exitBtn.setBackground(Color.BLACK);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFont(new Font("Arial", Font.BOLD, 16));
        exitBtn.setFocusPainted(false);

        // Quote
        JLabel quote = new JLabel(
                "\"Happy Journey with Indian Railways\"",
                SwingConstants.CENTER);
        quote.setBounds(120, 405, 460, 25);
        quote.setFont(new Font("Arial", Font.ITALIC, 15));
        quote.setForeground(Color.BLUE);

        // Footer
        JLabel footer = new JLabel(
                "© 2026 Indian Railways | Safe • Secure • Fast",
                SwingConstants.CENTER);
        footer.setBounds(0, 435, 700, 25);
        footer.setForeground(Color.GRAY);

        // Book Ticket
        bookBtn.addActionListener(e -> new ReservationForm());

        // Cancel Ticket
        cancelBtn.addActionListener(e -> new CancellationForm());

        // Logout
        logoutBtn.addActionListener(e -> {

            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to Logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (option == JOptionPane.YES_OPTION) {

                dispose();
                new LoginFrame();

            }

        });

        // Exit
        exitBtn.addActionListener(e -> {

            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to Exit?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION
            );

            if (option == JOptionPane.YES_OPTION) {

                System.exit(0);

            }

        });

        add(header);
        add(welcome);
        add(bookBtn);
        add(cancelBtn);
        add(logoutBtn);
        add(exitBtn);
        add(quote);
        add(footer);

        setVisible(true);
    }
}