package com.maincrafts.contactmanagement.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()  // allow login/register
                        .requestMatchers("/", "/static/login.html", "/static/students.html", "/static/js/**").permitAll()
                        .anyRequest().permitAll()  // allow everything (for now)
                );

        return http.build();
    }
}