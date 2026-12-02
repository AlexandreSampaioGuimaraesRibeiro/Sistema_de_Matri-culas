package com.universidade.matriculas.service;

import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.model.Professor;
import com.universidade.matriculas.repository.MatriculaRepository;
import com.universidade.matriculas.repository.OfertaRepository;
import com.universidade.matriculas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfessorService {
    private final OfertaRepository ofertas;
    private final MatriculaRepository matriculas;
    private final UsuarioRepository usuarios;

    public ProfessorService(OfertaRepository ofertas, MatriculaRepository matriculas, UsuarioRepository usuarios) {
        this.ofertas = ofertas;
        this.matriculas = matriculas;
        this.usuarios = usuarios;
    }

    /** US13: ofertas lecionadas pelo professor logado. */
    public List<OfertaDisciplina> minhasOfertas(Professor professor) {
        return ofertas.findByProfessorId(professor.getId());
    }

    /** US13 / RN07: só retorna alunos se a oferta pertence ao professor. */
    public List<Aluno> alunosDaOferta(Professor professor, String ofertaId) {
        throw new UnsupportedOperationException("TODO");
    }
}
