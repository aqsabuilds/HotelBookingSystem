import java.util.Scanner;

public class HotelBookingSystem {

    static int[] roomNumber = {101, 102, 103, 104, 105};

    static String[] roomType = {
        "Single", "Double", "Deluxe", "Single", "Deluxe"
    };

    static double[] price = {
        1000, 1500, 2500, 1000, 2500
    };

    static boolean[] booked = new boolean[5];
    static String[] customerName = new String[5];
    static int[] days = new int[5];


    // 1. View Rooms
    static void viewRoom() {

        System.out.println("\n-------------- Rooms --------------");

        for (int i = 0; i < roomNumber.length; i++) {

            System.out.println(
                roomNumber[i] + " | " +
                roomType[i] + " | Rs. " +
                price[i] + " | " +
                (booked[i] ? "Booked" : "Available")
            );
        }

        System.out.println("-----------------------------------");
    }


    // 2. Book Room
    static void bookRoom(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNum = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < roomNumber.length; i++) {

            if (roomNumber[i] == roomNum) {

                if (booked[i]) {
                    System.out.println("Room is already booked!");
                    return;
                }

                System.out.print("Enter Customer Name: ");
                customerName[i] = sc.nextLine();

                System.out.print("Enter Number of Days: ");
                days[i] = sc.nextInt();

                booked[i] = true;

                System.out.println("Room booked successfully!");
                return;
            }
        }

        System.out.println("Room not found!");
    }


    // 3. Cancel Booking
    static void cancelBooking(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNum = sc.nextInt();

        for (int i = 0; i < roomNumber.length; i++) {

            if (roomNumber[i] == roomNum) {

                if (booked[i]) {

                    booked[i] = false;
                    customerName[i] = null;
                    days[i] = 0;

                    System.out.println("Booking cancelled successfully!");

                } else {

                    System.out.println("This room is not booked!");
                }

                return;
            }
        }

        System.out.println("Room not found!");
    }


    // 4. Search Room
    static void searchRoom(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNum = sc.nextInt();

        for (int i = 0; i < roomNumber.length; i++) {

            if (roomNumber[i] == roomNum) {

                System.out.println("\nRoom Found!");
                System.out.println("Room Number: " + roomNumber[i]);
                System.out.println("Room Type: " + roomType[i]);
                System.out.println("Price: Rs. " + price[i]);
                System.out.println("Status: " +
                        (booked[i] ? "Booked" : "Available"));

                return;
            }
        }

        System.out.println("Room not found!");
    }


    // 5. Customer Details
    static void customerDetails(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNum = sc.nextInt();

        for (int i = 0; i < roomNumber.length; i++) {

            if (roomNumber[i] == roomNum) {

                if (booked[i]) {

                    System.out.println("\n--------- Customer Details ---------");
                    System.out.println("Customer Name: " + customerName[i]);
                    System.out.println("Room Number: " + roomNumber[i]);
                    System.out.println("Room Type: " + roomType[i]);
                    System.out.println("Number of Days: " + days[i]);
                    System.out.println("------------------------------------");

                } else {

                    System.out.println("This room is not booked!");
                }

                return;
            }
        }

        System.out.println("Room not found!");
    }


    // 6. Calculate Bill
    static void calculateBill(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNum = sc.nextInt();

        for (int i = 0; i < roomNumber.length; i++) {

            if (roomNumber[i] == roomNum) {

                if (booked[i]) {

                    double bill = price[i] * days[i];

                    System.out.println("\n------------- Bill -------------");
                    System.out.println("Customer: " + customerName[i]);
                    System.out.println("Room Number: " + roomNumber[i]);
                    System.out.println("Room Type: " + roomType[i]);
                    System.out.println("Price Per Day: Rs. " + price[i]);
                    System.out.println("Number of Days: " + days[i]);
                    System.out.println("Total Bill: Rs. " + bill);
                    System.out.println("--------------------------------");

                } else {

                    System.out.println("This room is not booked!");
                }

                return;
            }
        }

        System.out.println("Room not found!");
    }


    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========== HOTEL BOOKING SYSTEM ==========");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Search Room");
            System.out.println("5. Customer Details");
            System.out.println("6. Calculate Bill");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                viewRoom();

            } else if (choice == 2) {

                bookRoom(sc);

            } else if (choice == 3) {

                cancelBooking(sc);

            } else if (choice == 4) {

                searchRoom(sc);

            } else if (choice == 5) {

                customerDetails(sc);

            } else if (choice == 6) {

                calculateBill(sc);

            } else if (choice == 7) {

                System.out.println("Thank you for using Hotel Booking System!");
                break;

            } else {

                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
