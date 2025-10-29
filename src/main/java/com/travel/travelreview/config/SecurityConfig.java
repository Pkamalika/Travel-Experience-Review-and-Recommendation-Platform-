package com.travel.travelreview.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/register.html",
                                "/api/users/register",
                                "/css/**",
                                "/js/**",
                                "/images/**"
                        ).permitAll()   // allow these paths
                        .anyRequest().permitAll()   // allow everything for now (no login needed)
                )
                .httpBasic(Customizer.withDefaults())
                .formLogin(login -> login.disable()); // disable default login form

        return http.build();
    }
}
