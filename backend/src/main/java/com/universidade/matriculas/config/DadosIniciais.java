package com.universidade.matriculas.config;

import com.universidade.matriculas.model.Perfil;
import com.universidade.matriculas.model.Secretaria;
import com.universidade.matriculas.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Cria a secretaria padrão na primeira execução (quando ainda não existe nenhuma). */
@Component
public class DadosIniciais implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(DadosIniciais.class);

    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final String login;
    private final String senha;

    public DadosIniciais(UsuarioRepository usuarios, PasswordEncoder encoder,
                         @Value("${app.admin.login:secretaria}") String login,
                         @Value("${app.admin.senha:admin123}") String senha) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.login = login;
        this.senha = senha;
    }

    @Override
    public void run(String... args) {
        if (usuarios.existsByPerfil(Perfil.SECRETARIA)) return;
        Secretaria s = new Secretaria();
        s.setNome("Secretaria");
        s.setLogin(login);
        s.setSenhaHash(encoder.encode(senha));
        usuarios.save(s);
        log.warn("Secretaria padrão criada: login='{}'. Troque a senha padrão (app.admin.senha) fora do ambiente de testes.", login);
    }
}
