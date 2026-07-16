package com.doc.docmindai.auth.entity;

import com.doc.docmindai.auth.enums.Role;
import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
@Entity
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long     id;

    private String fullName;

    @Column(unique = true,nullable = false,length = 255)
    private String email;

    @Column(nullable = false)
    private  String password;

    private  String profileImage;

    private boolean isEnabled;
    @Enumerated(EnumType.STRING)
    private Role role;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;


}
