package com.example.demo.dragon;

import com.example.demo.dragon.dto.DragonRequest;
import com.example.demo.dragon.dto.DragonResponse;
import com.example.demo.dragon.dto.OpcoesResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dragons")
@RequiredArgsConstructor
public class DragonController {

    private final DragonService service;

    /**
     * Busca dragões. Todos os filtros são opcionais e podem ser combinados:
     * <ul>
     *   <li>{@code nome} - trecho do nome, sem diferenciar maiúsculas/minúsculas</li>
     *   <li>{@code elemento} - Fogo, Água, Terra... (nome ou rótulo)</li>
     *   <li>{@code raridade} - Comum, Raro, Épico, Lendário, Mítico</li>
     *   <li>{@code numero} - número exato do dragão no livro</li>
     *   <li>{@code fonte} - Loja, Evento ou Procriação (nome ou rótulo)</li>
     * </ul>
     * Exemplo: {@code GET /api/dragons?elemento=fogo&raridade=epico}
     */
    @GetMapping
    public List<DragonResponse> buscar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Elemento elemento,
            @RequestParam(required = false) Raridade raridade,
            @RequestParam(required = false) Integer numero,
            @RequestParam(required = false) Fonte fonte) {
        return service.buscar(nome, elemento, raridade, numero, fonte);
    }

    /**
     * Elementos, raridades e fontes aceitos, para o front-end montar os filtros.
     */
    @GetMapping("/opcoes")
    public OpcoesResponse opcoes() {
        return service.opcoes();
    }

    @GetMapping("/{id}")
    public DragonResponse buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DragonResponse criar(@Valid @RequestBody DragonRequest pedido) {
        return service.criar(pedido);
    }

    @PutMapping("/{id}")
    public DragonResponse atualizar(@PathVariable Long id, @Valid @RequestBody DragonRequest pedido) {
        return service.atualizar(id, pedido);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}
