package com.ong.voluntarios.controller;

import com.ong.voluntarios.DTO.TurnoDTO;
import com.ong.voluntarios.service.TurnoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TurnoController {

    private final TurnoService turnoService;

    @PostMapping("/turnos")
    public ResponseEntity<TurnoDTO.ComVagas> criar(@Valid @RequestBody TurnoDTO.Request request) {
        TurnoDTO.ComVagas criado = turnoService.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /**
     * Lista os turnos de um evento com informação de vagas.
     * URL aninhada porque turno sempre pertence a um evento.
     */
    @GetMapping("/eventos/{eventoId}/turnos")
    public ResponseEntity<List<TurnoDTO.ComVagas>> listarPorEvento(@PathVariable Long eventoId) {
        return ResponseEntity.ok(turnoService.listarPorEvento(eventoId));
    }
}