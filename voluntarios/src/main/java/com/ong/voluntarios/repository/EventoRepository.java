package com.ong.voluntarios.repository;

import com.ong.voluntarios.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {

    /**
     * Busca eventos a partir de uma data (para listar apenas eventos futuros/presentes).
     */
    List<Evento> findByDataGreaterThanEqualOrderByDataAsc(LocalDate data);

    /**
     * Busca eventos pelo nome (busca parcial, case-insensitive).
     */
    List<Evento> findByNomeContainingIgnoreCase(String nome);
}