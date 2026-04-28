package com.treinoapi.exception;

public class TreinoNaoEncontradoException extends RuntimeException {

    public TreinoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
