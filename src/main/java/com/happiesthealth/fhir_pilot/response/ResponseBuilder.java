package com.happiesthealth.fhir_pilot.response;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

public class ResponseBuilder {
    public static ResponseEntity<ApiResponse> success(Integer code,
                                                      String message, Object data) {
        ApiResponse response = new ApiResponse("SUCCESS", code, message, data);
        HttpHeaders headers = getHttpHeaders();
        return new ResponseEntity<>(response, headers, code);
    }

    public static ResponseEntity<ApiResponse> failure(Integer code,
                                                      String message, Object data) {
        ApiResponse response = new ApiResponse("FAILURE", code, message, data);
        HttpHeaders headers = getHttpHeaders();
        return new ResponseEntity<>(response, headers, code);
    }

    private static HttpHeaders getHttpHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }
}
