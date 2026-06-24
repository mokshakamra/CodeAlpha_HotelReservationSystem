import model.Customer;
import service.HotelService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        if (!Auth.login(sc)) {
            System.out.println("Access Denied");
            return;
        }

        HotelService h = new HotelService();

        while (true) {

            System.out.println("\n1.View Rooms");
            System.out.println("2.Book");
            System.out.println("3.Cancel");
            System.out.println("4.Reservations");
            System.out.println("5.Revenue");
            System.out.println("6.Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    h.viewRooms();
                    break;

                case 2:

                    System.out.print("Room Number: ");
                    int r = sc.nextInt();

                    if (!h.isRoomAvailable(r)) {
                        System.out.println("Room is already booked or does not exist!");
                        break;
                    }

                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Name: ");
                    String n = sc.nextLine();

                    System.out.print("Phone: ");
                    String p = sc.nextLine();

                    System.out.print("Nights: ");
                    int night = sc.nextInt();

                    h.bookRoom(r, new Customer(id, n, p), night);

                    break;

                case 3:
                    System.out.print("Res ID: ");
                    h.cancel(sc.nextInt());
                    break;

                case 4:
                    h.viewReservations();
                    break;

                case 5:
                    h.showRevenue();
                    break;

                case 6:
                    h.saveFile();
                    System.out.println("Saved & Exit");
                    return;
            }
        }
    }
}