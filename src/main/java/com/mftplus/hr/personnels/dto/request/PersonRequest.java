package com.mftplus.hr.personnels.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO دریافت اطلاعات هویتی و تماس شخص.
 */
@Schema(description = "درخواست ایجاد یا ویرایش اطلاعات شخص")
public record PersonRequest(

        @NotBlank(message = "First name is required")
        @Size(max = 50, message = "First name must not exceed 50 characters")
        @Schema(example = "Ali")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 50, message = "Last name must not exceed 50 characters")
        @Schema(example = "Ahmadi")
        String lastName,

        @NotBlank(message = "National code is required")
        @Size(max = 20, message = "National code must not exceed 20 characters")
        @Schema(example = "1234567890")
        String nationalCode,

        @Past(message = "Birth date must be in the past")
        @Schema(example = "2000-05-15")
        LocalDate birthDate,

        @Size(max = 20, message = "Mobile must not exceed 20 characters")
        @Schema(example = "09123456789")
        String mobile,

        @Email(message = "Email must be valid")
        @Size(max = 100, message = "Email must not exceed 100 characters")
        @Schema(example = "ali@example.com")
        String email,

        @Size(max = 500, message = "Address must not exceed 500 characters")
        @Schema(example = "Tehran, Iran")
        String address

) {
}