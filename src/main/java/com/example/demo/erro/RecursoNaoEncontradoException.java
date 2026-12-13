package com.example.demo.erro;

/**
 * Lançada quando o recurso pedido não existe (vira HTTP 404).
 */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
