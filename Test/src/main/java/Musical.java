/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nnasreen
 */

public class Musical extends Event {

    private String composer;
    private String leadCast;

    // Constructor
    public Musical(String eventName,
                   java.time.LocalDate eventDate,
                   String venue,
                   String address,
                   double ticketPrice,
                   String composer,
                   String leadCast) {

        super(eventName, eventDate, venue, address, ticketPrice);

        this.composer = composer;
        this.leadCast = leadCast;
    }

    public String getComposer() {
        return composer;
    }

    public void setComposer(String composer) {
        this.composer = composer;
    }

    public String getLeadCast() {
        return leadCast;
    }

    public void setLeadCast(String leadCast) {
        this.leadCast = leadCast;
    }

    @Override
    public String getEventType() {
        return "Musical";
    }
}

