package com.universidade.matriculas.service;

import com.universidade.matriculas.dto.LoginRequest;
import com.universidade.matriculas.dto.LoginResponse;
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
        throw new UnsupportedOperationException("TODO: buscar por login, validar senha (BCrypt) e gerar token");
    }
}
