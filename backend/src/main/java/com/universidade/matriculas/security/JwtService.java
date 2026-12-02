package com.universidade.matriculas.security;

import com.universidade.matriculas.model.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiracao-minutos}")
    private long expiracaoMinutos;

    public String gerarToken(Usuario usuario) {
        throw new UnsupportedOperationException("TODO: gerar JWT com jjwt (subject = login, claim perfil)");
    }

    public String extrairLogin(String token) {
        throw new UnsupportedOperationException("TODO: validar assinatura e extrair o subject");
    }
}
