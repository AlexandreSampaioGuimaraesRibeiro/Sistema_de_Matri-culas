package com.universidade.matriculas.security;

import com.universidade.matriculas.model.Usuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiracao-minutos}")
    private long expiracaoMinutos;

    private SecretKey chave() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String gerarToken(Usuario usuario) {
        Date agora = new Date();
        return Jwts.builder()
                .subject(usuario.getLogin())
                .claim("perfil", usuario.getPerfil().name())
                .issuedAt(agora)
                .expiration(new Date(agora.getTime() + expiracaoMinutos * 60_000))
                .signWith(chave())
                .compact();
    }

    /** Valida assinatura e validade; lança JwtException se o token for inválido ou estiver expirado. */
    public String extrairLogin(String token) {
        return Jwts.parser().verifyWith(chave()).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }
}
