/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nnasreen
 */

public class MusicFestival extends Event {

    private String lineUp;
    private int duration;

    // Constructor
    public MusicFestival(String eventName,
                         java.time.LocalDate eventDate,
                         String venue,
                         String address,
                         double ticketPrice,
                         String lineUp,
                         int duration) {

        super(eventName, eventDate, venue, address, ticketPrice);

        this.lineUp = lineUp;
        this.duration = duration;
    }

    public String getLineUp() {
        return lineUp;
    }

    public void setLineUp(String lineUp) {
        this.lineUp = lineUp;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String getEventType() {
        return "Music Festival";
    }
}

