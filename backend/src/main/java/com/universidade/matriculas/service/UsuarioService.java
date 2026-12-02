package com.universidade.matriculas.service;

import com.universidade.matriculas.dto.UsuarioRequest;
import com.universidade.matriculas.exception.BusinessException;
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
        validarLoginLivre(req.login());
        if (vazio(req.numeroMatricula()) || vazio(req.cursoId()))
            throw new BusinessException("Informe o número de matrícula e o curso do aluno.");
        Aluno a = new Aluno();
        a.setNome(req.nome());
        a.setLogin(req.login());
        a.setSenhaHash(encoder.encode(req.senha()));
        a.setNumeroMatricula(req.numeroMatricula());
        a.setCursoId(req.cursoId());
        return repo.save(a);
    }

    public Professor criarProfessor(UsuarioRequest req) {
        validarLoginLivre(req.login());
        if (vazio(req.departamento()))
            throw new BusinessException("Informe o departamento do professor.");
        Professor p = new Professor();
        p.setNome(req.nome());
        p.setLogin(req.login());
        p.setSenhaHash(encoder.encode(req.senha()));
        p.setDepartamento(req.departamento());
        return repo.save(p);
    }

    private void validarLoginLivre(String login) {
        if (repo.findByLogin(login).isPresent()) throw new BusinessException("Este login já está em uso.");
    }

    private boolean vazio(String s) { return s == null || s.isBlank(); }
}
