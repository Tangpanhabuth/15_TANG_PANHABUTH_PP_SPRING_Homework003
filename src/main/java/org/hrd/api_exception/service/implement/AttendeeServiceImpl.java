package org.hrd.api_exception.service.implement;

import lombok.RequiredArgsConstructor;
import org.hrd.api_exception.exception.NotFoundException;
import org.hrd.api_exception.model.Attendee;
import org.hrd.api_exception.model.Request.AttendeeRequest;
import org.hrd.api_exception.repository.AttendeeRepository;
import org.hrd.api_exception.service.AttendeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {
    private final AttendeeRepository attendeeRepo;

    @Override
    public List<Attendee> getAllAttendees() {
        return attendeeRepo.findAllAttendee();
    }

    @Override
    public Attendee getAttendeeById(Integer attendeeId) {
        Attendee attendee = attendeeRepo.findAttendeeById(attendeeId);
        if (attendee == null) {
            throw new NotFoundException("Attendee with id "+attendeeId+" found");
        }
        return attendee;
    }

    @Override
    public Attendee createAttendee(AttendeeRequest attendeeRequest) {
        return attendeeRepo.saveAttendee(attendeeRequest);
    }

    @Override
    public Attendee updateAttendee(Integer attendeeId, AttendeeRequest attendeeRequest) {

        Attendee existing = attendeeRepo.findAttendeeById(attendeeId);
        if (existing == null) {
            throw new NotFoundException("Attendee with id " + attendeeId + " not found");
        }
        attendeeRepo.updateAttendee(attendeeId, attendeeRequest);
        return attendeeRepo.findAttendeeById(attendeeId);
    }

    @Override
    public void deleteAttendee(Integer attendeeId) {
        int event = attendeeRepo.removeAttendeeById(attendeeId);
        if (event == 0) {
            throw new NotFoundException("Attendee with id "+ attendeeId +" not found");
        }
    }
}
