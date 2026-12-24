package com.monaarchives.bookmark.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@ConditionalOnProperty(  // Will allow me to enable/disable this Security file as needed (check out: application.properties)
    name = "app.reduce.security",
    havingValue = "true",
    matchIfMissing = true
)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception {

        return http

            // Enables CORS (Cross-Origin Resource Sharing).
            // Allows the frontend (React) to communicate with the backend API
            // according to the rules defined in CorsConfig.java.
            .cors(Customizer.withDefaults())

            // Disables CSRF (Cross-Site Request Forgery) protection.
            // This is appropriate for this REST API when using an appropriate
            // stateless authentication architecture, such as HTTP Basic Auth.
            .csrf(csrf -> csrf.disable())

            // Defines which HTTP requests require authentication.
            .authorizeHttpRequests(auth -> auth

                // Requires users to authenticate before accessing
                // any endpoint starting with /api/.
                // For example: /api/v1/bookmarks
                .requestMatchers("/api/**").authenticated()

                // Allows all other requests without authentication.
                .anyRequest().permitAll()
            )

            // Enables HTTP Basic Authentication.
            // Clients must provide a valid username and password
            // through the HTTP Authorization header.
            .httpBasic(Customizer.withDefaults())

            .build();
    }
}

