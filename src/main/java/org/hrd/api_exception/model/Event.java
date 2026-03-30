package org.hrd.api_exception.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.List;

@Data
//@AllArgsConstructor
//@NoArgsConstructor
public class Event {
    private String eventId;
    private String eventName;
    private LocalDate eventDate;
    private Venue venue;
    private List<Attendee> attendees;


    public Event(String eventId, String eventName, LocalDate eventDate, Venue venue, List<Attendee> attendees) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.venue = venue;
        this.attendees = attendees;
    }

    public Event() {}
}
