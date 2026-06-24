package model;

public class Reservation {

    private int reservationId;
    private Customer customer;
    private Room room;
    private int nights;
    private double total;

    public Reservation(int reservationId, Customer customer, Room room, int nights) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.room = room;
        this.nights = nights;
        this.total = room.getPrice() * nights;
    }

    public int getReservationId() { return reservationId; }
    public Room getRoom() { return room; }
    public double getTotal() { return total; }
    public Customer getCustomer() { return customer; }

    public String toString() {
        return "ID: " + reservationId +
                "\nCustomer: " + customer.getName() +
                "\nRoom: " + room.getRoomNumber() +
                "\nNights: " + nights +
                "\nTotal: ₹" + total;
    }

    public String toFile() {
        return reservationId + "," + customer.getId() + "," +
                customer.getName() + "," + customer.getPhone() + "," +
                room.getRoomNumber() + "," + room.getCategory() + "," +
                room.getPrice() + "," + nights;
    }
}