package com.Hotel.Main;

import com.Hotel.Repository.ReservationRepository;
import com.Hotel.Service.ReservationService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ReservationService reservationService = new ReservationService();
        ReservationRepository reservationRepository = new ReservationRepository();
        boolean running = true;
        System.out.println("This is a new line bro");
        while (running) {
            System.out.println("╔════════════════════════════════════════╗");
            System.out.println("║        HOTEL RESERVATION SYSTEM        ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║  1. Add Reservation                    ║");
            System.out.println("║  2. View Reservations                  ║");
            System.out.println("║  3. Get Room Number                    ║");
            System.out.println("║  4. Update Reservation                 ║");
            System.out.println("║  5. Delete Reservation                 ║");
            System.out.println("║  6. Exit                               ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Please enter your choice:");
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    reservationService.AddReservation();
                    break;
                case 2:
                    reservationRepository.showAllReservations();
                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }


    }
}
