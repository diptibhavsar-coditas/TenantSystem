package com.example.TenantSystem.config;

import com.example.RestaurantOnboarding.service.impl.CustomUserDetailsService;
import com.example.RestaurantOnboarding.util.JwtAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtFilter;
    private final CustomUserDetailsService customUserDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

                .csrf(AbstractHttpConfigurer::disable)

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // PUBLIC APIS
                        .requestMatchers(
                                "/api/auth/**",
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/webjars/**",
                                "/api/email/**"
                        ).permitAll()

                        // ADMIN
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        // RESTAURANTS
                        .requestMatchers("/api/restaurants/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // BRANCHES
                        .requestMatchers("/api/branches/**")
                        .hasAnyRole(
                                "OWNER",
                                "MANAGER",
                                "ADMIN"
                        )

                        // USERS
                        .requestMatchers("/api/users/**")
                        .hasAnyRole(
                                "OWNER",
                                "MANAGER",
                                "ADMIN"
                        )

                        // MENU
                        .requestMatchers(HttpMethod.GET,
                                "/api/menu/**")
                        .hasAnyRole(
                                "MANAGER",
                                "CHEF",
                                "WAITER",
                                "OWNER",
                                "ADMIN"
                        )

                        .requestMatchers("/api/menu/**")
                        .hasAnyRole(
                                "MANAGER",
                                "OWNER",
                                "ADMIN"
                        )

                        // ORDERS
                        .requestMatchers("/api/orders/**")
                        .hasAnyRole(
                                "WAITER",
                                "CHEF",
                                "MANAGER",
                                "OWNER",
                                "ADMIN"
                        )

                        // TABLES
                        .requestMatchers("/api/tables/**")
                        .hasAnyRole(
                                "MANAGER",
                                "OWNER",
                                "ADMIN"
                        )

                        // INGREDIENTS
                        .requestMatchers("/api/ingredients/**")
                        .hasAnyRole(
                                "CHEF",
                                "MANAGER",
                                "OWNER",
                                "ADMIN"
                        )

                        // EXPENSES
                        .requestMatchers("/api/expenses/**")
                        .hasAnyRole(
                                "MANAGER",
                                "OWNER",
                                "ADMIN"
                        )

                        // ATTENDANCE
                        .requestMatchers("/api/attendance/**")
                        .hasAnyRole(
                                "MANAGER",
                                "OWNER",
                                "ADMIN"
                        )

                        // REPORTS
                        .requestMatchers("/api/reports/**")
                        .hasAnyRole(
                                "MANAGER",
                                "OWNER",
                                "ADMIN"
                        )

                        // INVITATIONS
                        .requestMatchers("/api/invitations/**")
                        .hasAnyRole(
                                "OWNER",
                                "ADMIN"
                        )

                        .anyRequest()
                        .authenticated()
                )

                .authenticationProvider(
                        authenticationProvider(
                        )
                )
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(customUserDetailsService);

        provider.setPasswordEncoder(
                passwordEncoder()
        );

        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config
    ) throws Exception {

        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
}