package com.universidade.matriculas.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@Document("cursos")
public class Curso {
    @Id
    private String id;
    private String nome;
    private int creditos;
    private List<String> disciplinaIds = new ArrayList<>();
}
