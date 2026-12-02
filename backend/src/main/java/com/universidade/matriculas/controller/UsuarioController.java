package com.universidade.matriculas.controller;

import com.universidade.matriculas.dto.UsuarioRequest;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Professor;
import com.universidade.matriculas.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/** Cadastro de alunos e professores pela Secretaria (US04, US05). */
@RestController
@RequestMapping("/api")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) { this.service = service; }

    @PostMapping("/alunos")
    public Aluno criarAluno(@Valid @RequestBody UsuarioRequest req) { return service.criarAluno(req); }

    @PostMapping("/professores")
    public Professor criarProfessor(@Valid @RequestBody UsuarioRequest req) { return service.criarProfessor(req); }
}
