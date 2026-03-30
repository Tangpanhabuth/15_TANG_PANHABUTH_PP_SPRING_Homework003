package org.hrd.api_exception.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse <t>{

    private Instant timestamp;
    private String message;
    private String status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private t payload;

    public ApiResponse(String message, String status, t payload) {


        this.message = message;
        this.status = status;
        this.payload = payload;


    }


}
