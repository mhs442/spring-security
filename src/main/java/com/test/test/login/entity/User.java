package com.test.test.login.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Entity(name = "users")
@Getter @ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id @GeneratedValue
    private Long id;
    @Column(unique = true)
    private String email;
    @Column
    private String username;
    @Column
    private String password;
    @Column
    private String role;
    @Column
    private int age;
}
