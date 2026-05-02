package com.ong.voluntarios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Representa a inscrição de um voluntário em um turno.
 *
 * DECISÃO DE DESIGN:
 * Escolhi por NÃO criar uma entidade separada "Voluntario".
 * Os dados do voluntário (nome e telefone) ficam DENTRO da inscrição.
 *
 * Motivo: O sistema é propositalmente simples. Um voluntário não precisa
 * de cadastro. Ele simplesmente se inscreve informando nome e telefone.
 * Criar uma entidade Voluntario separada adicionaria complexidade sem
 * benefício real no MVP.
 *
 * Relacionamentos:
 *   - Muitas Inscrições pertencem a UM Turno  →  @ManyToOne
 *
 * Regra de unicidade:
 *   - O mesmo telefone NÃO pode se inscrever duas vezes no mesmo turno.
 *   - Garantido por constraint no banco + validação no Service.
 */
@Entity
@Table(
        name = "inscricoes",
        // Constraint de unicidade no banco: mesmo telefone não pode aparecer 2x no mesmo turno
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_telefone_turno",
                        columnNames = {"telefone", "turno_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Inscricao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome completo do voluntário."
     */
    @NotBlank(message = "O nome do voluntário é obrigatório")
    @Column(nullable = false)
    private String nomeVoluntario;

    /**
     * Telefone usado como identificador único do voluntário.
     * Evita duplicidade no mesmo turno e facilita contato.
     */
    @NotBlank(message = "O telefone do voluntário é obrigatório")
    @Column(nullable = false)
    private String telefone;

    /**
     * Data e hora em que a inscrição foi realizada.
     * Preenchida automaticamente pelo sistema.
     */
    @Column(name = "data_inscricao", nullable = false)
    private LocalDateTime dataInscricao;

    /**
     * Relação: Muitas inscrições pertencem a um turno.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "turno_id", nullable = false)
    private Turno turno;

    /**
     * Define a data de inscrição automaticamente antes de salvar no banco.
     */
    @PrePersist
    public void prePersist() {
        this.dataInscricao = LocalDateTime.now();
    }
}