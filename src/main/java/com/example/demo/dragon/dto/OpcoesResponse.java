package com.example.demo.dragon.dto;

import com.example.demo.dragon.Elemento;
import com.example.demo.dragon.Fonte;
import com.example.demo.dragon.Raridade;

import java.util.Arrays;
import java.util.List;

/**
 * Listas de elementos, raridades e fontes aceitos, para o front-end montar os filtros
 * sem precisar repetir esses valores no código.
 */
public record OpcoesResponse(List<Opcao> elementos, List<Opcao> raridades, List<Opcao> fontes) {

    public record Opcao(String valor, String rotulo) {
    }

    public static OpcoesResponse de() {
        return new OpcoesResponse(
                Arrays.stream(Elemento.values()).map(e -> new Opcao(e.name(), e.getRotulo())).toList(),
                Arrays.stream(Raridade.values()).map(r -> new Opcao(r.name(), r.getRotulo())).toList(),
                Arrays.stream(Fonte.values()).map(f -> new Opcao(f.name(), f.getRotulo())).toList());
    }
}
