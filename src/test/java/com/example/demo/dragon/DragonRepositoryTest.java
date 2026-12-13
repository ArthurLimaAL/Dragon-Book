package com.example.demo.dragon;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Testa a consulta de busca direto no banco (H2 em memória).
 */
@DataJpaTest
class DragonRepositoryTest {

    @Autowired
    private DragonRepository repositorio;

    @BeforeEach
    void popular() {
        repositorio.deleteAll();
        repositorio.saveAll(List.of(
                new Dragon("Ignis", Set.of(Elemento.FOGO), Set.of(Fonte.LOJA), Raridade.COMUM, 1, "foto-ignis", "Dragão de fogo."),
                new Dragon("Aquor", Set.of(Elemento.AGUA), Set.of(Fonte.LOJA), Raridade.RARO, 2, "foto-aquor", "Dragão de água."),
                new Dragon("Petron", Set.of(Elemento.TERRA, Elemento.METAL), Set.of(Fonte.PROCRIACAO), Raridade.EPICO, 3, "foto-petron", "Dragão de pedra."),
                new Dragon("Glacies", Set.of(Elemento.GELO, Elemento.AGUA), Set.of(Fonte.EVENTO, Fonte.PROCRIACAO), Raridade.RARO, 4, "foto-glacies", "Dragão de gelo.")));
    }

    @Test
    @DisplayName("sem filtros devolve todos, em ordem de número")
    void semFiltros() {
        List<Dragon> encontrados = repositorio.buscar(null, null, null, null, null);

        assertThat(encontrados)
                .extracting(Dragon::getNumero)
                .containsExactly(1, 2, 3, 4);
    }

    @Test
    @DisplayName("busca por trecho do nome, sem diferenciar maiúsculas")
    void porNome() {
        assertThat(repositorio.buscar("IGN", null, null, null, null))
                .extracting(Dragon::getNome)
                .containsExactly("Ignis");
    }

    @Test
    @DisplayName("busca por elemento devolve todos os dragões daquele elemento")
    void porElemento() {
        assertThat(repositorio.buscar(null, Elemento.AGUA, null, null, null))
                .extracting(Dragon::getNome)
                .containsExactly("Aquor", "Glacies");
    }

    @Test
    @DisplayName("busca por raridade")
    void porRaridade() {
        assertThat(repositorio.buscar(null, null, Raridade.RARO, null, null))
                .extracting(Dragon::getNome)
                .containsExactly("Aquor", "Glacies");
    }

    @Test
    @DisplayName("busca por número exato")
    void porNumero() {
        assertThat(repositorio.buscar(null, null, null, 3, null))
                .extracting(Dragon::getNome)
                .containsExactly("Petron");
    }

    @Test
    @DisplayName("combina nome, elemento e raridade")
    void comFiltrosCombinados() {
        assertThat(repositorio.buscar("Glac", Elemento.AGUA, Raridade.RARO, null, null))
                .extracting(Dragon::getNome)
                .containsExactly("Glacies");
    }

    @Test
    @DisplayName("busca por fonte")
    void porFonte() {
        assertThat(repositorio.buscar(null, null, null, null, Fonte.PROCRIACAO))
                .extracting(Dragon::getNome)
                .containsExactly("Petron", "Glacies");
    }

    @Test
    @DisplayName("quando nada casa, devolve lista vazia")
    void semResultado() {
        assertThat(repositorio.buscar("NenhumDragao", null, null, null, null)).isEmpty();
    }
}
