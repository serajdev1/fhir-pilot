package com.happiesthealth.fhir_pilot.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class DoctorProfileDTO {

    @NotNull
    @Valid
    private Demographics demographics;

    @NotNull
    @Valid
    private ContactInformation contactInformation;

    @NotNull
    @Valid
    private LicenseAndRegistration licenseAndRegistration;

    @NotNull
    @Valid
    private DepartmentAndSpecialty departmentAndSpecialty;

    @NotNull
    @Valid
    private Clinic clinic;

    @Data
    public static class Demographics {

        @NotBlank
        private String doctorCode;

        @NotBlank
        private String hprId;

        @NotBlank
        private String firstName;

        @NotBlank
        private String lastName;

        @NotBlank
        private String gender;

        @Size(max = 1000)
        private String about;

        @NotNull
        @Valid
        private Photo photo;
    }

    @Data
    public static class Photo {

        @NotBlank
        private String contentType;

        @NotBlank
        private String base64Data;
    }

    @Data
    public static class ContactInformation {

        @NotBlank
        @Email
        private String emailId;

        @NotBlank
        @Pattern(
                regexp = "^[+]?[0-9\\-]{10,15}$",
                message = "Invalid mobile number"
        )
        private String mobileNumber;

        @Pattern(
                regexp = "^[+]?[0-9\\-]{10,15}$",
                message = "Invalid secretary mobile number"
        )
        private String secretaryMobileNumber;
    }

    @Data
    public static class LicenseAndRegistration {

        @NotBlank
        private String licenseNumber;

        @NotBlank
        private String medicalCouncilName;
    }

    @Data
    public static class DepartmentAndSpecialty {

        @NotBlank
        private String medicalDepartment;

        @NotBlank
        private String medicalSpecialty;
    }

    @Data
    public static class Clinic {

        @NotBlank
        private String name;

        @NotBlank
        private String addressLine1;

        private String addressLine2;

        @NotBlank
        private String city;

        @NotBlank
        private String state;

        @NotBlank
        @Pattern(regexp = "^[0-9]{6}$", message = "Invalid PIN code")
        private String pinCode;

        @NotBlank
        @Pattern(
                regexp = "^(http|https)://.*$",
                message = "Invalid Google Map URL"
        )
        private String googleMapLink;

        @NotNull
        @DecimalMin(value = "-90.0")
        @DecimalMax(value = "90.0")
        private Double latitude;

        @NotNull
        @DecimalMin(value = "-180.0")
        @DecimalMax(value = "180.0")
        private Double longitude;
    }
}