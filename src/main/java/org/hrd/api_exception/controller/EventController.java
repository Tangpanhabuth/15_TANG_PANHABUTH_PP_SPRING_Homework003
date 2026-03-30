package org.hrd.api_exception.controller;


import jakarta.validation.constraints.Positive;
import org.hrd.api_exception.model.ApiResponse;
import org.hrd.api_exception.model.Request.EventRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hrd.api_exception.model.Event;
import org.hrd.api_exception.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/event")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Event>>> getEvent() {
        List<Event> events = eventService.getAllEvents();
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<List<Event>>builder()
                        .timestamp(Instant.now())
                        .message("GET ALL EVENT SUCCESS")
                        .status("OK")
                        .payload(events)
                        .build()
        );
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<ApiResponse<Event>> getEventById(@PathVariable @Positive(message = "ID cannot negative") Integer eventId) {
       Event event = eventService.getEventById(eventId);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<Event>builder()
                        .timestamp(Instant.now())
                        .message("GET EVENT ID "+eventId+" SUCCESS")
                        .status("OK")
                        .payload(event)
                        .build()
        );

    }

    @PostMapping
    public  ResponseEntity<ApiResponse<Event>> createEvent(@Valid @RequestBody EventRequest eventRequest) {
        Event event = eventService.addEvent(eventRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<Event>builder()
                        .timestamp(Instant.now())
                        .message("Retrieved EVENT successfully")
                        .status("OK")
                        .payload(event)
                        .build()
        );
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<ApiResponse<Event>> updateEvent(@PathVariable @Positive(message = "ID cannot negative") Integer eventId, @RequestBody EventRequest eventRequest) {
        Event event = eventService.updateEvent(eventId, eventRequest);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<Event>builder()
                        .timestamp(Instant.now())
                        .message("UPDATE EVENT successfully")
                        .status("UPDATED")
                        .payload(event)
                        .build()
        );
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Integer eventId) {
        eventService.deleteEvent(eventId);
        return ResponseEntity.noContent().build();
    }

}
