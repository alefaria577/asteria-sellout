package br.com.asteria.sellout.exception;


public class EntidadeNaoEncontradaException extends Exception {

    public EntidadeNaoEncontradaException() {
        super();
    }

    public EntidadeNaoEncontradaException(String message) {
        super(message);
    }
}