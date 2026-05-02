package com.ong.voluntarios.repository;

import com.ong.voluntarios.model.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositório de Inscrição.
 */
@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {

    /**
     * Lista todos os inscritos de um turno, ordenados por nome.
     */
    List<Inscricao> findByTurnoIdOrderByNomeVoluntarioAsc(Long turnoId);

    /**
     * Verifica se um telefone já está inscrito em determinado turno.
     * É a base da regra: "Não permitir o mesmo telefone duas vezes no mesmo turno."
     */
    boolean existsByTurnoIdAndTelefone(Long turnoId, String telefone);

    /**
     * Lista todas as inscrições de um telefone (histórico do voluntário).
     * Útil para verificar em quais turnos uma pessoa está inscrita.
     */
    List<Inscricao> findByTelefone(String telefone);
}