package com.quiz.service;

import com.quiz.constants.AppConstants;
import com.quiz.dto.CommonResponse;
import com.quiz.dto.LoginRequestDTO;
import com.quiz.dto.RegisterRequestDTO;
import com.quiz.model.User;
import com.quiz.repository.UserRepository;
import com.quiz.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;

    public CommonResponse register(@Valid RegisterRequestDTO request) {

        if (userRepository.existsByEmail(request.getEmail()))
            return new CommonResponse(AppConstants.STATUS_BAD_REQUEST, String.format(AppConstants.MESSAGE_EXISTS, "User"));
        if (userRepository.existsByMobileNumber(request.getMobileNumber()))
            return new CommonResponse(AppConstants.STATUS_BAD_REQUEST, String.format(AppConstants.MESSAGE_EXISTS, "User"));


        User user = User.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .mobileNumber(request.getMobileNumber())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        userRepository.save(user);
        return new CommonResponse(AppConstants.STATUS_SUCCESS, String.format(AppConstants.MESSAGE_CREATED, "User"));
    }

    public CommonResponse login(@Valid LoginRequestDTO request) {
        Optional<User> userOptional = userRepository.findByEmailOrMobileNumber(request.getEmailOrPhone());
        if (userOptional.isEmpty())
            return new CommonResponse(AppConstants.STATUS_BAD_REQUEST, String.format(AppConstants.NOT_FOUND, "user"));

        if (!passwordEncoder.matches(request.getPassword(), userOptional.get().getPassword())){
            return new CommonResponse(AppConstants.STATUS_BAD_REQUEST, AppConstants.MESSAGE_PASSWORD_DO_NOT_MATCH);
        }

        String accessToken = jwtService.generateToken(userDetailsService.loadUserByUsername(request.getEmailOrPhone()));
        String refreshToken = jwtService.generateRefreshToken(userDetailsService.loadUserByUsername(request.getEmailOrPhone()));
        userOptional.get().setRefreshToken(refreshToken);
        userRepository.save(userOptional.get());

        Map<String, Object> response = new HashMap<>();
        response.put("accessToken", accessToken);
        response.put("refreshToken", refreshToken);

        return new CommonResponse(AppConstants.STATUS_SUCCESS, AppConstants.MESSAGE_SUCCESS, response);
    }
}
