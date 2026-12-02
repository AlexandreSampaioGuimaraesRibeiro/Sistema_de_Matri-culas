package com.universidade.matriculas.controller;

import com.universidade.matriculas.model.Curso;
import com.universidade.matriculas.service.CursoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {
    private final CursoService service;

    public CursoController(CursoService service) { this.service = service; }

    @GetMapping public List<Curso> listar() { return service.listar(); }
    @PostMapping public Curso criar(@RequestBody Curso c) { return service.criar(c); }
    @PutMapping("/{id}") public Curso atualizar(@PathVariable String id, @RequestBody Curso c) { return service.atualizar(id, c); }
    @DeleteMapping("/{id}") public void remover(@PathVariable String id) { service.remover(id); }
}
