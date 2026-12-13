package com.inn.mirzas_ai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class JwtService {

    private final JwtEncoder jwtEncoder;
    private final long expiration;

    public JwtService(JwtEncoder jwtEncoder,@Value("${app.jwt.expiration}") long expiration){
        this.jwtEncoder=jwtEncoder;
        this.expiration=expiration;
    }

    public String generateToken(UUID id,String email){
        Instant now= Instant.now();
        System.out.println("The Expiration:::"+this.expiration);
        JwtClaimsSet claimsSet=JwtClaimsSet.builder()
                .subject(id.toString())
                .issuer("MirzasAi")
                .issuedAt(now)
                .expiresAt(now.plusMillis(this.expiration))
                .claim("email",email)
                .claim("scope","chat.read chat.write")
                .build();

        JwsHeader header= JwsHeader.with(MacAlgorithm.HS256).build();
        return jwtEncoder.encode(JwtEncoderParameters.from(header,claimsSet)).getTokenValue();
    }
}
