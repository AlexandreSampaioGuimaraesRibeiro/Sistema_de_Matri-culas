package com.universidade.matriculas.controller;

import com.universidade.matriculas.dto.CriarSemestreRequest;
import com.universidade.matriculas.model.Semestre;
import com.universidade.matriculas.service.SemestreService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/semestres")
public class SemestreController {
    private final SemestreService service;

    public SemestreController(SemestreService service) { this.service = service; }

    @PostMapping public Semestre gerarCurriculo(@RequestBody CriarSemestreRequest req) { return service.gerarCurriculo(req); }
    @PostMapping("/{id}/abrir") public Semestre abrir(@PathVariable String id) { return service.abrirPeriodo(id); }
    @PostMapping("/{id}/encerrar") public Semestre encerrar(@PathVariable String id) { return service.encerrarPeriodo(id); }
}
