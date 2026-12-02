package com.universidade.matriculas.controller;

import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.model.Professor;
import com.universidade.matriculas.service.ProfessorService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProfessorController {
    private final ProfessorService service;

    public ProfessorController(ProfessorService service) { this.service = service; }

    @GetMapping("/professores/minhas-ofertas")
    public List<OfertaDisciplina> minhasOfertas(@AuthenticationPrincipal Professor professor) {
        return service.minhasOfertas(professor);
    }

    @GetMapping("/ofertas/{id}/alunos")
    public List<Aluno> alunos(@AuthenticationPrincipal Professor professor, @PathVariable String id) {
        return service.alunosDaOferta(professor, id);
    }
}
