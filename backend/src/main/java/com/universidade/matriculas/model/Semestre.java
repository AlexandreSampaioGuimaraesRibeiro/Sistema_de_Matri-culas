package com.universidade.matriculas.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;

@Getter @Setter
@Document("semestres")
public class Semestre {
    @Id
    private String id;
    private int ano;
    private int periodo;
    private LocalDate inicioMatricula;
    private LocalDate fimMatricula;
    private StatusPeriodo status = StatusPeriodo.FECHADO;

    public boolean estaAberto() {
        return status == StatusPeriodo.ABERTO;
    }
}
