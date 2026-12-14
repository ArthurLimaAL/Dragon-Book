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
 * Linha da tabela {@code dragon_fontes}: uma por dragão, com a primeira
 * fonte em {@code fonte} e a segunda (se houver) em {@code fonte_2}.
 *
 * <p>É a estrutura escolhida para facilitar a leitura direto no Supabase.
 * O preço dela: um dragão tem no máximo duas fontes.</p>
 */
@Entity
@Table(name = "dragon_fontes")
@Getter
@NoArgsConstructor
public class DragonFontes {

    @Id
    @Column(name = "dragon_id")
    private Long dragonId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "dragon_id")
    private Dragon dragon;

    @Enumerated(EnumType.STRING)
    @Column(name = "fonte", nullable = false, length = 30)
    private Fonte fonte;

    @Enumerated(EnumType.STRING)
    @Column(name = "fonte_2", length = 30)
    private Fonte fonte2;

    public DragonFontes(Dragon dragon) {
        this.dragon = dragon;
    }

    /** Guarda de uma a duas fontes nas duas colunas. */
    public void definir(Collection<Fonte> fontes) {
        if (fontes == null || fontes.isEmpty() || fontes.size() > 2) {
            throw new IllegalArgumentException("Um dragão deve ter uma ou duas fontes.");
        }
        var iterador = fontes.iterator();
        this.fonte = iterador.next();
        this.fonte2 = iterador.hasNext() ? iterador.next() : null;
    }

    /** As fontes guardadas, na ordem das colunas. */
    public Set<Fonte> valores() {
        Set<Fonte> valores = new LinkedHashSet<>();
        if (fonte != null) {
            valores.add(fonte);
        }
        if (fonte2 != null) {
            valores.add(fonte2);
        }
        return valores;
    }
}
