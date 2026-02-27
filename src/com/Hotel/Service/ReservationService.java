package com.Hotel.Service;

import com.Hotel.Repository.ReservationRepository;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ReservationService {
    Scanner input = new Scanner(System.in);
    ReservationRepository reservationRepository = new ReservationRepository();
    public void AddReservation() {

            System.out.print("Enter Guest Name:");
            String guestName = input.nextLine();
            System.out.print("Enter Room No:");
            int roomNo =Integer.parseInt(input.nextLine());
            System.out.print("Enter Contact No:");
            String contactNo = input.nextLine();

        try{
            reservationRepository.insertReservation(guestName, roomNo, contactNo);
            System.out.println("Reservation successfully added");
        } catch (RuntimeException e) {
            System.out.println("something went wrong");
        }
    }
}
