package com.project.IRCTC.entity;

import com.project.IRCTC.enums.UserRole;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    private String phone;

    private LocalDateTime createdAt;

    private UserRole userRole = UserRole.ROLE_NORMAL;

    @OneToMany(mappedBy = "user")
    private List<Booking> bookings;
}
