package com.universidade.matriculas.controller;

import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.service.ProfessorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProfessorController {
    private final ProfessorService service;

    public ProfessorController(ProfessorService service) { this.service = service; }

    // TODO (Autenticação): obter o Professor logado do SecurityContext em vez de null.
    @GetMapping("/professores/minhas-ofertas")
    public List<OfertaDisciplina> minhasOfertas() { return service.minhasOfertas(null); }

    @GetMapping("/ofertas/{id}/alunos")
    public List<Aluno> alunos(@PathVariable String id) { return service.alunosDaOferta(null, id); }
}
