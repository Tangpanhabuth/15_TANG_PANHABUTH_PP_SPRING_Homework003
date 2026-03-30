package org.hrd.api_exception.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@AllArgsConstructor
//@NoArgsConstructor
public class Venue {

    private Integer venueId;
    private String venueName;
    private String location;

//    public Integer getVenueId() {
//        return venueId;
//    }
//
//    public void setVenueId(Integer venueId) {
//        this.venueId = venueId;
//    }
//
//    public String getVenueName() {
//        return venueName;
//    }
//
//    public void setVenueName(String venueName) {
//        this.venueName = venueName;
//    }
//
//    public String getLocation() {
//        return location;
//    }
//
//    public void setLocation(String location) {
//        this.location = location;
//    }

    public Venue(String location, String venueName, Integer venueId) {
        this.location = location;
        this.venueName = venueName;
        this.venueId = venueId;
    }
    public Venue() {}
}
