import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CustomerDAO customerDAO = new CustomerDAO();
        RoomDAO roomDAO = new RoomDAO();
        BookingDAO bookingDAO = new BookingDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Hotel Booking System ---");
            System.out.println("1. View Customers");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Add Customer");
            System.out.println("4. Book Room");
            System.out.println("5. View Bookings");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    customerDAO.viewCustomers();
                    break;
                case 2:
                    roomDAO.viewAvailableRooms();
                    break;
                case 3:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    customerDAO.addCustomer(name, email, phone);
                    break;
                case 4:
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();
                    System.out.print("Room ID: ");
                    int rid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Check-in (YYYY-MM-DD): ");
                    String in = sc.nextLine();
                    System.out.print("Check-out (YYYY-MM-DD): ");
                    String out = sc.nextLine();
                    bookingDAO.bookRoom(cid, rid, in, out);
                    break;
                case 5:
                    bookingDAO.viewBookings();
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
