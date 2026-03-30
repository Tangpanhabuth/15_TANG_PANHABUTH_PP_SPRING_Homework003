package org.hrd.api_exception.controller;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.hrd.api_exception.model.ApiResponse;
import org.hrd.api_exception.model.Request.VenueRequest;
import org.hrd.api_exception.model.Venue;
import org.hrd.api_exception.service.implement.VenueServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/venues")
@RequiredArgsConstructor
@Validated
public class VenueController {

private final VenueServiceImpl venueImp;

@GetMapping
    public ResponseEntity<ApiResponse<List<Venue>>> getAllVenues() {

    List <Venue> allVenues = venueImp.getAllVenues();
    return ResponseEntity.status(HttpStatus.OK).body(
            ApiResponse.<List<Venue>>builder()
                    .timestamp(Instant.now())
                    .message("GET ALL VENUS SUCCESS")
                    .status("OK")
                    .payload(allVenues)
                    .build()
    );
}

@GetMapping("/{venueId}")
    public ResponseEntity<ApiResponse<Venue>> getVenue(@Valid @PathVariable Integer venueId) {
        Venue venue = venueImp.getVenueById(venueId);
    return ResponseEntity.status(HttpStatus.OK).body(
            ApiResponse.<Venue>builder()
                    .timestamp(Instant.now())
                    .message("Retrieved venue with id "+venueId+" successfully")
                    .status("OK")
                    .payload(venue)
                    .build()
    );
}

@PostMapping
    public ResponseEntity<ApiResponse<Venue>> createVenue(@Valid @RequestBody VenueRequest venueRequest) {
    Venue venue =  venueImp.addVenue(venueRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.<Venue>builder()
                    .timestamp(Instant.now())
                    .message("Retrieved venue successfully")
                    .status("CREATED")
                    .payload(venue)
                    .build()
    );
}

@PutMapping("/{venueId}")
    public ResponseEntity<ApiResponse<Venue>> updateById(@Valid @PathVariable Integer venueId, @Valid @RequestBody VenueRequest venueRequest) {
    Venue venue =  venueImp.updateVenue(venueId, venueRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.<Venue>builder()
                    .timestamp(Instant.now())
                    .message("Update venue successfully")
                    .status("UPDATED")
                    .payload(venue)
                    .build()
    );
}

    @DeleteMapping("/{venueId}")
    public ResponseEntity<Void> deleteVenue( @PathVariable @Positive(message = "ID must be positive") Integer venueId) {
        venueImp.deleteVenue(venueId);
        return ResponseEntity.noContent().build();
    }

}
