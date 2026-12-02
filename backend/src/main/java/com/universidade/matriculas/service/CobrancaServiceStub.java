package com.universidade.matriculas.service;

import com.universidade.matriculas.model.Matricula;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

/** Implementação simulada: apenas registra a notificação em log (RN05). */
@Service
public class CobrancaServiceStub implements CobrancaService {
    private static final Logger log = LoggerFactory.getLogger(CobrancaServiceStub.class);

    @Override
    public void notificar(String alunoId, String semestreId, List<Matricula> matriculas) {
        log.info("[COBRANCA] aluno={} semestre={} disciplinas={}", alunoId, semestreId, matriculas.size());
    }
}
