package main;

import service.MovieService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieService service = new MovieService();

        while (true) {

            System.out.println("\n1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    service.showMovies();
                    break;

                case 2:
                    System.out.print("Enter Movie ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Seats: ");
                    int seats = sc.nextInt();

                    service.bookTicket(id, seats);
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}