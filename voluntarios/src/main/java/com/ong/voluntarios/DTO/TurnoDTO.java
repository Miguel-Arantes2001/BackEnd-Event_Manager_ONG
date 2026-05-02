package com.ong.voluntarios.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTOs do Turno.
 */
public class TurnoDTO {

    /**
     * Dados para CRIAR um turno (POST /turnos)
     */
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Request {

        @NotNull(message = "O ID do evento é obrigatório")
        private Long eventoId;

        @NotBlank(message = "A função do turno é obrigatória")
        private String funcao;

        @NotNull(message = "A data do turno é obrigatória")
        private LocalDate data;

        @NotNull(message = "O horário de início é obrigatório")
        private LocalTime horarioInicio;

        @NotNull(message = "O horário de fim é obrigatório")
        private LocalTime horarioFim;

        @Min(value = 1, message = "O turno deve ter pelo menos 1 vaga")
        private int maxVoluntarios;
    }

    /**
     * Dados do turno COM informações de vagas (exibido para o voluntário escolher).
     * Este é o DTO central para a experiência do usuário:
     * ele vê a função, horário e quantas vagas restam.
     */
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ComVagas {
        private Long id;
        private String funcao;
        private LocalDate data;
        private LocalTime horarioInicio;
        private LocalTime horarioFim;
        private int maxVoluntarios;
        private int vagasDisponiveis;   // Calculado dinamicamente
        private boolean estaLotado;     // true quando vagasDisponiveis == 0
    }
}