package com.quiz.dto;

import com.quiz.constants.AppConstants;
import com.quiz.constants.RegexPatterns;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginRequestDTO {
    @NotBlank(message = "Email or Phone is required")
    @Pattern(regexp = RegexPatterns.REGEX_MOBILE + "|" + RegexPatterns.REGEX_EMAIL, message = AppConstants.MESSAGE_INVALID_OTP)
    private String emailOrPhone;

    @NotBlank(message = "Password is required")
    @Pattern(regexp = RegexPatterns.REGEX_PASSWORD, message = "Password must contain at least 8 characters, one uppercase letter, one lowercase letter, one digit, and one special character")
    private String password;
}
