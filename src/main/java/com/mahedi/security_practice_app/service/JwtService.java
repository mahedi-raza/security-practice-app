package com.mahedi.security_practice_app.service;

import com.mahedi.security_practice_app.dto.request.LoginRequest;
import com.mahedi.security_practice_app.dto.response.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;


    @Value("{app.jwt.issuer}")
    private String issuer;

    @Value("{app.jwt.audience}")
    private String audience;

    @Value("{app.jwt.expiration}")
    private long expiration;



    public LoginResponse login(LoginRequest loginRequest) {

        var credentials  = UsernamePasswordAuthenticationToken.unauthenticated(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        );

        Authentication authentication = authenticationManager.authenticate(credentials);
        String token = generateToken(authentication);

        return new LoginResponse(
                token,
                "Bearer",
                expiration
        );
    }


    // helper method to create or generate token
    private String generateToken(Authentication authentication) {

        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .subject(authentication.getName())
                .audience(List.of(audience))
                .issuedAt(now)
                .expiresAt(now.plusSeconds(expiration))
                .claim("scope", "profile.read")
                .build();


        JwsHeader header = JwsHeader
                .with(MacAlgorithm.HS256)
                .type("JWT")
                .build();


        JwtEncoderParameters parameters = JwtEncoderParameters.from(header, claims);
        return jwtEncoder.encode(parameters).getTokenValue();
    }

}
