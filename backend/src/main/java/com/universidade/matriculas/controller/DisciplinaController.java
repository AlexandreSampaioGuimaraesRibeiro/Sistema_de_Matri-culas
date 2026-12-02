package com.universidade.matriculas.controller;

import com.universidade.matriculas.model.Disciplina;
import com.universidade.matriculas.service.DisciplinaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/disciplinas")
public class DisciplinaController {
    private final DisciplinaService service;

    public DisciplinaController(DisciplinaService service) { this.service = service; }

    @GetMapping public List<Disciplina> listar() { return service.listar(); }
    @PostMapping public Disciplina criar(@RequestBody Disciplina d) { return service.criar(d); }
    @PutMapping("/{id}") public Disciplina atualizar(@PathVariable String id, @RequestBody Disciplina d) { return service.atualizar(id, d); }
    @DeleteMapping("/{id}") public void remover(@PathVariable String id) { service.remover(id); }
}
