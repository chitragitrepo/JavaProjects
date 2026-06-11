package com.staticpkg;

public class FlightTicketCreation {
    int flightNumber;
    int seatNumber;
    String ticketCategory;
    int ticketId;

    public FlightTicketCreation(int flightNumber, int seatNumber, String ticketCategory, int ticketId) {
        this.flightNumber = flightNumber;
        this.seatNumber = seatNumber;
        this.ticketCategory = ticketCategory;
        this.ticketId = ticketId;
    }
    public static int availableSeats = 2;
    public static void main(String[] args) {

        createTicket(1, "economy", 123);
        createTicket(2,"business", 124);
        createTicket(3,"business", 125);
    }

    private static void createTicket(int i, String economy, int id) {
        if (availableSeats>0) {
            FlightTicketCreation ticket1 = new FlightTicketCreation(112, i,economy, id);
            availableSeats--;
            System.out.println("Available seats are : : " + availableSeats);
        } else {
            System.out.println("sorry ticket not available!!");
        }
    }

}
