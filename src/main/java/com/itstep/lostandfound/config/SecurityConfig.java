package com.itstep.lostandfound.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authz -> authz
                        // Public endpoints - No authentication required
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/lost-items/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/found-items/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/returned-items/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/users/**").permitAll()

                        // Protected endpoints - Authentication required
                        .requestMatchers(HttpMethod.POST, "/api/lost-items/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/lost-items/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/lost-items/**").authenticated()

                        .requestMatchers(HttpMethod.POST, "/api/found-items/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/found-items/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/found-items/**").authenticated()

                        .requestMatchers(HttpMethod.POST, "/api/returned-items/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/returned-items/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/returned-items/**").authenticated()

                        // Allow user registration (new users need to sign up)
                        .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/users/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/users/**").authenticated()

                        // Swagger UI (optional)
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()

                        .anyRequest().permitAll())
                .httpBasic(basic -> {
                }); // Simple HTTP Basic Authentication

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(Arrays.asList("*"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
