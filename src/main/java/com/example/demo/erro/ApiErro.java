package com.example.demo.erro;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.List;

/**
 * Formato único de erro devolvido pela API.
 */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ApiErro(
        Instant momento,
        int status,
        String mensagem,
        String caminho,
        List<String> detalhes
) {

    public static ApiErro de(int status, String mensagem, String caminho, List<String> detalhes) {
        return new ApiErro(Instant.now(), status, mensagem, caminho, detalhes);
    }
}
