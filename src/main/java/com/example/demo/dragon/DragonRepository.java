package com.example.demo.dragon;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DragonRepository extends JpaRepository<Dragon, Long> {

    boolean existsByNumero(Integer numero);

    boolean existsByNumeroAndIdNot(Integer numero, Long id);

    /**
     * Busca por qualquer combinação de filtros. Um filtro {@code null} é ignorado.
     * O nome é comparado por "contém", sem diferenciar maiúsculas de minúsculas.
     */
    @Query("""
            select distinct d
            from Dragon d
            left join d.elementos e
            where (:nome is null or lower(d.nome) like lower(concat('%', :nome, '%')))
              and (:elemento is null or e = :elemento)
              and (:raridade is null or d.raridade = :raridade)
              and (:numero is null or d.numero = :numero)
            order by d.numero
            """)
    List<Dragon> buscar(@Param("nome") String nome,
                        @Param("elemento") Elemento elemento,
                        @Param("raridade") Raridade raridade,
                        @Param("numero") Integer numero);
}
