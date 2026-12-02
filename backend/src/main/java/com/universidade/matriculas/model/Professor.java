package com.universidade.matriculas.model;

import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter @Setter
@Document("usuarios")
public class Professor extends Usuario {
    private String departamento;

    public Professor() { setPerfil(Perfil.PROFESSOR); }

    public List<Aluno> consultarAlunos(String ofertaId) {
        throw new UnsupportedOperationException("TODO: delegar para ProfessorService.alunosDaOferta");
    }
}
