package com.quiz.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.quiz.constants.RegexPatterns;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequestDTO {
    @NotNull(message = "First Name is required")
    @Size(max = 50, message = "First Name should not exceed 50 characters")
    @Pattern(regexp = RegexPatterns.REGEX_LETTERS_AND_SPACES, message = "First Name must contain only letters and spaces")
    private String firstName;

    @NotNull(message = "Last Name is required")
    @Size(max = 50, message = "Last Name should not exceed 50 characters")
    @Pattern(regexp = RegexPatterns.REGEX_LETTERS_AND_SPACES, message = "Last Name must contain only letters and spaces")
    private String lastName;

    @NotNull(message = "Mobile Number is required")
    @NotBlank(message = "Mobile Number is required")
    @Pattern(regexp = RegexPatterns.REGEX_MOBILE, message = "Mobile number must start with '+91' followed by exactly 10 digits")
    private String mobileNumber;

    @NotNull(message = "Email ID is required")
    @NotBlank(message = "Email ID is required")
    @Pattern( regexp = RegexPatterns.REGEX_EMAIL, message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(regexp = RegexPatterns.REGEX_PASSWORD, message = "Password must contain at least 8 characters, one uppercase letter, one lowercase letter, one digit, and one special character")
    private String password;
}
