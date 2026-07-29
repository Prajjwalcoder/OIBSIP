package com.reservation;

import javax.swing.*;
import java.awt.*;

public class TicketFrame extends JFrame {

    public TicketFrame(String pnr,
                       String passenger,
                       String trainNo,
                       String trainName,
                       String classType,
                       String date,
                       String source,
                       String destination,
                       String coach,
                       String seat,
                       String platform,
                       String bookingTime) {

        setTitle("Indian Railway E-Ticket");
        setSize(650, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        JLabel title = new JLabel("INDIAN RAILWAYS E-TICKET");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(0, 70, 140));
        title.setBounds(140, 20, 400, 30);

        JLabel line = new JLabel("____________________________________________________________");
        line.setBounds(60, 50, 520, 20);
        line.setForeground(Color.GRAY);

        JTextArea ticket = new JTextArea();
        ticket.setEditable(false);
        ticket.setBackground(Color.WHITE);
        ticket.setFont(new Font("Monospaced", Font.PLAIN, 15));

        ticket.setText(
                "====================================================\n" +
                        "               INDIAN RAILWAYS E-TICKET\n" +
                        "====================================================\n\n" +

                        "PNR Number      : " + pnr + "\n\n" +
                        "Passenger Name  : " + passenger + "\n\n" +
                        "Train Number    : " + trainNo + "\n\n" +
                        "Train Name      : " + trainName + "\n\n" +
                        "Class           : " + classType + "\n\n" +
                        "Journey Date    : " + date + "\n\n" +
                        "From            : " + source + "\n\n" +
                        "To              : " + destination + "\n\n" +
                        "Coach           : " + coach + "\n\n" +
                        "Seat Number     : " + seat + "\n\n" +
                        "Platform No.    : " + platform + "\n\n" +
                        "Booking Time    : " + bookingTime + "\n\n" +
                        "Ticket Status   : CONFIRMED\n\n" +

                        "====================================================\n" +
                        "        THANK YOU FOR CHOOSING INDIAN RAILWAYS\n" +
                        "              HAVE A SAFE JOURNEY\n" +
                        "===================================================="
        );

        JScrollPane scroll = new JScrollPane(ticket);
        scroll.setBounds(25, 80, 590, 430);

        JButton printButton = new JButton("Print Ticket");
        printButton.setBounds(150, 540, 140, 40);
        printButton.setBackground(new Color(0, 102, 204));
        printButton.setForeground(Color.WHITE);

        printButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Print Feature Coming Soon!")
        );

        JButton closeButton = new JButton("Close");
        closeButton.setBounds(340, 540, 120, 40);
        closeButton.setBackground(Color.RED);
        closeButton.setForeground(Color.WHITE);

        closeButton.addActionListener(e -> dispose());

        add(title);
        add(line);
        add(scroll);
        add(printButton);
        add(closeButton);

        setVisible(true);
    }
}