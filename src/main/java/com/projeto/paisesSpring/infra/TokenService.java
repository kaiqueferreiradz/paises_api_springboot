package com.projeto.paisesSpring.infra;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.projeto.paisesSpring.users.User;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String token( User user)
    {
        try 
        {
            var algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                .withIssuer("Paises")
                .withSubject(user.getLogin())
                .withExpiresAt(expirar())
                .sign(algorithm);
        } 
        catch (JWTCreationException exception)
        {
            throw new RuntimeException("Erro Token", exception);
        }
    }

    public String getSubject(String tokenJWT)
    {
        try 
        {
            var algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                .withIssuer("Paises")
                .build()
                .verify(tokenJWT)
                .getSubject();

        }
        catch (JWTVerificationException exception)
        {
            throw new RuntimeException("Token invalido.", exception);
        }
    }

    private Instant expirar() {

        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

}
