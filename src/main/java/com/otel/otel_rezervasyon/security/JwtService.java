package com.otel.otel_rezervasyon.security;

import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import java.time.Instant;

public class JwtService {

    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;

    public JwtService(JwtEncoder jwtEncoder, JwtDecoder jwtDecoder) {
        this.jwtEncoder = jwtEncoder;
        this.jwtDecoder = jwtDecoder;
    }

    public String tokenOlustur(String kullaniciAdi, String rol) {
        Instant simdi = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("otel-rezervasyon")
                .issuedAt(simdi)
                .expiresAt(simdi.plusSeconds(3600))
                .subject(kullaniciAdi)
                .claim("rol", rol)
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256)
                .build();

        return jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();
    }

    public Jwt tokenDogrula(String token) {
        return jwtDecoder.decode(token);
    }
}