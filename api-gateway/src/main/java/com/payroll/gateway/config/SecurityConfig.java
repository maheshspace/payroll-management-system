
package com.payroll.gateway.config;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.server.SecurityWebFilterChain;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.oauth2.jwt.Jwt;
import reactor.core.publisher.Mono;
import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

@Configuration
public class SecurityConfig {

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Bean
    public ReactiveJwtDecoder jwtDecoder() {

        byte[] keyBytes = Base64.getDecoder().decode(jwtSecret);

        SecretKey secretKey =
                new SecretKeySpec(keyBytes, "HmacSHA256");

        return NimbusReactiveJwtDecoder
                .withSecretKey(secretKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }
    
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(
            ServerHttpSecurity http) {

        return http
                .csrf(csrf -> csrf.disable())

                .authorizeExchange(exchange -> exchange

                        // Login API is public
                        .pathMatchers("/api/auth/**").permitAll()

                        // Only ADMIN can access Payroll APIs
                        .pathMatchers("/api/payroll/**")
                        .hasAuthority("ROLE_ADMIN")

                        // ADMIN and USER can access Employee APIs
                        .pathMatchers("/api/employees/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")

                        // ADMIN and USER can access Attendance APIs
                        .pathMatchers("/api/attendance/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")

                        // All other requests require authentication
                        .anyExchange().authenticated()
                )

                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(jwtAuthenticationConverter())
                        )
                )

                .build();
    }
    @Bean
    public Converter<Jwt, Mono<org.springframework.security.authentication.AbstractAuthenticationToken>>
    jwtAuthenticationConverter() {

        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(jwt ->
                jwt.getClaimAsStringList("roles")
                        .stream()
                        .map(SimpleGrantedAuthority::new)
                        .map(authority -> (GrantedAuthority) authority)
                        .toList()
        );

        return new ReactiveJwtAuthenticationConverterAdapter(converter);
    }

	/*
	 * @Bean public SecurityWebFilterChain securityWebFilterChain(
	 * ServerHttpSecurity http) {
	 * 
	 * return http .csrf(csrf -> csrf.disable())
	 * 
	 * .authorizeExchange(exchange -> exchange
	 * .pathMatchers("/api/auth/**").permitAll() .anyExchange().authenticated() )
	 * 
	 * .oauth2ResourceServer(oauth2 -> oauth2 .jwt(jwt -> {}) )
	 * 
	 * .build(); }
	 */
	
	/*
	 * @Bean public SecurityWebFilterChain securityWebFilterChain(
	 * ServerHttpSecurity http) {
	 * 
	 * return http .csrf(csrf -> csrf.disable())
	 * 
	 * .authorizeExchange(exchange -> exchange .anyExchange().authenticated() )
	 * 
	 * .oauth2ResourceServer(oauth2 -> oauth2 .jwt(jwt -> {}) )
	 * 
	 * .build(); }
	 */
}
