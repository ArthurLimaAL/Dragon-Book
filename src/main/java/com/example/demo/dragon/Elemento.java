package com.example.demo.dragon;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Elementos que um dragão pode ter.
 *
 * <p>Para adicionar um elemento novo basta incluir uma constante aqui: a validação,
 * a busca por elemento e o endpoint {@code GET /api/dragons/opcoes} passam a
 * aceitá-lo automaticamente.</p>
 */
public enum Elemento implements Rotulado {

    FOGO("Fogo"),
    AGUA("Água"),
    TERRA("Terra"),
    AR("Ar"),
    GELO("Gelo"),
    METAL("Metal"),
    NATUREZA("Natureza"),
    MAGIA("Magia"),
    LUZ("Luz"),
    TREVAS("Trevas"),
    GUERRA("Guerra"),
    SONHO("Sonho"),
    FELICIDADE("Felicidade"),
    BELEZA("Beleza"),
    CAOS("Caos");

    private final String rotulo;

    Elemento(String rotulo) {
        this.rotulo = rotulo;
    }

    @Override
    public String getRotulo() {
        return rotulo;
    }

    /**
     * Aceita "Fogo", "FOGO", "fogo" e até "agua" no lugar de "Água".
     */
    @JsonCreator
    public static Elemento de(String valor) {
        return Enums.porValor(Elemento.class, valor, "Elemento");
    }
}
