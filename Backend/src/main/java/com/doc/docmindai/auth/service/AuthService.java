package com.doc.docmindai.auth.service;

import com.doc.docmindai.auth.dto.request.RegisterRequest;
import com.doc.docmindai.auth.dto.response.UserResponse;
import com.doc.docmindai.auth.entity.User;
import com.doc.docmindai.auth.enums.Role;
import com.doc.docmindai.auth.repository.UserRepository;
import com.doc.docmindai.exception.EmailAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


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
                .build();

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setFullName(savedUser.getFullName());
        response.setId(savedUser.getId());
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole());

        return response;
    }
}
