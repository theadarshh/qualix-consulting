package com.qualix.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "admin_users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AdminUser extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(length = 100)
    private String fullName;

    @Column(length = 20)
    @Builder.Default
    private String role = "ADMIN";

    @Builder.Default
    private Boolean active = true;
}
