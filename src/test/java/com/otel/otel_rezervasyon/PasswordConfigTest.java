package com.otel.otel_rezervasyon;

import com.otel.otel_rezervasyon.security.PasswordConfig;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class PasswordConfigTest {

    @Test
    void parolaHashlemeVeDogrulamaTesti() {
        PasswordEncoder encoder = new PasswordConfig().passwordEncoder();

        String parola = "TestParola123";
        String hash = encoder.encode(parola);

        assertNotEquals(parola, hash);
        assertTrue(encoder.matches(parola, hash));
        assertFalse(encoder.matches("YanlisParola", hash));
    }
}
