package com.Hotel.Repository;
import com.Hotel.Model.Reservation;

import java.sql.*;
public class ReservationRepository {

    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String USER = "Bhavik@123";
    private static final String PASSWORD = "bhavikmysql123";

    protected Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("❌ Database connection failed");
            e.printStackTrace();
            return null;
        }
    }

    public void showAllReservations() {

        String query = "SELECT * FROM reservations";

        try (
                Connection con = getConnection();
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(query);
        ) {

            System.out.println("------------------------------------------------------------");
            System.out.printf("%-5s %-15s %-8s %-15s %-20s%n",
                    "ID", "Guest Name", "Room NO", "Contact", "Date");
            System.out.println("------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-15s %-8d %-15s %-20s%n",
                        rs.getInt("reservation_id"),
                        rs.getString("guest_name"),
                        rs.getInt("room_no"),
                        rs.getString("contact_no"),
                        rs.getTimestamp("reservation_date")
                );
            }

            System.out.println("------------------------------------------------------------");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void insertReservation(String guest_Name, int room_No, String contact_No) {
        String query = "INSERT INTO reservations (guest_name, room_no, contact_no) VALUES " +
                "('" + guest_Name + "', " + room_No + ", '" + contact_No + "')";
        try(Connection con = getConnection();
            Statement stmt = con.createStatement();
        ) {
            int rows = stmt.executeUpdate(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}

