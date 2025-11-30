package br.unipar.trabalhobackend.repository;

import br.unipar.trabalhobackend.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    Optional<Disciplina> findByCodigo(String codigo);
    List<Disciplina> findByProfessorId(Long professorId);
}
