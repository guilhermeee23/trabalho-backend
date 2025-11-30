package br.unipar.trabalhobackend.service;


import br.unipar.trabalhobackend.exception.ResourceNotFoundException;
import br.unipar.trabalhobackend.model.AlunoDisciplina;
import br.unipar.trabalhobackend.model.Disciplina;
import br.unipar.trabalhobackend.repository.AlunoDisciplinaRepository;
import br.unipar.trabalhobackend.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DisciplinaService {
    private final DisciplinaRepository disciplinaRepository;
    private final AlunoDisciplinaRepository alunoDisciplinaRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository, AlunoDisciplinaRepository alunoDisciplinaRepository) {

        this.disciplinaRepository = disciplinaRepository;
        this.alunoDisciplinaRepository = alunoDisciplinaRepository;

    }
    public Disciplina criar(Disciplina d) {

        return disciplinaRepository.save(d);
    }

    public Disciplina atualizar(Disciplina d) {

        if (d.getId() == null) throw new IllegalArgumentException("ID obrigatorio");
        Disciplina exist = disciplinaRepository.findById(d.getId()).orElseThrow(() -> new ResourceNotFoundException("Disciplina não encontrada"));
        exist.setCodigo(d.getCodigo());
        exist.setDescricao(d.getDescricao());
        exist.setEmenta(d.getEmenta());
        exist.setProfessor(d.getProfessor());
        return disciplinaRepository.save(exist);

    }

    public Disciplina findByCodigo(String codigo) {
        return disciplinaRepository.findByCodigo(codigo).orElseThrow(() -> new ResourceNotFoundException("Disciplina não encontrada"));
    }

    public List<Disciplina> findAll() { return disciplinaRepository.findAll(); }

    public List<Disciplina> findByProfessor(Long professorId) { return disciplinaRepository.findByProfessorId(professorId); }

    public List<AlunoDisciplina> listarMatriculados(Long disciplinaId) {
        return alunoDisciplinaRepository.findByDisciplinaIdAndMatriculadoTrue(disciplinaId);
    }
}

