package com.doc.docmindai.auth.dto.request;

import jakarta.persistence.Entity;
import lombok.Data;


@Data
public class RegisterRequest {

    private String fullName;
    private String email;
    private String password;
}
