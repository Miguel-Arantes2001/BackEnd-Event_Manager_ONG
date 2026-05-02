package com.ong.voluntarios.controller;

import com.ong.voluntarios.DTO.EventoDTO;
import com.ong.voluntarios.service.EventoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Permite frontend em qualquer origem (desenvolvimento)
public class EventoController {

    private final EventoService eventoService;


    @PostMapping
    public ResponseEntity<EventoDTO.Resumo> criar(@Valid @RequestBody EventoDTO.Request request) {
        EventoDTO.Resumo criado = eventoService.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /**
     * Query param opcional: todos=true → lista todos os eventos (incluindo passados)
     */
    @GetMapping
    public ResponseEntity<List<EventoDTO.Resumo>> listar(
            @RequestParam(defaultValue = "false") boolean todos) {

        List<EventoDTO.Resumo> eventos = todos
                ? eventoService.listarTodos()
                : eventoService.listarProximos();

        return ResponseEntity.ok(eventos);
    }

    /**
     * Retorna o detalhe de um evento com todos os seus turnos e vagas.
     * O voluntário acessa isso ao clicar em um evento.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EventoDTO.Detalhe> buscarDetalhe(@PathVariable Long id) {
        return ResponseEntity.ok(eventoService.buscarDetalhe(id));
    }
}