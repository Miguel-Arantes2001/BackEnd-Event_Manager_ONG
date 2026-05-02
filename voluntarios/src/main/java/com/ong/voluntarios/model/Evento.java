package com.ong.voluntarios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um evento da ONG (bazar, arrecadação, etc.)
 *
 * Relacionamentos:
 *   - Um Evento possui MUITOS Turnos  →  @OneToMany
 *     Cada turno pertence a um único evento (cascade: se deletar evento, deleta turnos)
 */
@Entity
@Table(name = "eventos")
@Getter
@Setter
@NoArgsConstructor
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome do evento. Ex: "Bazar de Inverno 2026"
     */
    @NotBlank(message = "O nome do evento é obrigatório")
    @Column(nullable = false)
    private String nome;

    /**
     * Descrição do evento para orientar os voluntários
     */
    @Column(columnDefinition = "TEXT")
    private String descricao;

    /**
     * Data principal do evento (um evento pode ter turnos em datas diferentes)
     */
    @NotNull(message = "A data do evento é obrigatória")
    @Column(nullable = false)
    private LocalDate data;

    /**
     * Local onde o evento acontece."
     */
    @NotBlank(message = "O local do evento é obrigatório")
    @Column(nullable = false)
    private String local;

    /**
     * Relação: Um evento tem muitos turnos.
     * mappedBy = "evento" → o campo "evento" dentro de Turno é o dono da relação.
     * cascade = ALL → operações no evento se propagam para os turnos.
     * orphanRemoval = true → turnos sem evento são removidos do banco.
     */
    @OneToMany(mappedBy = "evento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Turno> turnos = new ArrayList<>();
}