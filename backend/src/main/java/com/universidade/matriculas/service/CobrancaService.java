package com.universidade.matriculas.service;

import com.universidade.matriculas.model.Matricula;
import java.util.List;

/** Porta para o Sistema de Cobranças (sistema externo). */
public interface CobrancaService {
    void notificar(String alunoId, String semestreId, List<Matricula> matriculas);
}
