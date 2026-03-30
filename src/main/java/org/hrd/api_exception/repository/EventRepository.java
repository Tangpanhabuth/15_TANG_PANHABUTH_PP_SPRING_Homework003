package org.hrd.api_exception.repository;

import org.apache.ibatis.annotations.*;
import org.hrd.api_exception.model.Event;
import org.hrd.api_exception.model.Request.EventRequest;

import java.util.List;

@Mapper
public interface EventRepository {

    @Results(id = "eventMapper", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venue", column = "venue_id",
            one = @One(select = "org.hrd.api_exception.repository.VenueRepository.findVenueById")
            ),
            @Result(property = "attendees", column = "event_id",
                    many = @Many(select = "org.hrd.api_exception.repository.AttendeeRepository.findByEventId")
            )

    })
    @Select("""
    SELECT * FROM events ;
    """)
    List<Event> findAllEvents();

    @ResultMap("eventMapper")
    @Select("""
    SELECT * FROM events where event_id = #{eventId}
    """)
    Event findEventById(@Param("eventId") Integer eventId);

    @ResultMap("eventMapper")
    @Select("""
    INSERT INTO events(event_name, event_date, venue_id)
    VALUES (#{req.eventName}, #{req.eventDate}, #{req.venueId})
    RETURNING *
    """)
    Event saveEvent(@Param("req") EventRequest eventRequest);

    @ResultMap("eventMapper")
    @Delete("""
    DELETE FROM events
    WHERE event_id = #{eventId}
    """)
    int deleteEventById(Integer eventId);

    @ResultMap("eventMapper")
    @Select("""
    UPDATE events
    SET event_name = #{req.eventName},
        event_date = #{req.eventDate},
        venue_id = #{req.venueId}
    WHERE event_id = #{eventId}
    RETURNING *
    """)
    Event updateEventById(Integer eventId,@Param("req") EventRequest eventRequest);
}
