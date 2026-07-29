package com.reservation;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

    private static final String URL = "jdbc:sqlite:reservation.db";

    public static Connection getConnection() {

        try {

            Class.forName("org.sqlite.JDBC");

            Connection con = DriverManager.getConnection(URL);

            Statement stmt = con.createStatement();

            // Users Table
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS users(
                        username TEXT PRIMARY KEY,
                        password TEXT NOT NULL
                    )
                    """);

            // Default Login
            stmt.execute("""
                    INSERT OR IGNORE INTO users(username,password)
                    VALUES('admin','1234')
                    """);

            // Reservation Table
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS reservations(
                        pnr TEXT PRIMARY KEY,
                        passengerName TEXT NOT NULL,
                        trainNumber TEXT NOT NULL,
                        trainName TEXT NOT NULL,
                        classType TEXT NOT NULL,
                        journeyDate TEXT NOT NULL,
                        source TEXT NOT NULL,
                        destination TEXT NOT NULL
                    )
                    """);

            stmt.close();

            System.out.println("Database Connected Successfully");

            return con;

        } catch (Exception e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database Connection Failed!");

            return null;

        }
    }
}