package com.universidade.matriculas.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter @Setter
@Document("ofertas")
public class OfertaDisciplina {
    public static final int VAGAS_MAXIMAS = 60;
    public static final int MINIMO_ALUNOS = 3;

    @Id
    private String id;
    private String disciplinaId;
    private String semestreId;
    private String professorId;
    private int vagasMaximas = VAGAS_MAXIMAS;
    private int minimoAlunos = MINIMO_ALUNOS;
    private int inscritos;
    private StatusOferta status = StatusOferta.ABERTA;

    public boolean temVaga() {
        return inscritos < vagasMaximas;
    }

    public boolean atingiuMinimo() {
        return inscritos >= minimoAlunos;
    }
}
