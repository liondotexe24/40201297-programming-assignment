/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nnasreen
 */
import java.time.LocalDate;

public abstract class Event {

    // Private attributes
    private String eventName;
    private LocalDate eventDate;
    private String venue;
    private String address;
    private double ticketPrice;

    // Constructor
    public Event(String eventName,
                 LocalDate eventDate,
                 String venue,
                 String address,
                 double ticketPrice) {

        this.eventName = eventName;
        this.eventDate = eventDate;
        this.venue = venue;
        this.address = address;
        this.ticketPrice = ticketPrice;
    }

    // Getters and setters

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    // Abstract method
    public abstract String getEventType();

}
