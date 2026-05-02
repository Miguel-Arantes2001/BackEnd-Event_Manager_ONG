package com.ong.voluntarios.controller;

import com.ong.voluntarios.DTO.InscricaoDTO;
import com.ong.voluntarios.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InscricaoController {

    private final InscricaoService inscricaoService;

    /**
     * POST /inscricoes
     * Inscreve um voluntário em um turno.
     *
     * Este é o endpoint mais importante do sistema.
     * Recebe: turnoId + nome + telefone
     * Retorna: confirmação com todos os detalhes da inscrição
     *
     * Pode retornar:
     *   201 - Inscrição realizada com sucesso
     *   404 - Turno não encontrado
     *   409 - Turno lotado OU telefone já inscrito
     *   400 - Dados inválidos (nome ou telefone em branco, etc.)
     */
    @PostMapping("/inscricoes")
    public ResponseEntity<InscricaoDTO.Confirmacao> inscrever(
            @Valid @RequestBody InscricaoDTO.Request request) {

        InscricaoDTO.Confirmacao confirmacao = inscricaoService.inscrever(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(confirmacao);
    }

    /**
     * GET /turnos/{turnoId}/inscricoes
     * Lista os voluntários inscritos em um turno.
     * Usado pelo admin para visualizar e imprimir a lista do turno.
     */
    @GetMapping("/turnos/{turnoId}/inscricoes")
    public ResponseEntity<List<InscricaoDTO.VoluntarioInscrito>> listarPorTurno(
            @PathVariable Long turnoId) {

        return ResponseEntity.ok(inscricaoService.listarPorTurno(turnoId));
    }
}