package com.java.basics;

import java.io.*;
import java.util.*;

class SeatLimitException extends Exception {
    SeatLimitException(String msg) {
        super(msg);
    }
}

class SeatNotAvailableException extends Exception {
    SeatNotAvailableException(String msg) {
        super(msg);
    }
}

class Show {
    int id, totalSeats = 30;
    String movie, time;
    double price;
    Set<Integer> booked = new HashSet<>();

    Show(int id, String movie, String time, double price) {
        this.id = id;
        this.movie = movie;
        this.time = time;
        this.price = price;
    }

    synchronized void book(List<Integer> seats)
            throws SeatLimitException, SeatNotAvailableException {

        if (seats.size() > 30)
            throw new SeatLimitException("Maximum 30 seats allowed!");

        if (new HashSet<>(seats).size() != seats.size())
            throw new SeatNotAvailableException("Duplicate seat selected!");

        for (int seat : seats) {
            if (seat < 1 || seat > totalSeats)
                throw new SeatNotAvailableException("Invalid seat: " + seat);

            if (booked.contains(seat))
                throw new SeatNotAvailableException("Seat " + seat + " already booked!");
        }

        booked.addAll(seats);
        System.out.println("Booking successful!");
        System.out.println("Total Amount: ₹" + (seats.size() * price));
    }

    void seats() {
        System.out.println("Booked Seats: " + booked);
        System.out.println("Available Seats: " + (totalSeats - booked.size()));
    }
}

public class MovieTicketBooking {

    static Scanner sc = new Scanner(System.in);

    static List<Show> shows = new ArrayList<>();

    public static void main(String[] args) {

        shows.add(new Show(101, "Leo", "10:00 AM", 150));
        shows.add(new Show(102, "Leo", "2:00 PM", 180));
        shows.add(new Show(103, "Coolie", "6:30 PM", 200));
        shows.add(new Show(104, "Avengers", "9:30 PM", 250));

        while (true) {
            System.out.println("\n--- MOVIE TICKET BOOKING ---");
            System.out.println("1. View Shows");
            System.out.println("2. View Seats");
            System.out.println("3. Book Tickets");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        for (Show s : shows)
                            System.out.println(s.id + " | " + s.movie +
                                    " | " + s.time + " | ₹" + s.price);
                        break;

                    case 2:
                        Show s1 = getShow();
                        s1.seats();
                        break;

                    case 3:
                        Show s2 = getShow();

                        System.out.print("Number of seats: ");
                        int n = sc.nextInt();

                        if (n > 30)
                            throw new SeatLimitException("Maximum 30 seats allowed!");

                        List<Integer> seats = new ArrayList<>();

                        for (int i = 0; i < n; i++) {
                            System.out.print("Enter seat " + (i + 1) + ": ");
                            seats.add(sc.nextInt());
                        }

                        s2.book(seats);

                        break;

                    case 4:
                        System.out.println("Thank you!");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (SeatLimitException | SeatNotAvailableException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Invalid input!");
                sc.nextLine();
            }
        }
    }

    static Show getShow() {
        System.out.print("Enter Show ID: ");
        int id = sc.nextInt();

        for (Show s : shows)
            if (s.id == id)
                return s;

        throw new IllegalArgumentException("Show not found!");
    }
}