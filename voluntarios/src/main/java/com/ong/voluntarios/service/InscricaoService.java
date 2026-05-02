package com.ong.voluntarios.service;

import com.ong.voluntarios.DTO.InscricaoDTO;
import com.ong.voluntarios.model.Inscricao;
import com.ong.voluntarios.model.Turno;
import com.ong.voluntarios.exception.ExcecoesDeNegocio.InscricaoDuplicadaException;
import com.ong.voluntarios.exception.ExcecoesDeNegocio.TurnoSemVagasException;
import com.ong.voluntarios.repository.InscricaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class InscricaoService {

    private final InscricaoRepository inscricaoRepository;
    private final TurnoService turnoService;

    /**
     * Inscreve um voluntário em um turno.
     *
     * Fluxo:
     *   1. Busca o turno (lança 404 se não existir)
     *   2. Verifica se há vagas disponíveis (lança 409 se lotado)
     *   3. Verifica se o telefone já está inscrito (lança 409 se duplicado)
     *   4. Salva a inscrição
     *   5. Retorna confirmação amigável
     *
     * @Transactional garante que tudo acontece atomicamente.
     * Se qualquer verificação falhar, nada é salvo no banco.
     */
    @Transactional
    public InscricaoDTO.Confirmacao inscrever(InscricaoDTO.Request request) {

        // Passo 1: Busca o turno (já lança RecursoNaoEncontradoException se não existir)
        Turno turno = turnoService.buscarPorId(request.getTurnoId());

        // Passo 2: REGRA - Verificar vagas disponíveis
        if (!turno.temVagasDisponiveis()) {
            throw new TurnoSemVagasException(
                    "Este turno já está cheio! Não há mais vagas para o turno de "
                            + turno.getFuncao() + ".");
        }

        // Passo 3: REGRA - Verificar duplicidade por telefone
        boolean jaInscrito = inscricaoRepository.existsByTurnoIdAndTelefone(
                turno.getId(), request.getTelefone());

        if (jaInscrito) {
            throw new InscricaoDuplicadaException(
                    "Este telefone já está inscrito neste turno! "
                            + "Cada voluntário pode se inscrever apenas uma vez por turno.");
        }

        // Passo 4: Cria e salva a inscrição
        Inscricao inscricao = new Inscricao();
        inscricao.setNomeVoluntario(request.getNomeVoluntario().trim());
        inscricao.setTelefone(request.getTelefone());
        inscricao.setTurno(turno);

        Inscricao salva = inscricaoRepository.save(inscricao);

        // Passo 5: Retorna confirmação com mensagem amigável
        return montarConfirmacao(salva, turno);
    }

    /**
     * Lista todos os voluntários inscritos em um turno.
     * Usado pelo admin para ver quem vai em cada turno.
     */
    @Transactional(readOnly = true)
    public List<InscricaoDTO.VoluntarioInscrito> listarPorTurno(Long turnoId) {
        // Valida se turno existe
        turnoService.buscarPorId(turnoId);

        return inscricaoRepository
                .findByTurnoIdOrderByNomeVoluntarioAsc(turnoId)
                .stream()
                .map(this::toVoluntarioInscrito)
                .collect(Collectors.toList());
    }

    /**
     * Monta uma mensagem de confirmação amigável e humanizada.
     */
    private InscricaoDTO.Confirmacao montarConfirmacao(Inscricao inscricao, Turno turno) {
        String horario = turno.getHorarioInicio() + " às " + turno.getHorarioFim();

        // Formata a data de forma amigável: "Sábado, 15/06/2025"
        DayOfWeek diaSemana = turno.getData().getDayOfWeek();
        String nomeDia = diaSemana.getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
        String dataFormatada = capitalizar(nomeDia) + ", "
                + turno.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        String mensagem = "Inscrição confirmada! Obrigado, "
                + inscricao.getNomeVoluntario() + "! "
                + "Até lá! 🎉";

        return new InscricaoDTO.Confirmacao(
                inscricao.getId(),
                inscricao.getNomeVoluntario(),
                inscricao.getTelefone(),
                turno.getEvento().getNome(),
                turno.getFuncao(),
                horario,
                dataFormatada,
                inscricao.getDataInscricao(),
                mensagem
        );
    }

    private InscricaoDTO.VoluntarioInscrito toVoluntarioInscrito(Inscricao inscricao) {
        return new InscricaoDTO.VoluntarioInscrito(
                inscricao.getId(),
                inscricao.getNomeVoluntario(),
                inscricao.getTelefone(),
                inscricao.getDataInscricao()
        );
    }

    private String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) return texto;
        return Character.toUpperCase(texto.charAt(0)) + texto.substring(1);
    }
}