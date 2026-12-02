package com.universidade.matriculas.controller;

import com.universidade.matriculas.dto.MatriculaRequest;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.service.MatriculaService;
import jakarta.validation.Valid;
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

    // TODO (Autenticação): obter o Aluno logado do SecurityContext em vez de null.
    @PostMapping("/matriculas")
    public Matricula matricular(@Valid @RequestBody MatriculaRequest req) {
        return service.matricular(null, req);
    }

    @DeleteMapping("/matriculas/{id}")
    public void cancelar(@PathVariable String id) {
        service.cancelar(null, id);
    }

    @GetMapping("/matriculas/minhas")
    public List<Matricula> minhas(@RequestParam String semestreId) {
        return service.minhasMatriculas(null, semestreId);
    }
}
