package org.hrd.api_exception.service.implement;

import lombok.RequiredArgsConstructor;
import org.hrd.api_exception.exception.NotFoundException;
import org.hrd.api_exception.model.Event;
import org.hrd.api_exception.model.Request.EventRequest;
import org.hrd.api_exception.model.Venue;
import org.hrd.api_exception.repository.EventRepository;
import org.hrd.api_exception.service.EventService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepo;

    @Override
    public List<Event> getAllEvents() {
        return eventRepo.findAllEvents();
    }

    @Override
    public Event getEventById(Integer eventId) {
        Event event = eventRepo.findEventById(eventId);
        if (event == null) {
            throw new NotFoundException("Event with id "+ eventId +" not found");
        }
        return event;
    }

    @Override
    public Event addEvent(EventRequest eventRequest) {

        return eventRepo.saveEvent(eventRequest);
    }

    @Override
    public Event updateEvent(Integer eventId, EventRequest eventRequest) {
        Event event =  eventRepo.findEventById(eventId);
        if (event == null) {
            throw new NotFoundException("Event with id "+ eventId +" not found");
        }
        eventRepo.updateEventById(eventId, eventRequest);

        return eventRepo.findEventById(eventId);
    }

    @Override
    public void deleteEvent(Integer eventId) {
        int event = eventRepo.deleteEventById(eventId);
        if (event == 0) {
            throw new NotFoundException("Event with id "+ eventId +" not found");
        }
    }
}
