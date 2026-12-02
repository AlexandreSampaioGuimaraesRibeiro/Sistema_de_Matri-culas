package com.universidade.matriculas.service;

import com.universidade.matriculas.dto.CriarSemestreRequest;
import com.universidade.matriculas.model.Semestre;
import com.universidade.matriculas.repository.OfertaRepository;
import com.universidade.matriculas.repository.SemestreRepository;
import org.springframework.stereotype.Service;

@Service
public class SemestreService {
    private final SemestreRepository semestres;
    private final OfertaRepository ofertas;

    public SemestreService(SemestreRepository semestres, OfertaRepository ofertas) {
        this.semestres = semestres;
        this.ofertas = ofertas;
    }

    /** US06: cria o semestre e uma OfertaDisciplina para cada disciplina informada. */
    public Semestre gerarCurriculo(CriarSemestreRequest req) {
        throw new UnsupportedOperationException("TODO: salvar Semestre + ofertas (status ABERTA)");
    }

    /** US07: muda o semestre para ABERTO. */
    public Semestre abrirPeriodo(String semestreId) {
        throw new UnsupportedOperationException("TODO");
    }

    /** US07 / RN04: encerra o período; ofertas com < 3 inscritos -> CANCELADA, demais -> ATIVA. */
    public Semestre encerrarPeriodo(String semestreId) {
        throw new UnsupportedOperationException("TODO");
    }
}
