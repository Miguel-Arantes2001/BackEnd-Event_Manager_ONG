package com.ong.voluntarios.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTOs da Inscrição.
 */
public class InscricaoDTO {

    /**
     * Dados que o voluntário informa para se inscrever.
     */
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Request {

        @NotNull(message = "O ID do turno é obrigatório")
        private Long turnoId;

        @NotBlank(message = "O nome é obrigatório")
        private String nomeVoluntario;

        /**
         * Telefone: aceita apenas dígitos, entre 10 e 11 caracteres.
         */
        @NotBlank(message = "O telefone é obrigatório")
        @Pattern(
                regexp = "\\d{10,11}",
                message = "Telefone deve conter apenas números (10 ou 11 dígitos)"
        )
        private String telefone;
    }

    /**
     * Confirmação retornada após inscrição bem-sucedida.
     * Contém tudo que o voluntário precisa saber.
     */
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Confirmacao {
        private Long inscricaoId;
        private String nomeVoluntario;
        private String telefone;
        private String nomeEvento;
        private String funcaoTurno;
        private String horario;           // Ex: "08:00 às 12:00"
        private String dataFormatada;     // Ex: "Sábado, 15/06/2025"
        private LocalDateTime dataInscricao;
        private String mensagem;          // Ex: "Inscrição confirmada! Obrigado!"
    }

    /**
     * Dados de um voluntário inscrito (para o coordenador ver a lista do turno).
     */
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VoluntarioInscrito {
        private Long inscricaoId;
        private String nomeVoluntario;
        private String telefone;
        private LocalDateTime dataInscricao;
    }
}