package com.otel.otel_rezervasyon;

import com.otel.otel_rezervasyon.security.JwtConfig;
import com.otel.otel_rezervasyon.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtException;

import javax.crypto.SecretKey;
import javax.crypto.KeyGenerator;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    @Test
    void tokenOlusturmaVeDogrulamaTesti() throws Exception {

        KeyGenerator generator =
                KeyGenerator.getInstance("HmacSHA256");
        generator.init(256);

        SecretKey key = generator.generateKey();

        JwtConfig config = new JwtConfig();

        JwtService service = new JwtService(
                config.jwtEncoder(key),
                config.jwtDecoder(key)
        );

        String token = service.tokenOlustur(
                "testkullanici", "MISAFIR"
        );

        Jwt jwt = service.tokenDogrula(token);

        assertEquals("testkullanici", jwt.getSubject());
        assertEquals("MISAFIR", jwt.getClaimAsString("rol"));

        assertThrows(JwtException.class,
                () -> service.tokenDogrula("gecersiz-token"));
    }
}