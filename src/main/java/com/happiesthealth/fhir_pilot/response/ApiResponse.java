package com.happiesthealth.fhir_pilot.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse {

    public ApiResponse(String apiStatus, Integer code, String message, Object data) {
        this.apiStatus = apiStatus;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    private String apiStatus;
    private Integer code;
    private String message;

    @JsonFormat(pattern = "HH:mm:ss dd-MM-yyyy")
    private LocalDateTime timestamp = LocalDateTime.now();

    private Object data;
}
