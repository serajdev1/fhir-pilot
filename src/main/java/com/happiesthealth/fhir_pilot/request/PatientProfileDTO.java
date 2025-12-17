package com.happiesthealth.fhir_pilot.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientProfileDTO {

    @NotNull
    @Valid
    private Demographics demographics;

    @NotNull
    @Valid
    private ContactInformation contactInformation;

    @NotNull
    @Valid
    private Address address;

    @Data
    public static class Demographics {

        @NotBlank
        private String medicalRecordNumber;

        @NotBlank
        private String firstName;

        @NotBlank
        private String lastName;

        @NotBlank
        private String gender;

        @NotNull
        @Past
        private LocalDate dateOfBirth;
    }

    @Data
    public static class ContactInformation {

        @NotBlank
        @Email
        private String personalEmailId;

        @NotBlank
        @Pattern(
                regexp = "^[+]?[0-9\\-]{10,15}$",
                message = "Invalid mobile number"
        )
        private String mobileNumber;

        @Email
        private String workEmailId;

        @Pattern(
                regexp = "^[+]?[0-9\\-]{10,15}$",
                message = "Invalid work phone number"
        )
        private String workPhoneNumber;
    }

    @Data
    public static class Address {

        @NotBlank
        private String line1;

        private String line2;

        @NotBlank
        private String state;

        @NotBlank
        @Pattern(
                regexp = "^[0-9]{6}$",
                message = "Invalid PIN code"
        )
        private String pinCode;

        @NotBlank
        private String country;
    }
}

