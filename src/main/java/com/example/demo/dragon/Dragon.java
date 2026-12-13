package com.example.demo.dragon;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Um dragão do "livro de dragões".
 *
 * <p>Os elementos e as fontes ficam em tabelas filhas
 * ({@code dragon_elementos} e {@code dragon_fontes}),
 * porque um dragão pode ter mais de um de cada.</p>
 */
@Entity
@Table(name = "dragons", uniqueConstraints = {
        @UniqueConstraint(name = "uk_dragons_numero", columnNames = "numero")
})
@Getter
@Setter
@NoArgsConstructor
public class Dragon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "dragon_elementos", joinColumns = @JoinColumn(name = "dragon_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "elemento", nullable = false, length = 30)
    private Set<Elemento> elementos = new LinkedHashSet<>();

    /** Jeitos de obter o dragão: loja, evento e/ou procriação. */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "dragon_fontes", joinColumns = @JoinColumn(name = "dragon_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "fonte", nullable = false, length = 30)
    private Set<Fonte> fontes = new LinkedHashSet<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Raridade raridade;

    /** Número do dragão no livro. É único. */
    @Column(nullable = false)
    private Integer numero;

    /** URL da foto de perfil (por exemplo, um arquivo público do Supabase Storage). */
    @Column(name = "foto_perfil", nullable = false, length = 1000)
    private String fotoPerfil;

    @Column(nullable = false, columnDefinition = "text")
    private String descricao;

    public Dragon(String nome, Set<Elemento> elementos, Set<Fonte> fontes, Raridade raridade, Integer numero,
                  String fotoPerfil, String descricao) {
        this.nome = nome;
        this.elementos = new LinkedHashSet<>(elementos);
        this.fontes = new LinkedHashSet<>(fontes);
        this.raridade = raridade;
        this.numero = numero;
        this.fotoPerfil = fotoPerfil;
        this.descricao = descricao;
    }
}
