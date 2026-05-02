package com.ong.voluntarios.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * DTOs do Evento.
 *
 * Separamos em Request (o que recebemos) e Response (o que devolvemos).
 * Isso evita expor campos internos da entidade e nos dá controle total
 * sobre o que entra e sai da API.
 */
public class EventoDTO {

    /**
     * Dados para CRIAR um evento (POST /eventos)
     */
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Request {

        @NotBlank(message = "O nome do evento é obrigatório")
        private String nome;

        private String descricao;

        @NotNull(message = "A data do evento é obrigatória")
        private LocalDate data;

        @NotBlank(message = "O local do evento é obrigatório")
        private String local;
    }

    /**
     * Dados retornados na LISTAGEM de eventos (GET /eventos)
     * Versão resumida — sem os turnos para não sobrecarregar a resposta.
     */
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Resumo {
        private Long id;
        private String nome;
        private String descricao;
        private LocalDate data;
        private String local;
        private int totalTurnos;
    }

    /**
     * Dados retornados no DETALHE de um evento (GET /eventos/{id})
     * Versão completa — inclui os turnos com suas vagas disponíveis.
     */
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Detalhe {
        private Long id;
        private String nome;
        private String descricao;
        private LocalDate data;
        private String local;
        private List<TurnoDTO.ComVagas> turnos;
    }
}