// Purpose: REST controller for handling authentication endpoints (register, login, and refresh token). Uses builder for TokenResponse creation.
package com.example.authsystem.controller;

import com.example.authsystem.dto.LoginRequest;
import com.example.authsystem.dto.RegisterRequest;
import com.example.authsystem.dto.LoginResponseDTO;
import com.example.authsystem.entity.RefreshToken;
import com.example.authsystem.entity.User;
import com.example.authsystem.service.RefreshTokenService;
import com.example.authsystem.service.UserService;
import com.example.authsystem.config.JwtTokenProvider;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private UserService userService;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.registerUser(request.getUsername(), request.getPassword());
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        String accessToken = tokenProvider.generateAccessToken(authentication);
        String refreshToken = tokenProvider.generateRefreshToken(request.getUsername());
        UserDetails userDetails = userService.loadUserByUsername(request.getUsername());
        User user = (User) userDetails; // Cast UserDetails to User to access getId()
        refreshTokenService.deleteByUserId(user.getId());
        refreshTokenService.createRefreshToken(user.getId());
        return ResponseEntity.ok(LoginResponseDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build());
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDTO> refreshToken(@RequestBody String refreshToken) {
        RefreshToken token = refreshTokenService.verifyRefreshToken(refreshToken);
        String accessToken = tokenProvider.generateAccessToken(
                new UsernamePasswordAuthenticationToken(token.getUser().getUsername(), null, token.getUser().getAuthorities()));
        String newRefreshToken = tokenProvider.generateRefreshToken(token.getUser().getUsername());
        refreshTokenService.deleteByUserId(token.getUser().getId());
        refreshTokenService.createRefreshToken(token.getUser().getId());
        return ResponseEntity.ok(LoginResponseDTO.builder()
                .accessToken(accessToken)
                .refreshToken(newRefreshToken)
                .build());
    }

    @GetMapping("/me")
    public ResponseEntity<String> getCurrentUser(Authentication authentication) {

        return ResponseEntity.ok("Abishek Tiwari");
    }

    // post api name as ( 'abishek-post")
    @PostMapping("/abishek-post")
    public ResponseEntity<String> abishekPost(@RequestBody String requestBody){
        return ResponseEntity.ok(requestBody);
    }
}