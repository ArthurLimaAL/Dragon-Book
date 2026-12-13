package com.example.demo.dragon;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Jeitos de obter um dragão. Um dragão pode ter mais de uma fonte
 * (por exemplo, ser vendido na loja e também sair por procriação).
 *
 * <p>Para adicionar uma fonte nova basta incluir uma constante aqui: a validação,
 * a busca por fonte e o endpoint {@code GET /api/dragons/opcoes} passam a
 * aceitá-la automaticamente.</p>
 */
public enum Fonte implements Rotulado {

    LOJA("Loja"),
    EVENTO("Evento"),
    PROCRIACAO("Procriação");

    private final String rotulo;

    Fonte(String rotulo) {
        this.rotulo = rotulo;
    }

    @Override
    public String getRotulo() {
        return rotulo;
    }

    /**
     * Aceita "Loja", "LOJA", "loja" e até "procriacao" no lugar de "Procriação".
     */
    @JsonCreator
    public static Fonte de(String valor) {
        return Enums.porValor(Fonte.class, valor, "Fonte");
    }
}
