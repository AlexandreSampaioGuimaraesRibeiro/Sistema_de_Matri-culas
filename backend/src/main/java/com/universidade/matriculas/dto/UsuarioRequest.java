package com.universidade.matriculas.dto;

import jakarta.validation.constraints.NotBlank;

/** Usado para cadastrar alunos e professores (campos específicos são opcionais). */
public record UsuarioRequest(@NotBlank String nome, @NotBlank String login, @NotBlank String senha,
                             String numeroMatricula, String cursoId, String departamento) {}
