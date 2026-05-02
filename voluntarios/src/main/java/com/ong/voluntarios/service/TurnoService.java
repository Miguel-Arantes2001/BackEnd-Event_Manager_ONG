package com.ong.voluntarios.service;

import com.ong.voluntarios.DTO.TurnoDTO;
import com.ong.voluntarios.model.Evento;
import com.ong.voluntarios.model.Turno;
import com.ong.voluntarios.exception.ExcecoesDeNegocio.RecursoNaoEncontradoException;
import com.ong.voluntarios.repository.TurnoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class TurnoService {

    private final TurnoRepository turnoRepository;
    private final EventoService eventoService;

    /**
     * Cria um novo turno vinculado a um evento.
     */
    @Transactional
    public TurnoDTO.ComVagas criar(TurnoDTO.Request request) {
        // Valida se o evento existe antes de criar o turno
        Evento evento = eventoService.buscarPorId(request.getEventoId());

        Turno turno = new Turno();
        turno.setFuncao(request.getFuncao());
        turno.setData(request.getData());
        turno.setHorarioInicio(request.getHorarioInicio());
        turno.setHorarioFim(request.getHorarioFim());
        turno.setMaxVoluntarios(request.getMaxVoluntarios());
        turno.setEvento(evento);

        Turno salvo = turnoRepository.save(turno);
        return toComVagas(salvo);
    }

    /**
     * Lista os turnos de um evento com informação de vagas disponíveis.
     */
    @Transactional(readOnly = true)
    public List<TurnoDTO.ComVagas> listarPorEvento(Long eventoId) {
        // Garante que o evento existe
        eventoService.buscarPorId(eventoId);

        return turnoRepository
                .findByEventoIdOrderByDataAscHorarioInicioAsc(eventoId)
                .stream()
                .map(this::toComVagas)
                .collect(Collectors.toList());
    }

    /**
     * Busca entidade Turno por ID. Lança exceção se não encontrar.
     * Método auxiliar usado pelo InscricaoService.
     */
    @Transactional(readOnly = true)
    public Turno buscarPorId(Long id) {
        return turnoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Turno não encontrado com ID: " + id));
    }

    // ----- Conversão -----

    private TurnoDTO.ComVagas toComVagas(Turno turno) {
        int vagasDisponiveis = turno.getVagasDisponiveis();
        return new TurnoDTO.ComVagas(
                turno.getId(),
                turno.getFuncao(),
                turno.getData(),
                turno.getHorarioInicio(),
                turno.getHorarioFim(),
                turno.getMaxVoluntarios(),
                vagasDisponiveis,
                vagasDisponiveis == 0
        );
    }
}