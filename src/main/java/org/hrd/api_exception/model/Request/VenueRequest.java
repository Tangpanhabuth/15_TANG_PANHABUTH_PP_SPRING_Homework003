package org.hrd.api_exception.model.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class VenueRequest {

    @NotBlank(message = "Venue name is required")
    @Size(min = 3, max = 20, message = "Venue name must be between 3 and 20 characters")
    private String venueName;
    @NotBlank(message = "Venue Location is required")
    @Size(min = 3, max = 20, message = "Venue name must be between 3 and 20 characters")
    private String location;


    public VenueRequest(String venueName, String location) {
        this.venueName = venueName;
        this.location = location;
    }
    public VenueRequest() {}
}
