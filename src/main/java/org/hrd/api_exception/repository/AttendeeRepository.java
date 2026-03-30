package org.hrd.api_exception.repository;

import org.apache.ibatis.annotations.*;
import org.hrd.api_exception.model.Attendee;
import org.hrd.api_exception.model.Request.AttendeeRequest;

import java.util.List;

@Mapper
public interface AttendeeRepository {
    @Results(id = "attendeeMapper", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email"),

    })
    @Select("""
    SELECT * FROM attendees
    """)
    List<Attendee> findAllAttendee();

    @ResultMap("attendeeMapper")
    @Select("""
    SELECT * FROM attendees
    WHERE attendee_id = #{attendeeId}
    """)
    Attendee findAttendeeById(Integer attendeeId);

    @ResultMap("attendeeMapper")
    @Select("""
        UPDATE attendees SET
        attendee_name = #{req.attendeeName},
        email = #{req.email}
        WHERE attendee_id = #{id}
    """)
    Attendee updateAttendee(@Param("id")Integer attendeeId ,@Param("req")AttendeeRequest attendeeRequest);


    @ResultMap("attendeeMapper")
    @Select("""
    INSERT INTO attendees(attendee_name, email)
    VALUES (#{req.attendeeName}, #{req.email})
    RETURNING *
    """)
    Attendee saveAttendee(@Param("req")AttendeeRequest attendeeRequest);

    @ResultMap("attendeeMapper")
    @Delete("""
    DELETE FROM attendees where attendee_id = #{attendeeId}
    """)
    int removeAttendeeById(Integer attendeeId);

    @ResultMap("attendeeMapper")
    @Select("""
    SELECT a.*
    FROM attendees a
    JOIN event_attendee ea ON a.attendee_id = ea.attendee_id
    WHERE ea.event_id = #{eventId}
    """)
    List<Attendee> findByEventId(@Param("eventId") Integer eventId);
}
