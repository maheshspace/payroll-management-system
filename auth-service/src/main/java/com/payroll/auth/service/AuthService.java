package com.payroll.auth.service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.payroll.auth.dto.LoginResponse;

@Service
public class AuthService {

    private final JwtEncoder jwtEncoder;

    public AuthService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

	/*
	 * public LoginResponse login(String username, String password) {
	 * 
	 * // Temporary credentials for learning and testing if
	 * (!"admin".equals(username) || !"admin123".equals(password)) { throw new
	 * RuntimeException("Invalid username or password"); }
	 * 
	 * Instant now = Instant.now();
	 * 
	 * JwtClaimsSet claims = JwtClaimsSet.builder() .issuer("payroll-auth-service")
	 * .issuedAt(now) .expiresAt(now.plus(1, ChronoUnit.HOURS)) .subject(username)
	 * .claim("roles", List.of("ROLE_ADMIN")) .build();
	 * 
	 * JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
	 * 
	 * String token = jwtEncoder.encode( JwtEncoderParameters.from(header, claims)
	 * ).getTokenValue();
	 * 
	 * return new LoginResponse(token, "Bearer"); }
	 */
    public LoginResponse login(String username, String password) {

        String role;

        if ("admin".equals(username) && "admin123".equals(password)) {
            role = "ROLE_ADMIN";
        } else if ("user".equals(username) && "user123".equals(password)) {
            role = "ROLE_USER";
        } else {
            throw new RuntimeException("Invalid username or password");
        }

        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("payroll-auth-service")
                .issuedAt(now)
                .expiresAt(now.plus(1, ChronoUnit.HOURS))
                .subject(username)
                .claim("roles", List.of(role))
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        String token = jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();

        return new LoginResponse(token, "Bearer");
    }
}