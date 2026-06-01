package com.example.project.healthCareManagement.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.example.project.healthCareManagement.entity.type.PermissionType.APPOINTMENT_DELETE;
import static com.example.project.healthCareManagement.entity.type.PermissionType.USER_MANAGE;
import static com.example.project.healthCareManagement.entity.type.RoleType.ADMIN;
import static com.example.project.healthCareManagement.entity.type.RoleType.DOCTOR;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class WebSecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**", "/auth/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/admin/**")
                        .hasAnyAuthority(
                                APPOINTMENT_DELETE.name(),
                                USER_MANAGE.name()
                        )
                        .requestMatchers("/admin/**")
                        .hasRole(ADMIN.name())
                        .requestMatchers("/doctors/**")
                        .hasAnyRole(
                                DOCTOR.name(),
                                ADMIN.name()
                        )
                        .anyRequest()
                        .authenticated()
                )
                .addFilterBefore(
                        jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return httpSecurity.build();
    }
}