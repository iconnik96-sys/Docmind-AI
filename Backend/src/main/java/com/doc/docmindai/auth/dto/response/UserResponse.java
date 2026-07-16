package com.doc.docmindai.auth.dto.response;


import com.doc.docmindai.auth.enums.Role;
import jakarta.persistence.Entity;
import lombok.Data;

@Data

public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private String profileImage;
    private Role role;
}
