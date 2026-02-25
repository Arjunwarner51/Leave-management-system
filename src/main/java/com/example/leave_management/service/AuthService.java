package com.example.leave_management.service;

import com.example.leave_management.Entity.User;
import com.example.leave_management.dto.AuthResponse;
import com.example.leave_management.dto.LoginRequest;
import com.example.leave_management.dto.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.leave_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public String register(RegisterRequest request){
        User user=User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

       userRepository.save(user);
        return "User registered successfully";
    }

    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new RuntimeException("user not found"));


      if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
          throw new RuntimeException("invalid password");
      }

      String token =jwtService.generateToken((user.getEmail()));
      return new AuthResponse(token, user.getRole().name());

    }
}
