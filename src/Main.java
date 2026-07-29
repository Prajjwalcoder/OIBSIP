package com.reservation;

public class Main {

    public static void main(String[] args) {

        try {

            // Database Connection Test
            DBConnection.getConnection();

            System.out.println("Database Connected Successfully");
            System.out.println("Before LoginFrame");

            new LoginFrame();

            System.out.println("After LoginFrame");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}