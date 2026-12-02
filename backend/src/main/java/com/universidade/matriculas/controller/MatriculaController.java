package com.universidade.matriculas.controller;

import com.universidade.matriculas.dto.MatriculaRequest;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MatriculaController {
    private final MatriculaService service;

    public MatriculaController(MatriculaService service) { this.service = service; }

    @GetMapping("/ofertas")
    public List<OfertaDisciplina> ofertas(@RequestParam String semestreId) {
        return service.ofertasDoSemestre(semestreId);
    }

    @PostMapping("/matriculas")
    public Matricula matricular(@AuthenticationPrincipal Aluno aluno, @Valid @RequestBody MatriculaRequest req) {
        return service.matricular(aluno, req);
    }

    @DeleteMapping("/matriculas/{id}")
    public void cancelar(@AuthenticationPrincipal Aluno aluno, @PathVariable String id) {
        service.cancelar(aluno, id);
    }

    @GetMapping("/matriculas/minhas")
    public List<Matricula> minhas(@AuthenticationPrincipal Aluno aluno, @RequestParam String semestreId) {
        return service.minhasMatriculas(aluno, semestreId);
    }
}
