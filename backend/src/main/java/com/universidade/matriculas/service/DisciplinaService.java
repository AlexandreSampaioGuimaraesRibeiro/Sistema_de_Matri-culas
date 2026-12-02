package com.universidade.matriculas.service;

import com.universidade.matriculas.model.Disciplina;
import com.universidade.matriculas.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DisciplinaService {
    private final DisciplinaRepository repo;

    public DisciplinaService(DisciplinaRepository repo) { this.repo = repo; }

    public List<Disciplina> listar() { return repo.findAll(); }
    public Disciplina criar(Disciplina d) { return repo.save(d); }
    public Disciplina atualizar(String id, Disciplina d) { d.setId(id); return repo.save(d); }
    public void remover(String id) { repo.deleteById(id); }
}
