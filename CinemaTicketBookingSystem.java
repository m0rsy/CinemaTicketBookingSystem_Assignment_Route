import java.util.Scanner;

public class CinemaTicketBookingSystem {

    public static void showMenu() {
        System.out.println("\nCinema Ticket Booking System");
        System.out.println("1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show All Movies");
        System.out.println("5. Show Available and Booked Seats");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    public static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                scanner.nextLine();
                return number;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    public static int inputSize(Scanner scanner, String message) {
        int size;

        do {
            size = readInt(scanner, message);

            if (size <= 0) {
                System.out.println("Please enter a number greater than 0.");
            }

        } while (size <= 0);

        return size;
    }

    public static String[] inputMovies(Scanner scanner) {

        int numberOfMovies = inputSize( scanner, "Enter the number of movies: ");
               
        String[] movies = new String[numberOfMovies];

        for (int i = 0; i < movies.length; i++) {

            do {
                System.out.print("Enter movie " + (i + 1) + " name: ");
                movies[i] = scanner.nextLine().trim();

                if (movies[i].isEmpty()) {
                    System.out.println("Movie name cannot be empty.");
                }

            } while (movies[i].isEmpty());
        }

        return movies;
    }

    public static void initializeSeats(char[][] seats) {

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    public static void displaySeats(char[][] seats) {

        System.out.println("\nCinema Seats");

        for (int i = 0; i < seats.length; i++) {

            System.out.print("Row " + (i + 1) + ": ");

            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("O = Available");
        System.out.println("X = Booked");
    }

    public static boolean isValidSeat(char[][] seats, int row, int column) {

        return row >= 1 && row <= seats.length && column >= 1 && column <= seats[0].length;           
    }

    public static void bookSeat(char[][] seats, Scanner scanner) {

        int row = readInt(scanner, "Enter row number: ");
        int column = readInt(scanner, "Enter column number: ");

        if (!isValidSeat(seats, row, column)) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][column - 1] == 'X') {
            System.out.println("This seat is already booked.");
        } else {
            seats[row - 1][column - 1] = 'X';
            System.out.println("Seat booked successfully!");
        }
    }

    public static void cancelBooking(char[][] seats, Scanner scanner) {

        int row = readInt(scanner, "Enter row number: ");
        int column = readInt(scanner, "Enter column number: ");

        if (!isValidSeat(seats, row, column)) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][column - 1] == 'O') {
            System.out.println("This seat is not booked.");
        } else {
            seats[row - 1][column - 1] = 'O';
            System.out.println("Booking cancelled successfully!");
        }
    }

    public static void showAllMovies(String[] movieNames) {

        System.out.println("\nAvailable Movies");

        for (int i = 0; i < movieNames.length; i++) {
            System.out.println((i + 1) + ". " + movieNames[i]);
        }
    }

    public static void showSeatCount(char[][] seats) {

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

        int totalSeats = seats.length * seats[0].length;

        double occupancy = (double) booked / totalSeats * 100;

        System.out.println("\nSeat Statistics");
        System.out.println("Total Seats: " + totalSeats);
        System.out.println("Available Seats: " + available);
        System.out.println("Booked Seats: " + booked);
        System.out.printf("Occupancy: %.2f%%%n", occupancy);

        if (occupancy > 80) {
            System.out.println("Almost Full!");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] movieNames = {"Superman","Avatar","Minecraft", "Inside Out","F1"};
            
        int rows = inputSize(scanner, "Enter number of rows: ");
        int columns = inputSize(scanner, "Enter number of columns: ");

        char[][] seats = new char[rows][columns];

        initializeSeats(seats);

        System.out.println("\n1. Use default movies");
        System.out.println("2. Enter custom movies");

        int movieChoice;

        do {
            movieChoice = readInt(scanner, "Choose an option: ");

            if (movieChoice != 1 && movieChoice != 2) {
                System.out.println("Invalid choice. Choose 1 or 2.");
            }

        } while (movieChoice != 1 && movieChoice != 2);

        if (movieChoice == 2) {
            movieNames = inputMovies(scanner);
        }

        int choice;

        do {

            showMenu();
            choice = readInt(scanner, "");

            switch (choice) {

                case 1:
                    displaySeats(seats);
                    break;

                case 2:
                    bookSeat(seats, scanner);
                    break;

                case 3:
                    cancelBooking(seats, scanner);
                    break;

                case 4:
                    showAllMovies(movieNames);
                    break;

                case 5:
                    showSeatCount(seats);
                    break;

                case 0:
                    System.out.println("Thank you for using our cinema system!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}
