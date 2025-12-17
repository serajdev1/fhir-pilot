package com.happiesthealth.fhir_pilot.controller;

import com.happiesthealth.fhir_pilot.request.DoctorProfileDTO;
import com.happiesthealth.fhir_pilot.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("fhir-pilot/doctor")
@RequiredArgsConstructor
@Slf4j
@Validated
public class DoctorProfileController {

    @PostMapping
    public ResponseEntity<ApiResponse> createDoctor(@Valid DoctorProfileDTO doctorProfileDTO) {
        return null;
    }
}
