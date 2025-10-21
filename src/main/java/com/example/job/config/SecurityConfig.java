package com.example.job.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // tắt csrf
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll()) // cho phép tất cả
                .formLogin(form -> form.disable()) // tắt form login mặc định
                .httpBasic(basic -> basic.disable()) // tắt basic auth
                .logout(logout -> logout.disable()) // tắt logout mặc định
                .sessionManagement(session -> session.disable()); // tắt quản lý session của security

        return http.build();
    }
}
