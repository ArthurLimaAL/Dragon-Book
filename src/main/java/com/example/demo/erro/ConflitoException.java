package com.example.demo.erro;

/**
 * Lançada quando o pedido conflita com algo que já existe, como o número
 * de um dragão (vira HTTP 409).
 */
public class ConflitoException extends RuntimeException {

    public ConflitoException(String mensagem) {
        super(mensagem);
    }
}
