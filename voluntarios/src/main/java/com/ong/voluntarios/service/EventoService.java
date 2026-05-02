package com.ong.voluntarios.service;

import com.ong.voluntarios.DTO.EventoDTO;
import com.ong.voluntarios.DTO.TurnoDTO;
import com.ong.voluntarios.model.Evento;
import com.ong.voluntarios.model.Turno;
import com.ong.voluntarios.exception.ExcecoesDeNegocio.RecursoNaoEncontradoException;
import com.ong.voluntarios.repository.EventoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository eventoRepository;

    /**
     * Cria um novo evento.
     */
    @Transactional
    public EventoDTO.Resumo criar(EventoDTO.Request request) {
        Evento evento = new Evento();
        evento.setNome(request.getNome());
        evento.setDescricao(request.getDescricao());
        evento.setData(request.getData());
        evento.setLocal(request.getLocal());

        Evento salvo = eventoRepository.save(evento);
        return toResumo(salvo);
    }

    /**
     * Lista todos os eventos futuros (a partir de hoje), ordenados por data.
     * Eventos passados são ocultados para não poluir a tela do voluntário.
     */
    @Transactional(readOnly = true)
    public List<EventoDTO.Resumo> listarProximos() {
        return eventoRepository
                .findByDataGreaterThanEqualOrderByDataAsc(LocalDate.now())
                .stream()
                .map(this::toResumo)
                .collect(Collectors.toList());
    }

    /**
     * Lista TODOS os eventos (para o coordenador/admin ver tudo).
     */
    @Transactional(readOnly = true)
    public List<EventoDTO.Resumo> listarTodos() {
        return eventoRepository
                .findAll()
                .stream()
                .map(this::toResumo)
                .collect(Collectors.toList());
    }

    /**
     * Retorna o detalhe completo de um evento, incluindo seus turnos com vagas.
     * Este é o endpoint que o voluntário acessa para escolher um turno.
     */
    @Transactional(readOnly = true)
    public EventoDTO.Detalhe buscarDetalhe(Long id) {
        Evento evento = buscarPorId(id);

        // Converte os turnos para o DTO com informação de vagas
        List<TurnoDTO.ComVagas> turnos = evento.getTurnos()
                .stream()
                .map(this::toTurnoComVagas)
                .collect(Collectors.toList());

        return new EventoDTO.Detalhe(
                evento.getId(),
                evento.getNome(),
                evento.getDescricao(),
                evento.getData(),
                evento.getLocal(),
                turnos
        );
    }

    /**
     * Busca entidade Evento por ID. Lança exceção se não encontrar.
     * Método auxiliar usado também por outros Services.
     */
    @Transactional(readOnly = true)
    public Evento buscarPorId(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Evento não encontrado com ID: " + id));
    }

    // ----- Métodos de conversão (entidade → DTO) -----

    private EventoDTO.Resumo toResumo(Evento evento) {
        return new EventoDTO.Resumo(
                evento.getId(),
                evento.getNome(),
                evento.getDescricao(),
                evento.getData(),
                evento.getLocal(),
                evento.getTurnos().size()
        );
    }

    private TurnoDTO.ComVagas toTurnoComVagas(Turno turno) {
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