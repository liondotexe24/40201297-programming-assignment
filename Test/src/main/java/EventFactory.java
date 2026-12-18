/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nnasreen
 */

import java.time.LocalDate;

public class EventFactory {

    // Factory method
    public static Event createEvent(
            String eventType,
            String eventName,
            LocalDate eventDate,
            String venue,
            String address,
            double ticketPrice,
            String detail1,
            String detail2) {

        // Create a Concert object
        if (eventType.equalsIgnoreCase("Concert")) {

            return new Concert(
                eventName,
                eventDate,
                venue,
                address,
                ticketPrice,
                detail1,
                detail2
            );
        }

        // Create a MusicFestival object
        else if (eventType.equalsIgnoreCase("Music Festival")) {

            return new MusicFestival(
                eventName,
                eventDate,
                venue,
                address,
                ticketPrice,
                detail1,
                Integer.parseInt(detail2)
            );
        }

        // Create a Musical object
        else if (eventType.equalsIgnoreCase("Musical")) {

            return new Musical(
                eventName,
                eventDate,
                venue,
                address,
                ticketPrice,
                detail1,
                detail2
            );
        }

        // Invalid event type
        else {

            throw new IllegalArgumentException(
                "Invalid event type selected."
            );
        }
    }
}

