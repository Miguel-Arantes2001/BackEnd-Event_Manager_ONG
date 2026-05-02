package com.ong.voluntarios.repository;

import com.ong.voluntarios.model.Turno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositório de Turno.
 */
@Repository
public interface TurnoRepository extends JpaRepository<Turno, Long> {

    /**
     * Busca todos os turnos de um evento específico, ordenados por data e horário.
     */
    List<Turno> findByEventoIdOrderByDataAscHorarioInicioAsc(Long eventoId);

    /**
     * Busca turnos com vagas disponíveis para um evento.
     * Usa JPQL (Java Persistence Query Language) para query mais complexa.
     */
    @Query("""
            SELECT t FROM Turno t
            WHERE t.evento.id = :eventoId
            AND t.maxVoluntarios > (SELECT COUNT(i) FROM Inscricao i WHERE i.turno = t)
            ORDER BY t.data ASC, t.horarioInicio ASC
            """)
    List<Turno> findTurnosComVagasByEventoId(@Param("eventoId") Long eventoId);
}