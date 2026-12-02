package com.universidade.matriculas.repository;

import com.universidade.matriculas.model.*;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface SemestreRepository extends MongoRepository<Semestre, String> {

}
