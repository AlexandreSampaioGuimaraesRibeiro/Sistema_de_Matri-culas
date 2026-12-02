package com.universidade.matriculas.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.crypto.password.PasswordEncoder;

@Getter @Setter
@Document("usuarios")
public abstract class Usuario {
    @Id
    private String id;
    private String nome;
    @Indexed(unique = true)
    private String login;
    private String senhaHash;
    private Perfil perfil;

    /** Compara a senha informada com o hash armazenado. */
    public boolean autenticar(String senha, PasswordEncoder encoder) {
        return encoder.matches(senha, senhaHash);
    }
}
