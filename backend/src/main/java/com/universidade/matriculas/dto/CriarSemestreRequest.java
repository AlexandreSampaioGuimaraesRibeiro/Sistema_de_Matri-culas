package com.universidade.matriculas.dto;

import java.time.LocalDate;
import java.util.List;

public record CriarSemestreRequest(int ano, int periodo, LocalDate inicioMatricula,
                                   LocalDate fimMatricula, List<OfertaItem> ofertas) {
    public record OfertaItem(String disciplinaId, String professorId) {}
}
