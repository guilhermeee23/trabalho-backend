package br.unipar.trabalhobackend.repository;

import br.unipar.trabalhobackend.model.AulasDadasPresencas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AulasDadasPresencasRepository extends JpaRepository<AulasDadasPresencas, Long> {
    List<AulasDadasPresencas> findByAulaDadaId(Long aulaDadaId);
}
