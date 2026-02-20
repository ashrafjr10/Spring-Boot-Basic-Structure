package com.quiz.repository;

import com.quiz.constants.AppConstants;
import com.quiz.constants.RegexPatterns;
import com.quiz.model.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(@NotNull(message = "Email ID is required") @NotBlank(message = "Email ID is required") @Pattern( regexp = RegexPatterns.REGEX_EMAIL, message = "Invalid email format") String email);

    boolean existsByMobileNumber(@NotNull(message = "Mobile Number is required") @NotBlank(message = "Mobile Number is required") @Pattern(regexp = RegexPatterns.REGEX_MOBILE, message = "Mobile number must start with '+91' followed by exactly 10 digits") String mobileNumber);

    @Query("SELECT u FROM User u WHERE u.email = :emailOrPhone OR u.mobileNumber = :emailOrPhone")
    Optional<User> findByEmailOrMobileNumber(String emailOrPhone);

    @Query("SELECT u FROM User u WHERE u.email = :emailOrPhone OR u.mobileNumber = :emailOrPhone")
    Optional<UserDetails> findByEmailOrMobileNumberForUserDetails(String emailOrPhone);
}
