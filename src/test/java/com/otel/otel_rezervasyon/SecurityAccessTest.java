package com.otel.otel_rezervasyon;

import com.otel.otel_rezervasyon.security.SecurityConfig;
import com.otel.otel_rezervasyon.security.JwtConfig;
import com.otel.otel_rezervasyon.security.JwtService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = SecurityAccessTest.TestController.class)
@Import({
    SecurityConfig.class,
    JwtConfig.class,
    SecurityAccessTest.TestController.class
})
@TestPropertySource(properties =
        "JWT_SECRET=MDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTIzNDU2Nzg5MDE=")
class SecurityAccessTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    @RestController
    static class TestController {

        @GetMapping("/api/rezervasyonlar")
        public String listele() {
            return "OK";
        }

        @GetMapping("/api/test")
        public String test() {
            return "OK";
        }
    }

    @Test
    void tokensizErisimTesti() throws Exception {
        mockMvc.perform(get("/api/rezervasyonlar"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void misafirErisimTesti() throws Exception {
        erisimTesti("MISAFIR", 403);
    }

    @Test
    void resepsiyonErisimTesti() throws Exception {
        erisimTesti("RESEPSIYON", 200);
    }

    @Test
    void yoneticiErisimTesti() throws Exception {
        erisimTesti("YONETICI", 200);
    }

    @Test
    void gecersizRolErisimTesti() throws Exception {
        erisimTesti("GECERSIZ", 403);
    }

    @Test
    void tanimsizAdresTesti() throws Exception {

        String token = jwtService.tokenOlustur(
                "testkullanici", "YONETICI"
        );

        mockMvc.perform(get("/api/test")
                .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    private void erisimTesti(String rol, int beklenenKod)
            throws Exception {

        String token = jwtService.tokenOlustur(
                "testkullanici", rol
        );

        mockMvc.perform(get("/api/rezervasyonlar")
                .header("Authorization", "Bearer " + token))
                .andExpect(status().is(beklenenKod));
    }
}