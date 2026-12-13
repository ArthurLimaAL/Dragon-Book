package com.example.demo.dragon;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Raridades possíveis de um dragão. Também é fácil de estender:
 * basta adicionar uma constante.
 */
public enum Raridade implements Rotulado {

    COMUM("Comum"),
    RARO("Raro"),
    EPICO("Épico"),
    LENDARIO("Lendário"),
    MITICO("Mítico");

    private final String rotulo;

    Raridade(String rotulo) {
        this.rotulo = rotulo;
    }

    @Override
    public String getRotulo() {
        return rotulo;
    }

    /**
     * Aceita "Épico", "EPICO", "epico", "Lendário" etc.
     */
    @JsonCreator
    public static Raridade de(String valor) {
        return Enums.porValor(Raridade.class, valor, "Raridade");
    }
}
