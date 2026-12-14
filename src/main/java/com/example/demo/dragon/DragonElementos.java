package com.example.demo.dragon;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Linha da tabela {@code dragon_elementos}: uma por dragão, com o primeiro
 * elemento em {@code elemento} e o segundo (se houver) em {@code elemento_2}.
 *
 * <p>É a estrutura escolhida para facilitar a leitura direto no Supabase.
 * O preço dela: um dragão tem no máximo dois elementos.</p>
 */
@Entity
@Table(name = "dragon_elementos")
@Getter
@NoArgsConstructor
public class DragonElementos {

    @Id
    @Column(name = "dragon_id")
    private Long dragonId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "dragon_id")
    private Dragon dragon;

    @Enumerated(EnumType.STRING)
    @Column(name = "elemento", nullable = false, length = 30)
    private Elemento elemento;

    @Enumerated(EnumType.STRING)
    @Column(name = "elemento_2", length = 30)
    private Elemento elemento2;

    public DragonElementos(Dragon dragon) {
        this.dragon = dragon;
    }

    /** Guarda de um a dois elementos nas duas colunas. */
    public void definir(Collection<Elemento> elementos) {
        if (elementos == null || elementos.isEmpty() || elementos.size() > 2) {
            throw new IllegalArgumentException("Um dragão deve ter um ou dois elementos.");
        }
        var iterador = elementos.iterator();
        this.elemento = iterador.next();
        this.elemento2 = iterador.hasNext() ? iterador.next() : null;
    }

    /** Os elementos guardados, na ordem das colunas. */
    public Set<Elemento> valores() {
        Set<Elemento> valores = new LinkedHashSet<>();
        if (elemento != null) {
            valores.add(elemento);
        }
        if (elemento2 != null) {
            valores.add(elemento2);
        }
        return valores;
    }
}
