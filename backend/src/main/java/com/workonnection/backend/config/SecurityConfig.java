package com.workonnection.backend.config;

import java.util.List;

import jakarta.servlet.DispatcherType;
import org.springframework.boot.web.servlet.server.CookieSameSiteSupplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityContextRepository securityContextRepository() {
        return new HttpSessionSecurityContextRepository();
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            SecurityContextRepository securityContextRepository) throws Exception {

        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(AbstractHttpConfigurer::disable)
                .securityContext(security -> security
                        .securityContextRepository(securityContextRepository))
                .authorizeHttpRequests(auth -> auth
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers("/auth/**", "/auth/google", "/auth/google/**").permitAll()
                        .requestMatchers("/usuarios", "/usuarios/**").permitAll()
                        .requestMatchers("/vagas", "/vagas/**").permitAll()
                        .requestMatchers("/notificacoes", "/notificacoes/**").permitAll()
                        .requestMatchers("/candidaturas", "/candidaturas/**").permitAll()
                        .requestMatchers("/feedbacks", "/feedbacks/**").permitAll()
                        .requestMatchers("/conversas", "/conversas/**").permitAll()
                        .requestMatchers("/uploads/**").permitAll()
                        .requestMatchers("/", "/error", "/login/**", "/modules/**", "/css/**", "/js/**", "/global/**",
                                "/imagens/**", "/favicon.ico")
                        .permitAll()
                        .anyRequest().authenticated());

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOriginPatterns(List.of(
                "http://localhost:5173",
                "http://localhost",
                "https://localhost",
                "capacitador://localhost",
                "http://192.168.*.*",
                "https://*.ngrok.io",
                "https://workonnection-frontend.vercel.app",
                "https://*.vercel.app"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setExposedHeaders(List.of("Authorization"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    @Bean
    public CookieSameSiteSupplier applicationCookieSameSiteSupplier(
            @org.springframework.beans.factory.annotation.Value("${server.servlet.session.cookie.same-site:none}") String sameSite) {
        if ("lax".equalsIgnoreCase(sameSite)) {
            return CookieSameSiteSupplier.ofLax();
        } else if ("strict".equalsIgnoreCase(sameSite)) {
            return CookieSameSiteSupplier.ofStrict();
        }
        return CookieSameSiteSupplier.ofNone();
    }
}