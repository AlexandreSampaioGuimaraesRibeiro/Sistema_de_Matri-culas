package com.universidade.matriculas.service;

import com.universidade.matriculas.dto.UsuarioRequest;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Professor;
import com.universidade.matriculas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public Aluno criarAluno(UsuarioRequest req) {
        throw new UnsupportedOperationException("TODO: validar login único, gerar hash e salvar Aluno");
    }

    public Professor criarProfessor(UsuarioRequest req) {
        throw new UnsupportedOperationException("TODO: validar login único, gerar hash e salvar Professor");
    }
}
