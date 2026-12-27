package com.otel.otel_rezervasyon.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .cors(Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session -> session
                .sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            .authorizeHttpRequests(auth -> auth
                // Acik giris/kayit uclari
                .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/auth/register").permitAll()

                // Misafirin kendi islemleri ve oda arama
                .requestMatchers(HttpMethod.GET, "/api/odalar/bos")
                    .hasAnyRole("MISAFIR", "RESEPSIYON", "YONETICI")
                .requestMatchers(HttpMethod.GET, "/api/oda-tipleri/**")
                    .hasAnyRole("MISAFIR", "RESEPSIYON", "YONETICI")
                .requestMatchers(HttpMethod.GET, "/api/sezon-fiyatlari/**")
                    .hasAnyRole("MISAFIR", "RESEPSIYON", "YONETICI")
                .requestMatchers(HttpMethod.GET, "/api/ek-hizmetler/**")
                    .hasAnyRole("MISAFIR", "RESEPSIYON", "YONETICI")
                .requestMatchers(HttpMethod.GET, "/api/rezervasyonlar/benim")
                    .hasRole("MISAFIR")
                .requestMatchers(HttpMethod.POST, "/api/rezervasyonlar/benim")
                    .hasRole("MISAFIR")
                .requestMatchers(HttpMethod.PUT, "/api/rezervasyonlar/*/benim-iptal")
                    .hasRole("MISAFIR")
                .requestMatchers(HttpMethod.GET, "/api/konaklamalar/benim")
                    .hasRole("MISAFIR")

                // Resepsiyon + Yonetici islemleri
                .requestMatchers("/api/misafirler/**")
                    .hasAnyRole("RESEPSIYON", "YONETICI")
                .requestMatchers("/api/rezervasyonlar/**")
                    .hasAnyRole("RESEPSIYON", "YONETICI")
                .requestMatchers(HttpMethod.GET, "/api/odalar/**")
                    .hasAnyRole("RESEPSIYON", "YONETICI")
                .requestMatchers("/api/konaklamalar/**")
                    .hasAnyRole("RESEPSIYON", "YONETICI")
                .requestMatchers("/api/konaklama-hizmetleri/**")
                    .hasAnyRole("RESEPSIYON", "YONETICI")
                .requestMatchers("/api/odemeler/**")
                    .hasAnyRole("RESEPSIYON", "YONETICI")
                .requestMatchers("/api/temizlik-kayitlari/**")
                    .hasAnyRole("RESEPSIYON", "YONETICI")
                .requestMatchers(HttpMethod.GET, "/api/raporlar/bugun-giris-cikis")
                    .hasAnyRole("RESEPSIYON", "YONETICI")
                .requestMatchers(HttpMethod.GET, "/api/raporlar/oda-durum")
                    .hasAnyRole("RESEPSIYON", "YONETICI")

                // Sadece Yonetici islemleri (CRUD + rapor + log)
                .requestMatchers("/api/odalar/**")
                    .hasRole("YONETICI")
                .requestMatchers("/api/oda-tipleri/**")
                    .hasRole("YONETICI")
                .requestMatchers("/api/sezon-fiyatlari/**")
                    .hasRole("YONETICI")
                .requestMatchers("/api/ek-hizmetler/**")
                    .hasRole("YONETICI")
                .requestMatchers("/api/personel/**")
                    .hasRole("YONETICI")
                .requestMatchers(HttpMethod.GET, "/api/raporlar/aylik")
                    .hasRole("YONETICI")
                .requestMatchers("/api/loglar/**")
                    .hasRole("YONETICI")

                .anyRequest().denyAll()
            )

            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(jwt -> jwt
                    .jwtAuthenticationConverter(
                        jwtAuthenticationConverter()
                    )
                )
            );

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(List.of("*"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(jwt -> {

            String rol = jwt.getClaimAsString("rol");

            if (rol == null || !List.of(
                    "MISAFIR", "RESEPSIYON", "YONETICI"
                ).contains(rol)) {
                return List.of();
            }

            return List.of(
                new SimpleGrantedAuthority("ROLE_" + rol)
            );
        });

        return converter;
    }
}
