package com.example.demo.dragon.dto;

import com.example.demo.dragon.Dragon;
import com.example.demo.dragon.Elemento;
import com.example.demo.dragon.Raridade;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Representação de um dragão devolvida pela API.
 */
public record DragonResponse(
        Long id,
        String nome,
        Set<Elemento> elementos,
        Raridade raridade,
        Integer numero,
        String fotoPerfil,
        String descricao
) {

    public static DragonResponse de(Dragon dragon) {
        return new DragonResponse(
                dragon.getId(),
                dragon.getNome(),
                new LinkedHashSet<>(dragon.getElementos()),
                dragon.getRaridade(),
                dragon.getNumero(),
                dragon.getFotoPerfil(),
                dragon.getDescricao());
    }

    public static List<DragonResponse> de(List<Dragon> dragoes) {
        return dragoes.stream().map(DragonResponse::de).toList();
    }
}
