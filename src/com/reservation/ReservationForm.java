package com.reservation;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class ReservationForm extends JFrame {

    public ReservationForm() {

        setTitle("Indian Railways Reservation");
        setSize(550, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        JLabel header = new JLabel("INDIAN RAILWAYS - BOOK TICKET");
        header.setBounds(60,20,420,35);
        header.setFont(new Font("Arial",Font.BOLD,22));
        header.setForeground(new Color(0,51,153));

        JLabel nameLabel = new JLabel("Passenger Name");
        nameLabel.setBounds(40,80,120,25);

        JTextField nameField = new JTextField();
        nameField.setBounds(180,80,250,28);

        JLabel trainNoLabel = new JLabel("Train Number");
        trainNoLabel.setBounds(40,120,120,25);

        JTextField trainNoField = new JTextField();
        trainNoField.setBounds(180,120,250,28);

        JLabel trainNameLabel = new JLabel("Train Name");
        trainNameLabel.setBounds(40,160,120,25);

        JTextField trainNameField = new JTextField();
        trainNameField.setBounds(180,160,250,28);
        trainNameField.setEditable(false);

        trainNoField.getDocument().addDocumentListener(new DocumentListener() {

            private void updateTrain() {
                String train = TrainData.getTrainName(trainNoField.getText().trim());

                if(train!=null)
                    trainNameField.setText(train);
                else
                    trainNameField.setText("");
            }

            public void insertUpdate(DocumentEvent e){ updateTrain(); }
            public void removeUpdate(DocumentEvent e){ updateTrain(); }
            public void changedUpdate(DocumentEvent e){ updateTrain(); }

        });

        JLabel classLabel = new JLabel("Class");
        classLabel.setBounds(40,200,120,25);

        JComboBox<String> classBox = new JComboBox<>(
                new String[]{"Sleeper","AC","First Class"});
        classBox.setBounds(180,200,250,28);

        JLabel dateLabel = new JLabel("Journey Date");
        dateLabel.setBounds(40,240,120,25);

        JTextField dateField = new JTextField();
        dateField.setBounds(180,240,250,28);

        JLabel sourceLabel = new JLabel("Source");
        sourceLabel.setBounds(40,280,120,25);

        JTextField sourceField = new JTextField();
        sourceField.setBounds(180,280,250,28);

        JLabel destinationLabel = new JLabel("Destination");
        destinationLabel.setBounds(40,320,120,25);

        JTextField destinationField = new JTextField();
        destinationField.setBounds(180,320,250,28);

        JButton bookButton = new JButton("Book Ticket");
        bookButton.setBounds(180,390,170,40);

        bookButton.addActionListener(e->{

            if(nameField.getText().trim().isEmpty() ||
                    trainNoField.getText().trim().isEmpty() ||
                    trainNameField.getText().trim().isEmpty() ||
                    dateField.getText().trim().isEmpty() ||
                    sourceField.getText().trim().isEmpty() ||
                    destinationField.getText().trim().isEmpty()){

                JOptionPane.showMessageDialog(this,"Please fill all fields.");
                return;
            }

            try{

                Connection con = DBConnection.getConnection();

                String pnr = "PNR"+(100000+new Random().nextInt(900000));
                String coach = "S"+(1+new Random().nextInt(10));
                String seat = String.valueOf(1+new Random().nextInt(72));
                String platform = String.valueOf(1+new Random().nextInt(8));

                String bookingTime =
                        new SimpleDateFormat("dd-MM-yyyy HH:mm:ss")
                                .format(new Date());

                String sql =
                        "INSERT INTO reservations VALUES(?,?,?,?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1,pnr);
                ps.setString(2,nameField.getText().trim());
                ps.setString(3,trainNoField.getText().trim());
                ps.setString(4,trainNameField.getText().trim());
                ps.setString(5,classBox.getSelectedItem().toString());
                ps.setString(6,dateField.getText().trim());
                ps.setString(7,sourceField.getText().trim());
                ps.setString(8,destinationField.getText().trim());

                int result = ps.executeUpdate();

                ps.close();
                con.close();

                if(result>0){

                    JOptionPane.showMessageDialog(this,
                            "Ticket Booked Successfully\nPNR : "+pnr);

                    new TicketFrame(
                            pnr,
                            nameField.getText().trim(),
                            trainNoField.getText().trim(),
                            trainNameField.getText().trim(),
                            classBox.getSelectedItem().toString(),
                            dateField.getText().trim(),
                            sourceField.getText().trim(),
                            destinationField.getText().trim(),
                            coach,
                            seat,
                            platform,
                            bookingTime
                    );

                    dispose();

                }else{

                    JOptionPane.showMessageDialog(this,
                            "Booking Failed");

                }

            }catch(Exception ex){

                ex.printStackTrace();

                JOptionPane.showMessageDialog(this,
                        "Database Error");

            }

        });

        add(header);
        add(nameLabel);
        add(nameField);
        add(trainNoLabel);
        add(trainNoField);
        add(trainNameLabel);
        add(trainNameField);
        add(classLabel);
        add(classBox);
        add(dateLabel);
        add(dateField);
        add(sourceLabel);
        add(sourceField);
        add(destinationLabel);
        add(destinationField);
        add(bookButton);

        setVisible(true);
    }
}