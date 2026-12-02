package com.universidade.matriculas.service;

import com.universidade.matriculas.dto.MatriculaRequest;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.repository.MatriculaRepository;
import com.universidade.matriculas.repository.OfertaRepository;
import com.universidade.matriculas.repository.SemestreRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MatriculaService {
    public static final int MAX_OBRIGATORIAS = 4;
    public static final int MAX_OPTATIVAS = 2;

    private final MatriculaRepository matriculas;
    private final OfertaRepository ofertas;
    private final SemestreRepository semestres;
    private final CobrancaService cobranca;

    public MatriculaService(MatriculaRepository matriculas, OfertaRepository ofertas,
                            SemestreRepository semestres, CobrancaService cobranca) {
        this.matriculas = matriculas;
        this.ofertas = ofertas;
        this.semestres = semestres;
        this.cobranca = cobranca;
    }

    /**
     * US09. Passos:
     * 1. semestre da oferta deve estar ABERTO (RN02);
     * 2. sem matrícula ATIVA duplicada (RN08);
     * 3. até 4 OBRIGATORIAS e 2 OPTATIVAS por semestre (RN01);
     * 4. incremento atômico de inscritos com condição inscritos < 60 (RN03); se chegar a 60 -> LOTADA;
     * 5. salvar Matricula e chamar cobranca.notificar(...) (RN05).
     */
    public Matricula matricular(Aluno aluno, MatriculaRequest req) {
        throw new UnsupportedOperationException("TODO");
    }

    /** US10: só dentro do período (RN02); decrementa inscritos e volta oferta LOTADA -> ABERTA. */
    public void cancelar(Aluno aluno, String matriculaId) {
        throw new UnsupportedOperationException("TODO");
    }

    /** US11. */
    public List<Matricula> minhasMatriculas(Aluno aluno, String semestreId) {
        throw new UnsupportedOperationException("TODO");
    }

    /** US08. */
    public List<OfertaDisciplina> ofertasDoSemestre(String semestreId) {
        return ofertas.findBySemestreId(semestreId);
    }
}
