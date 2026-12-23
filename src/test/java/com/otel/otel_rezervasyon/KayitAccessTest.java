package com.otel.otel_rezervasyon;

import com.otel.otel_rezervasyon.controller.AuthController;
import com.otel.otel_rezervasyon.entity.Misafir;
import com.otel.otel_rezervasyon.entity.Kullanici;
import com.otel.otel_rezervasyon.repository.*;
import com.otel.otel_rezervasyon.security.*;
import com.otel.otel_rezervasyon.service.*;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = AuthController.class)
@Import({
    SecurityConfig.class,
    JwtConfig.class,
    PasswordConfig.class,
    KayitService.class
})
@TestPropertySource(properties =
    "JWT_SECRET=MDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTIzNDU2Nzg5MDE=")
class KayitAccessTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @MockitoBean
    private AuthService authService;

    @MockitoBean
    private MisafirRepository misafirRepository;

    @MockitoBean
    private KullaniciRepository kullaniciRepository;

    private final String kayitJson = """
        {
            "kullaniciAdi": "testmisafir",
            "sifre": "OrnekTest123",
            "ad": "Test",
            "soyad": "Misafir",
            "tcPasaportNo": "TESTPAS001",
            "telefon": "0000000000",
            "email": "test@example.com",
            "dogumTarihi": "2000-01-01"
        }
        """;

    @Test
    void basariliKayitTesti() throws Exception {

        Misafir misafir = mock(Misafir.class);

        when(misafir.getId()).thenReturn(1L);

        when(misafirRepository.saveAndFlush(any(Misafir.class)))
                .thenReturn(misafir);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(kayitJson))
                .andExpect(status().isCreated());

        ArgumentCaptor<Kullanici> captor =
                ArgumentCaptor.forClass(Kullanici.class);

        verify(kullaniciRepository).saveAndFlush(captor.capture());

        Kullanici kullanici = captor.getValue();

        assertEquals("MISAFIR", kullanici.getRol());
        assertEquals(1L, kullanici.getMisafirId());
        assertNull(kullanici.getPersonelId());

        assertNotEquals("OrnekTest123", kullanici.getSifreHash());

        assertTrue(passwordEncoder.matches(
                "OrnekTest123", kullanici.getSifreHash()));
    }

    @Test
    void tekrarKullaniciAdiTesti() throws Exception {

        when(kullaniciRepository.existsByKullaniciAdi("testmisafir"))
                .thenReturn(true);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(kayitJson))
                .andExpect(status().isConflict());

        verify(misafirRepository, never())
                .saveAndFlush(any(Misafir.class));
    }

    @Test
    void tekrarEmailTesti() throws Exception {

        when(misafirRepository.existsByEmail("test@example.com"))
                .thenReturn(true);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(kayitJson))
                .andExpect(status().isConflict());
    }

    @Test
    void tekrarPasaportTesti() throws Exception {

        when(misafirRepository.existsByTcPasaportNo("TESTPAS001"))
                .thenReturn(true);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(kayitJson))
                .andExpect(status().isConflict());
    }

    @Test
    void gecersizEmailTesti() throws Exception {

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(kayitJson.replace(
                        "test@example.com", "gecersiz")))
                .andExpect(status().isBadRequest());
    }

    @Test
    void kisaSifreTesti() throws Exception {

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(kayitJson.replace(
                        "OrnekTest123", "123")))
                .andExpect(status().isBadRequest());
    }
}