package org.hrd.api_exception.model.Request;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class EventRequest {
    private String eventName;
    private LocalDate eventDate;
    private Integer venueId;
    private List<Integer> attendeeId;

    public EventRequest(String eventName, LocalDate eventDate, Integer venueId, List<Integer> attendeeId) {
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.venueId = venueId;
        this.attendeeId = attendeeId;
    }

    public EventRequest() {}
}
