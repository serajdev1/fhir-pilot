package com.happiesthealth.fhir_pilot.exception;

import com.happiesthealth.fhir_pilot.response.ApiResponse;
import com.happiesthealth.fhir_pilot.response.ResponseBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleException(Exception ex) {
        log.error("Exception occurred: {} ", ex.getMessage());
        return ResponseBuilder.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage(), null);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse> handleNotFoundException(NotFoundException ex) {
        log.error("Not found exception occurred: {} ", ex.getMessage());
        return ResponseBuilder.failure(HttpStatus.NOT_FOUND.value(), ex.getMessage(), null);
    }

    @Override
    public ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                               HttpHeaders headers, HttpStatusCode status,
                                                               WebRequest request) {
        log.error("MethodArgumentNotValid Exception occurred: {}", ex.getMessage());

        List<String> errorMessages = ex.getBindingResult().getAllErrors().stream()
                .map(error -> {
                    String fullFieldName = ((FieldError) error).getField();
                    String simplifiedFieldName = fullFieldName.replaceAll(".*\\.", "");
                    String errorMessage = error.getDefaultMessage();
                    return simplifiedFieldName + " " + errorMessage;
                })
                .collect(Collectors.toList());

        String joinedMessage = String.join("; ", errorMessages);

        ApiResponse response = new ApiResponse("FAILURE", HttpStatus.BAD_REQUEST.value(), joinedMessage, null);
        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);

        return new ResponseEntity<>(response, responseHeaders, HttpStatus.BAD_REQUEST);
    }
}
