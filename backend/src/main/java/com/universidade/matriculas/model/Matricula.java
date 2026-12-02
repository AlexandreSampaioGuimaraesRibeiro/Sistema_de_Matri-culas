package com.universidade.matriculas.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Getter @Setter
@Document("matriculas")
@CompoundIndex(name = "aluno_oferta_unico", def = "{'alunoId': 1, 'ofertaId': 1}", unique = true)
public class Matricula {
    @Id
    private String id;
    private String alunoId;
    private String ofertaId;
    private String semestreId;
    private TipoMatricula tipo;
    private StatusMatricula status = StatusMatricula.ATIVA;
    private LocalDateTime data = LocalDateTime.now();
}
