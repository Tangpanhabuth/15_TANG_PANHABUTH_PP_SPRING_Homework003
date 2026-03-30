package org.hrd.api_exception.repository;

import org.apache.ibatis.annotations.*;
import org.hrd.api_exception.model.Attendee;
import org.hrd.api_exception.model.Event;

import java.util.List;

@Mapper
public interface EventAttendeeRepository {

    @Results(id = "eventMapper", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venue", column = "venue_id",
                    one = @One(select = "org.hrd.api_exception.repository.VenueRepository.findVenueById")
            )
    })
    @Select("""
    SELECT * FROM events e
    INNER JOIN event_attendee ea
    on e.event_id = ea.event_id
    WHERE ea.attendee_id = #{attendeeId};
    """)
    List<Event> findAllEvents(@Param("attendeeId")Integer attendeeId);

    @ResultMap("eventMapper")
    @Select("""
        INSERT INTO event_attendee(attendee_id, event_id) 
        VALUES (#{attendeeId}, #{eventId})
        RETURNING *
        """)
    void insertAttendee(@Param("attendeeId")Integer attendeeId, @Param("eventId")Integer eventId);
}
