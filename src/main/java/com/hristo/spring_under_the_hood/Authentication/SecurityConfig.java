package com.hristo.spring_under_the_hood.Authentication;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth ->auth.requestMatchers("/api/auth/**").permitAll().anyRequest().authenticated())
                .build();
        //disable CSRF .csrf(csrf -> csrf.disable())
        // configure stateless session .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        // configure authorization authorizeHttpRequests(auth -> auth.requestMatchers("/api/auth/**").permitAll().anyRequest().authenticated())
        // WHICH endpoints are accessible WITHOUT AUTH -> api/auth/** (all after api/auth/...)


    }
}
