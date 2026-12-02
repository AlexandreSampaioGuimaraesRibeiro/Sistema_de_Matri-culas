package com.universidade.matriculas.repository;

import com.universidade.matriculas.model.*;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {
    List<Matricula> findByAlunoIdAndSemestreId(String alunoId, String semestreId);
    List<Matricula> findByOfertaIdAndStatus(String ofertaId, StatusMatricula status);
    boolean existsByAlunoIdAndOfertaIdAndStatus(String alunoId, String ofertaId, StatusMatricula status);
    long countByAlunoIdAndSemestreIdAndTipoAndStatus(String alunoId, String semestreId, TipoMatricula tipo, StatusMatricula status);
}
