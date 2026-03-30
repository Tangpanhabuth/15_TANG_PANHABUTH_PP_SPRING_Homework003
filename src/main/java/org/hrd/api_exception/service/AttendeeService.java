package org.hrd.api_exception.service;

import org.hrd.api_exception.model.Attendee;
import org.hrd.api_exception.model.Request.AttendeeRequest;

import java.util.List;

public interface AttendeeService {


    List<Attendee> getAllAttendees();
    Attendee getAttendeeById(Integer attendeeId);
    Attendee createAttendee(AttendeeRequest attendeeRequest);
    Attendee updateAttendee(Integer attendeeId, AttendeeRequest attendeeRequest);
    void deleteAttendee(Integer attendeeId);

}