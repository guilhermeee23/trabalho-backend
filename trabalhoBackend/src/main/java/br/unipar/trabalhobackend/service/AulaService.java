package br.unipar.trabalhobackend.service;

import br.unipar.trabalhobackend.dto.CriarAulaDTO;
import br.unipar.trabalhobackend.dto.PresencaDTO;
import br.unipar.trabalhobackend.exception.ResourceNotFoundException;
import br.unipar.trabalhobackend.model.Aluno;
import br.unipar.trabalhobackend.model.AulasDadas;
import br.unipar.trabalhobackend.model.AulasDadasPresencas;
import br.unipar.trabalhobackend.model.Disciplina;
import br.unipar.trabalhobackend.repository.AlunoRepository;
import br.unipar.trabalhobackend.repository.AulasDadasPresencasRepository;
import br.unipar.trabalhobackend.repository.AulasDadasRepository;
import br.unipar.trabalhobackend.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AulaService {
    private final AulasDadasRepository aulasDadasRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final AulasDadasPresencasRepository presencasRepository;
    private final AlunoRepository alunoRepository;

    public AulaService(AulasDadasRepository aulasDadasRepository, DisciplinaRepository disciplinaRepository,
                       AulasDadasPresencasRepository presencasRepository, AlunoRepository alunoRepository) {
        this.aulasDadasRepository = aulasDadasRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.presencasRepository = presencasRepository;
        this.alunoRepository = alunoRepository;
    }
    public AulasDadas criarAula(Long disciplinaId, CriarAulaDTO dto) {
        Disciplina d = disciplinaRepository.findById(disciplinaId).orElseThrow(() -> new ResourceNotFoundException("Disciplina não encontrada"));
        AulasDadas aula = AulasDadas.builder().disciplina(d).data(dto.getData()).observacoes(dto.getObservacoes()).build();
        return aulasDadasRepository.save(aula);
    }

    @Transactional
    public void registrarPresencas(Long aulaDadaId, List<PresencaDTO> presencas) {
        AulasDadas aula = aulasDadasRepository.findById(aulaDadaId).orElseThrow(() -> new ResourceNotFoundException("Aula não encontrada"));
        List<AulasDadasPresencas> lista = presencas.stream().map(p -> {
            Aluno aluno = alunoRepository.findById(p.getAlunoId()).orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado: " + p.getAlunoId()));
            return AulasDadasPresencas.builder().aulaDada(aula).aluno(aluno).falta(p.getFalta()).build();
        }).collect(Collectors.toList());
        presencasRepository.saveAll(lista);
    }
}
