package org.hrd.api_exception.service.implement;

import lombok.RequiredArgsConstructor;
import org.hrd.api_exception.exception.NotFoundException;
import org.hrd.api_exception.model.Request.VenueRequest;
import org.hrd.api_exception.model.Venue;
import org.hrd.api_exception.repository.VenueRepository;
import org.hrd.api_exception.service.VenueService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepo;

    @Override
    public List<Venue> getAllVenues() {
        return venueRepo.findAllVenue();
    }

    @Override
    public Venue getVenueById(Integer venueId) {

        Venue venue = venueRepo.findVenueById(venueId);
        if (venue == null) {
            throw new NotFoundException("Venue with id " + venueId + " not found");
        }
        return venue;
    }

    @Override
    public Venue addVenue(VenueRequest venueRequest) {
        return venueRepo.addVenue(venueRequest);
    }

    @Override
    public Venue updateVenue(Integer venueId, VenueRequest venueRequest) {
        Venue venue = venueRepo.findVenueById(venueId);
        if (venue == null) {
            throw new NotFoundException("Venue with id " + venueId + " not found");
        }
        venueRepo.updateVenues(venueId, venueRequest);
        return venueRepo.findVenueById(venueId);
    }

    @Override
    public void deleteVenue(Integer venueId) {
        int result = venueRepo.removeVenue(venueId);

        if (result == 0) {
            throw new NotFoundException("Venue with id " + venueId + " not found");
            }

    }
}
