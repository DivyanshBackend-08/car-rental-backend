package com.carrental.car_rental.Service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.carrental.car_rental.DTO.LoginRequest;
import com.carrental.car_rental.DTO.LoginResponse;
import com.carrental.car_rental.DTO.RegisterRequest;
import com.carrental.car_rental.Entity.User;
import com.carrental.car_rental.Exception.BadRequestException;
import com.carrental.car_rental.Repository.UserRepository;
import com.carrental.car_rental.Security.JwtUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService 
{
        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;
        private final AuthenticationManager authenticationManager;
        private final JwtUtils jwtUtils;

        public String register(RegisterRequest request) 
        {
                if (userRepository.existsByEmail(request.getEmail())) 
                {
                        throw new BadRequestException("Email '" + request.getEmail() + "' is already registered");
                }

                User user = User.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .password(passwordEncoder.encode(request.getPassword())) // bcrypt hash
                        .role(request.getRole())
                        .build();

                userRepository.save(user);

                return request.getRole().name().equals("CUSTOMER")
                                ? "Customer registered successfully"
                                : "Agency registered successfully";
        }


        public LoginResponse login(LoginRequest request) 
        {
                authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(
                                                request.getEmail(),
                                                request.getPassword()));

                User user = userRepository.findByEmail(request.getEmail())
                                .orElseThrow(() -> new BadRequestException("User not found"));

                // Generate JWT
                String token = jwtUtils.generateToken(user.getEmail());

                return LoginResponse.builder()
                                .token(token)
                                .userId(user.getId())
                                .name(user.getName())
                                .email(user.getEmail())
                                .role(user.getRole())
                                .build();
        }
}
