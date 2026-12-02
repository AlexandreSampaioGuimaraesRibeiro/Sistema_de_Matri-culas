package com.universidade.matriculas.dto;

import com.universidade.matriculas.model.Perfil;

public record LoginResponse(String token, String nome, Perfil perfil) {}
