package com.example.demo.dragon;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Converte texto vindo da API (query string ou JSON) para um enum do domínio,
 * ignorando maiúsculas/minúsculas, acentos e espaços nas pontas.
 */
final class Enums {

    private Enums() {
    }

    /**
     * @return a constante correspondente, ou {@code null} se o valor vier vazio.
     * @throws IllegalArgumentException quando o valor não corresponde a nenhuma constante.
     */
    static <E extends Enum<E> & Rotulado> E porValor(Class<E> tipo, String valor, String nomeDoCampo) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        String procurado = normalizar(valor);
        return Arrays.stream(tipo.getEnumConstants())
                .filter(constante -> normalizar(constante.name()).equals(procurado)
                        || normalizar(constante.getRotulo()).equals(procurado))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        nomeDoCampo + " inválido: '" + valor.trim() + "'. Valores aceitos: " + rotulos(tipo) + "."));
    }

    static <E extends Enum<E> & Rotulado> String rotulos(Class<E> tipo) {
        return Arrays.stream(tipo.getEnumConstants())
                .map(Rotulado::getRotulo)
                .collect(Collectors.joining(", "));
    }

    private static String normalizar(String valor) {
        return Normalizer.normalize(valor, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .trim()
                .toUpperCase(Locale.ROOT);
    }
}
