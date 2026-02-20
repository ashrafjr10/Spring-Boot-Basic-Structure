package com.quiz.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.quiz.constants.RegexPatterns;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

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
    @JsonIgnore
    private String password;

    @JsonIgnore
    private String refreshToken;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getUsername() {
        return email;
    }
}
