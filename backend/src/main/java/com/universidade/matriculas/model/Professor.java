package com.universidade.matriculas.model;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter @Setter
public class Professor extends Usuario {
    private String departamento;

    public Professor() { setPerfil(Perfil.PROFESSOR); }

    public List<Aluno> consultarAlunos(String ofertaId) {
        throw new UnsupportedOperationException("TODO: delegar para ProfessorService.alunosDaOferta");
    }
}
