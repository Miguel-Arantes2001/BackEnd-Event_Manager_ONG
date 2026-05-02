package com.ong.voluntarios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um turno de trabalho dentro de um evento.
 * Ex: "Turno da manhã - Separação de roupas - 08h às 12h - máx 5 voluntários"
 *
 * Relacionamentos:
 *   - Muitos Turnos pertencem a UM Evento  →  @ManyToOne
 *   - Um Turno possui MUITAS Inscrições    →  @OneToMany
 */
@Entity
@Table(name = "turnos")
@Getter
@Setter
@NoArgsConstructor
public class Turno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Função/atividade deste turno. Ex: "Separação de roupas", "Caixa", "Organização"
     */
    @NotBlank(message = "A função do turno é obrigatória")
    @Column(nullable = false)
    private String funcao;

    /**
     * Data específica deste turno (pode ser diferente da data principal do evento
     * em casos de eventos multi-dia)
     */
    @NotNull(message = "A data do turno é obrigatória")
    @Column(nullable = false)
    private LocalDate data;

    /**
     * Horário de início. Ex: 08:00
     */
    @NotNull(message = "O horário de início é obrigatório")
    @Column(name = "horario_inicio", nullable = false)
    private LocalTime horarioInicio;

    /**
     * Horário de fim. Ex: 12:00
     */
    @NotNull(message = "O horário de fim é obrigatório")
    @Column(name = "horario_fim", nullable = false)
    private LocalTime horarioFim;

    /**
     * Número máximo de voluntários permitidos neste turno.
     */
    @Min(value = 1, message = "O turno deve ter pelo menos 1 vaga")
    @Column(name = "max_voluntarios", nullable = false)
    private int maxVoluntarios;

    /**
     * Relação: Muitos turnos pertencem a um evento.
     * @JoinColumn define a coluna de chave estrangeira no banco: "evento_id"
     * fetch = LAZY → o evento só é carregado quando explicitamente acessado (performance)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evento_id", nullable = false)
    private Evento evento;

    /**
     * Relação: Um turno tem muitas inscrições.
     * cascade = ALL + orphanRemoval: se turno for deletado, inscrições também são.
     */
    @OneToMany(mappedBy = "turno", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Inscricao> inscricoes = new ArrayList<>();

    /**
     * Método auxiliar: retorna quantas vagas ainda estão disponíveis.
     * Calculado dinamicamente a partir das inscrições existentes.
     * Simples e sem necessidade de campo extra no banco.
     */
    public int getVagasDisponiveis() {
        return maxVoluntarios - inscricoes.size();
    }

    /**
     * Método auxiliar: verifica se ainda há vagas disponíveis.
     */
    public boolean temVagasDisponiveis() {
        return getVagasDisponiveis() > 0;
    }
}