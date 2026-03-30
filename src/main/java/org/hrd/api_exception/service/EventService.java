package org.hrd.api_exception.service;


import org.hrd.api_exception.model.Event;
import org.hrd.api_exception.model.Request.EventRequest;
import org.hrd.api_exception.model.Request.VenueRequest;
import org.hrd.api_exception.model.Venue;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EventService {

    List<Event> getAllEvents();
    Event getEventById(Integer eventId);
    Event addEvent(EventRequest eventRequest);
    Event updateEvent(Integer eventId ,EventRequest eventRequest);
    void deleteEvent(Integer eventId);


}
