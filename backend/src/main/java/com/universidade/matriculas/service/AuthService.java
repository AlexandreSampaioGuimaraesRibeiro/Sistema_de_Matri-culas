package com.universidade.matriculas.service;

import com.universidade.matriculas.dto.LoginRequest;
import com.universidade.matriculas.dto.LoginResponse;
import com.universidade.matriculas.exception.CredenciaisInvalidasException;
import com.universidade.matriculas.model.Usuario;
import com.universidade.matriculas.repository.UsuarioRepository;
import com.universidade.matriculas.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthService(UsuarioRepository usuarios, PasswordEncoder encoder, JwtService jwt) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    public LoginResponse login(LoginRequest req) {
        // A mesma mensagem para "usuário não existe" e "senha errada", para não revelar quais logins existem.
        Usuario u = usuarios.findByLogin(req.login()).orElseThrow(CredenciaisInvalidasException::new);
        if (!u.autenticar(req.senha(), encoder)) throw new CredenciaisInvalidasException();
        return new LoginResponse(jwt.gerarToken(u), u.getNome(), u.getPerfil());
    }
}
