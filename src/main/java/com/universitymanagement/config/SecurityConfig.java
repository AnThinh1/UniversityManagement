package com.universitymanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // ================= AUTH =================
                        .requestMatchers("/api/auth/**").permitAll()

                        // ================= SELF =================
                        .requestMatchers("/api/users/me").authenticated()
                        .requestMatchers("/api/users/me/**").authenticated()

                        // ================= ADMIN ONLY =================
                        .requestMatchers(HttpMethod.GET, "/api/users").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/users/admin").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/users/staff").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/users/*").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/users/*").hasAuthority("ADMIN")

                        // ================= ADMIN + STAFF – STUDENT USERS =================
                        .requestMatchers(HttpMethod.GET, "/api/users/students")
                        .hasAnyAuthority("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.POST, "/api/users/students")
                        .hasAnyAuthority("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.PUT, "/api/users/students/*")
                        .hasAnyAuthority("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.DELETE, "/api/users/students/*")
                        .hasAnyAuthority("ADMIN", "STAFF")

                        // ================= ADMIN + STAFF – LECTURER USERS =================
                        .requestMatchers(HttpMethod.GET, "/api/users/lecturers")
                        .hasAnyAuthority("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.POST, "/api/users/lecturers")
                        .hasAnyAuthority("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.PUT, "/api/users/lecturers/*")
                        .hasAnyAuthority("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.DELETE, "/api/users/lecturers/*")
                        .hasAnyAuthority("ADMIN", "STAFF")

                                // ================= STUDENT SELF SERVICE =================
                                .requestMatchers(HttpMethod.GET, "/api/students/me")
                                .hasAuthority("STUDENT")

                                .requestMatchers(HttpMethod.PUT, "/api/students/me")
                                .hasAuthority("STUDENT")

                                // ================= STUDENT DOMAIN (ADMIN + STAFF) =================
                                .requestMatchers("/api/students/**")
                                .hasAnyAuthority("ADMIN", "STAFF")
                                // ================= SCHEDULE – STUDENT SELF =================
                                .requestMatchers(HttpMethod.GET, "/api/schedules/me")
                                .hasAuthority("STUDENT")

                                // ================= SCHEDULE – ADMIN + STAFF =================
                                .requestMatchers("/api/schedules/**")
                                .hasAnyAuthority("ADMIN", "STAFF")
                        // ================= FALLBACK =================
                        .anyRequest().authenticated()
                )

                // test Postman
                .httpBasic(basic -> {});

        return http.build();
    }
}
