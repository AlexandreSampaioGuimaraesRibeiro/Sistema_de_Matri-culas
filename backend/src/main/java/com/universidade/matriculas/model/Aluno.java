package com.universidade.matriculas.model;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter @Setter
public class Aluno extends Usuario {
    private String numeroMatricula;
    private String cursoId;

    public Aluno() { setPerfil(Perfil.ALUNO); }

    public Matricula matricular(String ofertaId, TipoMatricula tipo) {
        throw new UnsupportedOperationException("TODO: delegar para MatriculaService.matricular");
    }

    public void cancelarMatricula(String matriculaId) {
        throw new UnsupportedOperationException("TODO: delegar para MatriculaService.cancelar");
    }

    public List<Matricula> consultarMatriculas(String semestreId) {
        throw new UnsupportedOperationException("TODO: delegar para MatriculaService.minhasMatriculas");
    }
}
