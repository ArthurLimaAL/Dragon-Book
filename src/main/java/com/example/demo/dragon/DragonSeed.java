package com.example.demo.dragon;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

/**
 * Popula a tabela com dragões de exemplo para facilitar os testes da API.
 *
 * <p>Só roda quando a propriedade {@code app.seed.enabled=true} e a tabela está vazia.
 * Para desligar (o padrão), não coloque nada ou deixe {@code app.seed.enabled=false}.</p>
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DragonSeed implements CommandLineRunner {

    private final DragonRepository repositorio;

    @Value("${app.seed.enabled:false}")
    private boolean ativo;

    @Override
    public void run(String... args) {
        if (!ativo) {
            return;
        }
        if (repositorio.count() > 0) {
            log.info("Seed ignorado: a tabela dragons já possui registros.");
            return;
        }

        List<Dragon> exemplos = List.of(
                new Dragon("Ignis", Set.of(Elemento.FOGO), Set.of(Fonte.LOJA), Raridade.COMUM, 1,
                        "https://placehold.co/400x400?text=Ignis",
                        "Filhote agitado que vive perto de vulcões e adora dormir em brasas mornas."),
                new Dragon("Aquor", Set.of(Elemento.AGUA), Set.of(Fonte.LOJA, Fonte.PROCRIACAO), Raridade.RARO, 2,
                        "https://placehold.co/400x400?text=Aquor",
                        "Dragão sereno das marés profundas. Consegue prever tempestades pelo cheiro do vento."),
                new Dragon("Petron", Set.of(Elemento.TERRA, Elemento.METAL), Set.of(Fonte.PROCRIACAO), Raridade.EPICO, 3,
                        "https://placehold.co/400x400?text=Petron",
                        "Escamas de pedra e veias de minério. Passa décadas dormindo embaixo das montanhas."),
                new Dragon("Zephyros", Set.of(Elemento.AR, Elemento.SONHO), Set.of(Fonte.EVENTO), Raridade.LENDARIO, 4,
                        "https://placehold.co/400x400?text=Zephyros",
                        "Quase invisível enquanto voa. Dizem que suas asas espalham sonhos bons pelas vilas."),
                new Dragon("Glacies", Set.of(Elemento.GELO, Elemento.AGUA), Set.of(Fonte.EVENTO, Fonte.PROCRIACAO), Raridade.RARO, 5,
                        "https://placehold.co/400x400?text=Glacies",
                        "Vive nos picos gelados e esculpe o próprio ninho em cristais de gelo eterno."),
                new Dragon("Umbra", Set.of(Elemento.TREVAS, Elemento.CAOS), Set.of(Fonte.EVENTO), Raridade.MITICO, 6,
                        "https://placehold.co/400x400?text=Umbra",
                        "Dragão lendário das noites sem lua. Ninguém sabe se é real ou apenas uma lenda antiga."));

        repositorio.saveAll(exemplos);
        log.info("Seed concluído: {} dragões de exemplo criados.", exemplos.size());
    }
}
