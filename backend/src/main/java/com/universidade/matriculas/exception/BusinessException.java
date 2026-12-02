package com.universidade.matriculas.exception;

/** Violação de regra de negócio (RN01 a RN09). */
public class BusinessException extends RuntimeException {
    public BusinessException(String mensagem) { super(mensagem); }
}
