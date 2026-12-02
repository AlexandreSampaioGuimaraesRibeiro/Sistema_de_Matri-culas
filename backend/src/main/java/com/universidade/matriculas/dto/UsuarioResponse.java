package com.universidade.matriculas.dto;

import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Perfil;
import com.universidade.matriculas.model.Professor;
import com.universidade.matriculas.model.Usuario;

/** Resposta pública de um usuário: nunca inclui a senha (nem o hash). */
public record UsuarioResponse(String id, String nome, String login, Perfil perfil,
                              String numeroMatricula, String cursoId, String departamento) {

    public static UsuarioResponse de(Usuario u) {
        String numero = null, curso = null, depto = null;
        if (u instanceof Aluno a) { numero = a.getNumeroMatricula(); curso = a.getCursoId(); }
        if (u instanceof Professor p) { depto = p.getDepartamento(); }
        return new UsuarioResponse(u.getId(), u.getNome(), u.getLogin(), u.getPerfil(), numero, curso, depto);
    }
}
