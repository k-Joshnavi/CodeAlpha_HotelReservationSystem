import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalRooms = 5;

        boolean[] rooms = new boolean[totalRooms];

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nRoom Status:");

                    for (int i = 0; i < totalRooms; i++) {

                        if (rooms[i]) {
                            System.out.println("Room " + (i + 1) + " is Booked");
                        } else {
                            System.out.println("Room " + (i + 1) + " is Available");
                        }
                    }

                    break;

                case 2:

                    System.out.print("Enter room number to book (1-5): ");
                    int bookRoom = sc.nextInt();

                    if (bookRoom >= 1 && bookRoom <= totalRooms) {

                        if (!rooms[bookRoom - 1]) {

                            rooms[bookRoom - 1] = true;

                            System.out.println("Room booked successfully!");

                        } else {

                            System.out.println("Room already booked.");
                        }

                    } else {

                        System.out.println("Invalid room number.");
                    }

                    break;

                case 3:

                    System.out.print("Enter room number to cancel booking: ");
                    int cancelRoom = sc.nextInt();

                    if (cancelRoom >= 1 && cancelRoom <= totalRooms) {

                        if (rooms[cancelRoom - 1]) {

                            rooms[cancelRoom - 1] = false;

                            System.out.println("Booking cancelled successfully!");

                        } else {

                            System.out.println("Room is not booked.");
                        }

                    } else {

                        System.out.println("Invalid room number.");
                    }

                    break;

                case 4:

                    System.out.println("Thank you for using Hotel Reservation System.");

                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}