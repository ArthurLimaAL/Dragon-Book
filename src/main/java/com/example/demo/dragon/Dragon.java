package com.example.demo.dragon;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

/**
 * Um dragão do "livro de dragões".
 *
 * <p>Os elementos ficam na tabela {@code dragon_elementos} e as fontes na
 * {@code dragon_fontes}, uma linha por dragão: o primeiro valor na coluna
 * principal ({@code elemento}/{@code fonte}) e o segundo, se houver, em
 * {@code elemento_2}/{@code fonte_2}. Para o resto do código, os dois
 * continuam sendo conjuntos ({@link #getElementos()} e {@link #getFontes()}).</p>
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

    @OneToOne(mappedBy = "dragon", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private DragonElementos elementosRow;

    /** Jeitos de obter o dragão: loja, evento e/ou procriação (no máximo dois). */
    @OneToOne(mappedBy = "dragon", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private DragonFontes fontesRow;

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
        setElementos(elementos);
        setFontes(fontes);
        this.raridade = raridade;
        this.numero = numero;
        this.fotoPerfil = fotoPerfil;
        this.descricao = descricao;
    }

    public Set<Elemento> getElementos() {
        return elementosRow == null ? Set.of() : elementosRow.valores();
    }

    public void setElementos(Set<Elemento> elementos) {
        if (elementosRow == null) {
            elementosRow = new DragonElementos(this);
        }
        elementosRow.definir(elementos);
    }

    public Set<Fonte> getFontes() {
        return fontesRow == null ? Set.of() : fontesRow.valores();
    }

    public void setFontes(Set<Fonte> fontes) {
        if (fontesRow == null) {
            fontesRow = new DragonFontes(this);
        }
        fontesRow.definir(fontes);
    }
}
