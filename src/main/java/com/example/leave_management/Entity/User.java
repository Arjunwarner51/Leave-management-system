package com.example.leave_management.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;

    private  String name;

    @Column(unique = true,nullable = false)
    private String email;

    private String password;


    @Enumerated(EnumType.STRING)
    private Role role;


}
