package com.example.leave_management.dto;

import com.example.leave_management.Entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {
  private String name;
    private String email;
    private String password;
    private Role role;
}
