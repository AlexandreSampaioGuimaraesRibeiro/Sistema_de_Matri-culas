package com.universidade.matriculas.model;

import java.util.List;

public class Secretaria extends Usuario {

    public Secretaria() { setPerfil(Perfil.SECRETARIA); }

    public void gerarCurriculo(String semestreId, List<String> disciplinaIds) {
        throw new UnsupportedOperationException("TODO: delegar para SemestreService.gerarCurriculo");
    }

    public void abrirPeriodo(String semestreId) {
        throw new UnsupportedOperationException("TODO: delegar para SemestreService.abrirPeriodo");
    }

    public void encerrarPeriodo(String semestreId) {
        throw new UnsupportedOperationException("TODO: delegar para SemestreService.encerrarPeriodo");
    }
}
