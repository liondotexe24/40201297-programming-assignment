/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nnasreen
 */

public class Concert extends Event {

    private String artistName;
    private String supportingAct;

    // Constructor
    public Concert(String eventName,
                   java.time.LocalDate eventDate,
                   String venue,
                   String address,
                   double ticketPrice,
                   String artistName,
                   String supportingAct) {

        super(eventName, eventDate, venue, address, ticketPrice);

        this.artistName = artistName;
        this.supportingAct = supportingAct;
    }

    // Getter and setter for artistName
    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    // Getter and setter for supportingAct
    public String getSupportingAct() {
        return supportingAct;
    }

    public void setSupportingAct(String supportingAct) {
        this.supportingAct = supportingAct;
    }

    // Implement abstract method
    @Override
    public String getEventType() {
        return "Concert";
    }
}

