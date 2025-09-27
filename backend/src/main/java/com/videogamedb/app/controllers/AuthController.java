package com.videogamedb.app.controllers;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.videogamedb.app.models.User;
import com.videogamedb.app.payload.JwtResponse;
import com.videogamedb.app.payload.LoginRequest;
import com.videogamedb.app.payload.SignUpRequest;
import com.videogamedb.app.repositories.UserRepository;
import com.videogamedb.app.security.JwtTokenProvider;
import com.videogamedb.app.security.UserPrincipal;
import com.videogamedb.app.util.EncryptionUtil;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EncryptionUtil encryptionUtil;

    @Autowired
    private JwtTokenProvider jwtProvider;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        // Encrypt the username for database lookup
        String encryptedUsername = encryptionUtil.encryptField(loginRequest.getUsername());
        User user = userRepository.findByUsernameEnc(encryptedUsername)
                .orElseThrow(() -> new BadCredentialsException("User not found"));

        boolean passwordMatches = encryptionUtil.verifyPassword(
                loginRequest.getPassword(),
                user.getPasswordSalt(),
                user.getPasswordHash());

        if (!passwordMatches) {
            throw new BadCredentialsException("Bad credentials");
        }

        UserPrincipal userPrincipal = UserPrincipal.create(user);
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                userPrincipal, null, userPrincipal.getAuthorities());

        String jwt = jwtProvider.generateToken(authentication);
        String decryptedUsername = encryptionUtil.decryptField(user.getUsernameEnc());

        return ResponseEntity.ok(new JwtResponse(jwt, decryptedUsername));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignUpRequest signUpRequest) {
        // Encrypt username and email for storage
        String encryptedUsername = encryptionUtil.encryptField(signUpRequest.getUsername());
        String encryptedEmail = encryptionUtil.encryptField(signUpRequest.getEmail());

        if (userRepository.existsByUsernameEnc(encryptedUsername)) {
            return ResponseEntity.badRequest().body("Username is already taken!");
        }

        if (userRepository.existsByEmailEnc(encryptedEmail)) {
            return ResponseEntity.badRequest().body("Email is already in use!");
        }

        EncryptionUtil.HashedPassword hashedPassword = encryptionUtil.hashPassword(signUpRequest.getPassword());

        User user = new User();
        user.setUsernameEnc(encryptedUsername);
        user.setUsernameHash(encryptionUtil.hashUsername(signUpRequest.getUsername()));
        user.setEmailEnc(encryptedEmail);
        user.setEmailMasked(maskEmail(signUpRequest.getEmail()));
        user.setFirstNameEnc(encryptionUtil.encryptField(signUpRequest.getFirstName()));
        user.setLastNameEnc(encryptionUtil.encryptField(signUpRequest.getLastName()));
        user.setPasswordHash(hashedPassword.getHash());
        user.setPasswordSalt(hashedPassword.getSalt());
        user.setRole(signUpRequest.getRole() != null ? signUpRequest.getRole() : "USER");
        user.setCreationDate(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User registered successfully");
        response.put("username", signUpRequest.getUsername());

        return ResponseEntity.ok(response);
    }

    private String maskEmail(String email) {
        int atIndex = email.indexOf("@");
        if (atIndex <= 1) {
            return "***" + email.substring(atIndex);
        }
        return email.charAt(0) + "***" + email.substring(atIndex);
    }
}