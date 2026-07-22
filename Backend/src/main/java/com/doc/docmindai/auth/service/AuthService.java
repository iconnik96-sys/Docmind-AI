package com.doc.docmindai.auth.service;

import com.doc.docmindai.auth.dto.request.RegisterRequest;
import com.doc.docmindai.auth.dto.response.UserResponse;
import com.doc.docmindai.auth.entity.User;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import com.doc.docmindai.auth.enums.Role;
import com.doc.docmindai.auth.repository.UserRepository;
import com.doc.docmindai.auth.security.JwtService;
import com.doc.docmindai.exception.EmailAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.doc.docmindai.auth.dto.request.LoginRequest;
import com.doc.docmindai.auth.dto.response.LoginResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public UserResponse register(RegisterRequest registerRequest){
       if (userRepository.existsByEmail(registerRequest.getEmail())){
           throw  new EmailAlreadyExistsException("Email already exists");
       }

       String encodedPassword = passwordEncoder.encode(registerRequest.getPassword());

        User user = User.builder()
                .fullName(registerRequest.getFullName())
                .email(registerRequest.getEmail())
                .password(encodedPassword)
                .role(Role.USER)
                .isEnabled(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setFullName(savedUser.getFullName());
        response.setId(savedUser.getId());
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole());

        return response;
    }

    public LoginResponse login(LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String token = jwtService.generateToken(userDetails);

        return LoginResponse.builder()
                .token(token)
                .build();
    }

}
