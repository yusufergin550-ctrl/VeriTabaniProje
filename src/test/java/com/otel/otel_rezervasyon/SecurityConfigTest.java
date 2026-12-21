package com.otel.otel_rezervasyon;

import com.otel.otel_rezervasyon.security.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.GrantedAuthority;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SecurityConfigTest {

    private List<String> yetkileriGetir(String rol) {

        Jwt jwt = Jwt.withTokenValue("test-token")
                .header("alg", "HS256")
                .subject("testkullanici")
                .claim("rol", rol)
                .build();

        SecurityConfig config = new SecurityConfig();

        var authentication = config
                .jwtAuthenticationConverter()
                .convert(jwt);

        assertNotNull(authentication);

        return authentication.getAuthorities()
        .stream()
        .map(GrantedAuthority::getAuthority)
        .filter(yetki -> yetki.startsWith("ROLE_"))
        .toList();
    }

    @Test
    void misafirRolTesti() {
        assertEquals(
                List.of("ROLE_MISAFIR"),
                yetkileriGetir("MISAFIR")
        );
    }

    @Test
    void resepsiyonRolTesti() {
        assertEquals(
                List.of("ROLE_RESEPSIYON"),
                yetkileriGetir("RESEPSIYON")
        );
    }

    @Test
    void yoneticiRolTesti() {
        assertEquals(
                List.of("ROLE_YONETICI"),
                yetkileriGetir("YONETICI")
        );
    }

    @Test
    void gecersizRolTesti() {
        assertTrue(
                yetkileriGetir("GECERSIZ").isEmpty()
        );
    }
}