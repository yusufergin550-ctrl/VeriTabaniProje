package com.otel.otel_rezervasyon;

import com.otel.otel_rezervasyon.controller.AuthController;
import com.otel.otel_rezervasyon.entity.Kullanici;
import com.otel.otel_rezervasyon.repository.KullaniciRepository;
import com.otel.otel_rezervasyon.security.*;
import com.otel.otel_rezervasyon.service.AuthService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.otel.otel_rezervasyon.service.KayitService;

@WebMvcTest(controllers = AuthController.class)
@Import({
    SecurityConfig.class,
    JwtConfig.class,
    PasswordConfig.class,
    AuthService.class
})
@TestPropertySource(properties =
    "JWT_SECRET=MDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTIzNDU2Nzg5MDE=")
class AuthAccessTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @MockitoBean
    private KullaniciRepository kullaniciRepository;

    @MockitoBean
    private KayitService kayitService;

    private void kullaniciHazirla(String rol) {

        Kullanici kullanici = new Kullanici();

        kullanici.setKullaniciAdi("testkullanici");
        kullanici.setSifreHash(
                passwordEncoder.encode("OrnekTest123")
        );
        kullanici.setRol(rol);

        when(kullaniciRepository
                .findByKullaniciAdi("testkullanici"))
                .thenReturn(Optional.of(kullanici));
    }

    @Test
    void basariliGirisTesti() throws Exception {

        kullaniciHazirla("MISAFIR");

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "kullaniciAdi": "testkullanici",
                        "sifre": "OrnekTest123"
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.rol").value("MISAFIR"));
    }

    @Test
    void hataliSifreTesti() throws Exception {

        kullaniciHazirla("MISAFIR");

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "kullaniciAdi": "testkullanici",
                        "sifre": "yanlis"
                    }
                    """))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void bulunamayanKullaniciTesti() throws Exception {

        when(kullaniciRepository
                .findByKullaniciAdi("olmayan"))
                .thenReturn(Optional.empty());

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "kullaniciAdi": "olmayan",
                        "sifre": "OrnekTest123"
                    }
                    """))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void bosBilgiTesti() throws Exception {

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "kullaniciAdi": "",
                        "sifre": ""
                    }
                    """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void gecersizRolTesti() throws Exception {

        kullaniciHazirla("GECERSIZ");

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "kullaniciAdi": "testkullanici",
                        "sifre": "OrnekTest123"
                    }
                    """))
                .andExpect(status().isUnauthorized());
    }
}