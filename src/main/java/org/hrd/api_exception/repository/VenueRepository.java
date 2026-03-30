package org.hrd.api_exception.repository;

import org.apache.ibatis.annotations.*;
import org.hrd.api_exception.model.Request.VenueRequest;
import org.hrd.api_exception.model.Venue;

import java.util.List;

@Mapper
public interface VenueRepository {

    @Results(id = "venueMapper", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name"),
            @Result(property = "location", column = "location"),
    })
    @Select("SELECT * FROM venues")
    List<Venue> findAllVenue();

    @ResultMap("venueMapper")
    @Select("""
        SELECT * FROM venues
        WHERE venue_id = #{venueId};
        """)
     Venue findVenueById(Integer venueId);

    @ResultMap("venueMapper")
    @Select("""
    INSERT INTO venues(venue_name, location) values (#{req.venueName}, #{req.location}) RETURNING *;
    """)
    Venue addVenue(@Param("req") VenueRequest venueRequest);

    @ResultMap("venueMapper")
    @Select("""
        UPDATE venues SET
        venue_name = #{req.venueName},
        location = #{req.location}
                  WHERE venue_id = #{id}
    RETURNING *
    """)
    Venue updateVenues(@Param("id")Integer venueId,@Param("req") VenueRequest venueRequest);

    @ResultMap("venueMapper")
    @Delete("""
        DELETE FROM venues WHERE venue_id = #{id}
        """)
    int removeVenue(@Param("id") Integer id);
}
