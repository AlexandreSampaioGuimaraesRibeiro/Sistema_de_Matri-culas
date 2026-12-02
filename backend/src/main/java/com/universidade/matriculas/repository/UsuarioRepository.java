package com.universidade.matriculas.repository;

import com.universidade.matriculas.model.Perfil;
import com.universidade.matriculas.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    Optional<Usuario> findByLogin(String login);
    boolean existsByPerfil(Perfil perfil);
}
