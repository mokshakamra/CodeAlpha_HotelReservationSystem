package service;

import model.*;

import java.io.*;
import java.util.ArrayList;

public class HotelService {

    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();

    private int resId = 1;
    private double revenue = 0;

    public HotelService() {
        loadRooms();
        loadFile();
    }

    private void loadRooms() {
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(201, "Deluxe", 3500));
        rooms.add(new Room(301, "Suite", 6000));
    }
    public boolean isRoomAvailable(int roomNo) {

        Room room = findRoom(roomNo);

        return room != null && room.isAvailable();
    }
    public void viewRooms() {
        for (Room r : rooms)
            System.out.println(r);
    }

    public void bookRoom(int roomNo, Customer c, int nights) {

        Room room = findRoom(roomNo);

        if (room == null || !room.isAvailable()) {
            System.out.println("Room not available!");
            return;
        }

        room.setAvailable(false);

        Reservation r = new Reservation(resId++, c, room, nights);
        reservations.add(r);

        revenue += r.getTotal();
        saveFile(); // auto save
        System.out.println("Booked Successfully!");
        System.out.println(r);
    }

    public void cancel(int id) {

        Reservation found = null;

        for (Reservation r : reservations) {
            if (r.getReservationId() == id) {
                found = r;
                break;
            }
        }

        if (found == null) {
            System.out.println("Not found");
            return;
        }

        found.getRoom().setAvailable(true);
        reservations.remove(found);
        saveFile(); // auto save
        System.out.println("Cancelled!");
    }

    public void viewReservations() {
        for (Reservation r : reservations)
            System.out.println(r + "\n-----");
    }

    public void showRevenue() {
        System.out.println("Total Revenue: ₹" + revenue);
    }

    private Room findRoom(int no) {
        for (Room r : rooms)
            if (r.getRoomNumber() == no)
                return r;
        return null;
    }

    // FILE SAVE
    public void saveFile() {

        try {
            FileWriter fw = new FileWriter("bookings.txt");

            for (Reservation r : reservations) {
                fw.write(r.toFile() + "\n");
            }

            fw.close();

        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    // FILE LOAD
    public void loadFile() {

        try {

            File f = new File("bookings.txt");

            if (!f.exists())
                return;

            BufferedReader br = new BufferedReader(new FileReader(f));

            String line;

            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                // Find existing room instead of creating new room
                Room room = findRoom(Integer.parseInt(d[4]));

                if (room != null) {
                    room.setAvailable(false);
                }

                Customer c = new Customer(
                        Integer.parseInt(d[1]),
                        d[2],
                        d[3]
                );

                Reservation r = new Reservation(
                        Integer.parseInt(d[0]),
                        c,
                        room,
                        Integer.parseInt(d[7])
                );

                reservations.add(r);

                // Restore revenue after restart
                revenue += r.getTotal();

                // Restore next reservation ID
                if (r.getReservationId() >= resId) {
                    resId = r.getReservationId() + 1;
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("No previous data");
        }
    }
}