package com.universidade.matriculas.controller;

import com.universidade.matriculas.dto.UsuarioRequest;
import com.universidade.matriculas.dto.UsuarioResponse;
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
    public UsuarioResponse criarAluno(@Valid @RequestBody UsuarioRequest req) {
        return UsuarioResponse.de(service.criarAluno(req));
    }

    @PostMapping("/professores")
    public UsuarioResponse criarProfessor(@Valid @RequestBody UsuarioRequest req) {
        return UsuarioResponse.de(service.criarProfessor(req));
    }
}
