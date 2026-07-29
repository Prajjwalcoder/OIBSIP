package com.reservation;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CancellationForm extends JFrame {

    public CancellationForm() {

        setTitle("Indian Railways - Cancel Ticket");
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel header = new JLabel("INDIAN RAILWAYS - CANCEL TICKET", SwingConstants.CENTER);
        header.setBounds(0, 0, 550, 50);
        header.setOpaque(true);
        header.setBackground(new Color(0, 51, 153));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel pnrLabel = new JLabel("Enter PNR Number");
        pnrLabel.setBounds(40, 70, 150, 25);
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JTextField pnrField = new JTextField();
        pnrField.setBounds(180, 70, 250, 30);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(120, 120, 120, 35);
        searchButton.setBackground(new Color(0,102,204));
        searchButton.setForeground(Color.WHITE);

        JButton cancelButton = new JButton("Cancel Ticket");
        cancelButton.setBounds(270, 120, 150, 35);
        cancelButton.setBackground(Color.RED);
        cancelButton.setForeground(Color.WHITE);

        JTextArea detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(detailsArea);
        scroll.setBounds(40,180,450,150);

        // Search Button
        searchButton.addActionListener(e -> {

            try {

                Connection con = DBConnection.getConnection();

                String sql = "SELECT * FROM reservations WHERE pnr=?";

                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, pnrField.getText().trim());

                ResultSet rs = ps.executeQuery();

                if(rs.next()){

                    detailsArea.setText(
                            "Passenger Name : " + rs.getString("passengerName") +
                                    "\nTrain Number : " + rs.getString("trainNumber") +
                                    "\nTrain Name : " + rs.getString("trainName") +
                                    "\nClass : " + rs.getString("classType") +
                                    "\nJourney Date : " + rs.getString("journeyDate") +
                                    "\nSource : " + rs.getString("source") +
                                    "\nDestination : " + rs.getString("destination")
                    );

                }else{

                    JOptionPane.showMessageDialog(null,"PNR Not Found!");
                    detailsArea.setText("");

                }

                rs.close();
                ps.close();
                con.close();

            }catch(Exception ex){

                ex.printStackTrace();

            }

        });

        // Cancel Button
        cancelButton.addActionListener(e -> {

            if(pnrField.getText().trim().isEmpty()){

                JOptionPane.showMessageDialog(null,"Enter PNR Number!");
                return;

            }

            int option = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to cancel this ticket?",
                    "Confirm Cancellation",
                    JOptionPane.YES_NO_OPTION
            );

            if(option==JOptionPane.YES_OPTION){

                try{

                    Connection con = DBConnection.getConnection();

                    String sql="DELETE FROM reservations WHERE pnr=?";

                    PreparedStatement ps=con.prepareStatement(sql);

                    ps.setString(1,pnrField.getText().trim());

                    int rows=ps.executeUpdate();

                    if(rows>0){

                        JOptionPane.showMessageDialog(
                                null,
                                "Ticket Cancelled Successfully!"
                        );

                        pnrField.setText("");
                        detailsArea.setText("");

                    }else{

                        JOptionPane.showMessageDialog(
                                null,
                                "PNR Not Found!"
                        );

                    }

                    ps.close();
                    con.close();

                }catch(Exception ex){

                    ex.printStackTrace();

                }

            }

        });

        add(header);
        add(pnrLabel);
        add(pnrField);
        add(searchButton);
        add(cancelButton);
        add(scroll);

        setVisible(true);
    }
}