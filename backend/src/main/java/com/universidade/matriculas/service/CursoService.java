package com.universidade.matriculas.service;

import com.universidade.matriculas.model.Curso;
import com.universidade.matriculas.repository.CursoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoService {
    private final CursoRepository repo;

    public CursoService(CursoRepository repo) { this.repo = repo; }

    public List<Curso> listar() { return repo.findAll(); }
    public Curso criar(Curso c) { return repo.save(c); }
    public Curso atualizar(String id, Curso c) { c.setId(id); return repo.save(c); }
    public void remover(String id) { repo.deleteById(id); }
}
