package br.unipar.trabalhobackend.repository;

import br.unipar.trabalhobackend.model.AulasDadas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AulasDadasRepository extends JpaRepository<AulasDadas, Long> {
    long countByDisciplinaId(Long disciplinaId);
}
