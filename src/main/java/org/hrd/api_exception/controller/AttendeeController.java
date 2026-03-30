package org.hrd.api_exception.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hrd.api_exception.model.ApiResponse;
import org.hrd.api_exception.model.Attendee;
import org.hrd.api_exception.model.Event;
import org.hrd.api_exception.model.Request.AttendeeRequest;
import org.hrd.api_exception.service.AttendeeService;
import org.hrd.api_exception.service.implement.AttendeeServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/attendee")
@RequiredArgsConstructor
public class AttendeeController {
    private final AttendeeServiceImpl attendeeImp;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Attendee>>> getAllAttendees() {
        List<Attendee> attendees = attendeeImp.getAllAttendees();
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<List<Attendee>>builder()
                        .timestamp(Instant.now())
                        .message("GET ALL ATTENDEE SUCCESS")
                        .status("OK")
                        .payload(attendees)
                        .build()
        );
    }

    @GetMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> getAttendeeById(@Valid @PathVariable Integer attendeeId) {
        Attendee attendees = attendeeImp.getAttendeeById(attendeeId);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<Attendee>builder()
                        .timestamp(Instant.now())
                        .message("GET ALL ATTENDEE ID "+attendeeId+" SUCCESS")
                        .status("OK")
                        .payload(attendees)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Attendee>> creteAttendee(@Valid @RequestBody AttendeeRequest attendeeRequest) {
        Attendee attendees = attendeeImp.createAttendee(attendeeRequest);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<Attendee>builder()
                        .timestamp(Instant.now())
                        .message("CREATE ATTENDEE SUCCESS")
                        .status("OK")
                        .payload(attendees)
                        .build()
        );
    }

    @PutMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> updateAttendee(@Valid @PathVariable Integer attendeeId ,@RequestBody AttendeeRequest attendeeRequest) {
        Attendee attendees = attendeeImp.updateAttendee(attendeeId,attendeeRequest);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<Attendee>builder()
                        .timestamp(Instant.now())
                        .message("UPDATE ATTENDEE SUCCESS")
                        .status("OK")
                        .payload(attendees)
                        .build()
        );
    }

    @DeleteMapping("/{attendeeId}")
    public ResponseEntity<Void> deleteAttendee(@Valid @PathVariable Integer attendeeId) {
        attendeeImp.deleteAttendee(attendeeId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }



}
