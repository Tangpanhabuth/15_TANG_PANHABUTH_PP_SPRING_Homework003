package org.hrd.api_exception.service;

import org.hrd.api_exception.model.Request.VenueRequest;
import org.hrd.api_exception.model.Venue;

import java.util.List;

public interface VenueService {


    List<Venue> getAllVenues();
    Venue getVenueById(Integer venueId);
    Venue addVenue(VenueRequest venueRequest);
    Venue updateVenue(Integer venueId ,VenueRequest venueRequest);
    void deleteVenue(Integer venueId);


}
