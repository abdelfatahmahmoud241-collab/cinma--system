import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static char[][] seats = new char[5][6];

    static String[] movieNames = {
            "Superman",
            "Avatar",
            "Minecraft",
            "Inside Out",
            "F1"
    };
    
    public static void initializeSeats() {

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    public static void displaySeats() {

        System.out.println("\n===== Cinema Seats =====");

        System.out.print("   ");

        for (int j = 1; j <= seats[0].length; j++) {
            System.out.print(j + " ");
        }

        System.out.println();

        for (int i = 0; i < seats.length; i++) {

            System.out.print((i + 1) + "  ");

            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("O = Available");
        System.out.println("X = Booked");
    }

    public static void bookSeat() {

        System.out.print("Enter Seat Number (Example: 12): ");
        int seatNumber = input.nextInt();

        int row = seatNumber / 10;
        int column = seatNumber % 10;

        if (row < 1 || row > seats.length ||
                column < 1 || column > seats[0].length) {

            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][column - 1] == 'X') {

            System.out.println("Seat Already Booked!");

        } else {

            seats[row - 1][column - 1] = 'X';

            System.out.println("Seat Booked Successfully!");
        }
    }

    public static void cancelBooking() {

        System.out.print("Enter Seat Number (Example: 12): ");
        int seatNumber = input.nextInt();

        int row = seatNumber / 10;
        int column = seatNumber % 10;

        if (row < 1 || row > seats.length ||
                column < 1 || column > seats[0].length) {

            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][column - 1] == 'O') {

            System.out.println("This Seat Is Not Booked!");

        } else {

            seats[row - 1][column - 1] = 'O';

            System.out.println("Booking Cancelled Successfully!");
        }
    }

    public static void displayMovies() {

        System.out.println("\n===== Available Movies =====");

        for (int i = 0; i < movieNames.length; i++) {

            System.out.println((i + 1) + ". " + movieNames[i]);
        }
    }

    public static void displaySeatStatistics() {

        int available = 0;
        int booked = 0;

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == 'O') {
                    available++;
                } else {
                    booked++;
                }
            }
        }

        System.out.println(" Seat Statistics");

        System.out.println("Available Seats: " + available);
        System.out.println("Booked Seats: " + booked);

        double occupancy =
                (double) booked / (seats.length * seats[0].length) * 100;

        System.out.println("Occupancy: " + occupancy);

        if (occupancy > 80) {
            System.out.println("Almost Full");
        }
    }

    public static void displayMenu() {

        System.out.println("Cinema Ticket Booking System");

        System.out.println("1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show All Movies");
        System.out.println("5. Show Available And Booked Seats");
        System.out.println("0. Exit");

        System.out.print("Choose an option: ");
    }

    public static void main(String[] args) {

        initializeSeats();

        int choice;

        do {

            displayMenu();

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    displaySeats();
                    break;

                case 2:
                    bookSeat();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    displayMovies();
                    break;

                case 5:
                    displaySeatStatistics();
                    break;

                case 0:
                    System.out.println("Thank You! Goodbye.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        input.close();
    }
}