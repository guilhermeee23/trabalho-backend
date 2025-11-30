package br.unipar.trabalhobackend.service;

import br.unipar.trabalhobackend.dto.AlunoDTO;
import br.unipar.trabalhobackend.dto.BoletimDTO;
import br.unipar.trabalhobackend.dto.BoletimDisciplinaDTO;
import br.unipar.trabalhobackend.dto.CriarAlunoDTO;
import br.unipar.trabalhobackend.exception.ResourceNotFoundException;
import br.unipar.trabalhobackend.model.Aluno;
import br.unipar.trabalhobackend.model.AlunoDisciplina;
import br.unipar.trabalhobackend.model.SituacaoAluno;
import br.unipar.trabalhobackend.repository.AlunoRepository;
import br.unipar.trabalhobackend.repository.AlunoDisciplinaRepository;
import br.unipar.trabalhobackend.repository.AulasDadasRepository;
import br.unipar.trabalhobackend.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final AlunoDisciplinaRepository alunoDisciplinaRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final AulasDadasRepository aulasDadasRepository;


    public AlunoService(AlunoRepository alunoRepository,
                        AlunoDisciplinaRepository alunoDisciplinaRepository,
                        DisciplinaRepository disciplinaRepository,
                        AulasDadasRepository aulasDadasRepository) {
        this.alunoRepository = alunoRepository;
        this.alunoDisciplinaRepository = alunoDisciplinaRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.aulasDadasRepository = aulasDadasRepository;
    }
    public AlunoDTO criarAluno(CriarAlunoDTO dto) {
        Aluno aluno = Aluno.builder()
                .nome(dto.getNome())
                .cpf(dto.getCpf())
                .ra(dto.getRa())
                .anoIngresso(dto.getAnoIngresso())
                .periodoAtual(dto.getPeriodoAtual())
                .build();
        aluno = alunoRepository.save(aluno);
        return toDto(aluno);
    }
    public AlunoDTO atualizarAluno(AlunoDTO dto) {
        Aluno a = alunoRepository.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado"));
        a.setNome(dto.getNome());
        a.setCpf(dto.getCpf());
        a.setRa(dto.getRa());
        a.setAnoIngresso(dto.getAnoIngresso());
        a.setPeriodoAtual(dto.getPeriodoAtual());
        alunoRepository.save(a);
        return toDto(a);
    }
    public AlunoDTO findById(Long id) {
        return alunoRepository.findById(id).map(this::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado"));
    }
    public List<AlunoDTO> findAll() {
        return alunoRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
    private AlunoDTO toDto(Aluno a) {
        return new AlunoDTO(a.getId(), a.getNome(), a.getCpf(), a.getRa(), a.getAnoIngresso(), a.getPeriodoAtual());
    }

    @Transactional
    public void atualizar1Bim(Long idAluno, Long idDisciplina, Double nota1, Integer faltas1) {
        AlunoDisciplina ad = alunoDisciplinaRepository.findByAlunoIdAndDisciplinaId(idAluno, idDisciplina)
                .orElseThrow(() -> new ResourceNotFoundException("Matricula não encontrada"));
        ad.setNota1Bim(nota1);
        ad.setFaltas1Bim(faltas1);
        ad.setSituacao(SituacaoAluno.CURSANDO);
        alunoDisciplinaRepository.save(ad);
    }
    @Transactional
    public void atualizar2Bim(Long idAluno, Long idDisciplina, Double nota2, Integer faltas2) {
        AlunoDisciplina ad = alunoDisciplinaRepository.findByAlunoIdAndDisciplinaId(idAluno, idDisciplina)
                .orElseThrow(() -> new ResourceNotFoundException("Matricula não encontrada"));

        ad.setNota2Bim(nota2);
        ad.setFaltas2Bim(faltas2);

        Double n1 = ad.getNota1Bim() != null ? ad.getNota1Bim() : 0.0;
        Double n2 = ad.getNota2Bim() != null ? ad.getNota2Bim() : 0.0;
        Double media = (n1 + n2) / 2.0;

        long totalAulas = aulasDadasRepository.countByDisciplinaId(idDisciplina);

        int faltasTotal = (ad.getFaltas1Bim() != null ? ad.getFaltas1Bim() : 0) + (ad.getFaltas2Bim() != null ? ad.getFaltas2Bim() : 0);

        boolean requisitoPresenca = true;

        if (totalAulas > 0) {
            double presencaPercent = ((double)(totalAulas - faltasTotal) / (double) totalAulas);
            requisitoPresenca = presencaPercent >= 0.75;
        }

        if (media >= 6.0 && requisitoPresenca) {
            ad.setSituacao(SituacaoAluno.APROVADO);
            ad.setMatriculado(false);
        } else if (media < 6.0 || !requisitoPresenca) {
            ad.setSituacao(SituacaoAluno.REPROVADO);
            ad.setMatriculado(true);
        } else {
            ad.setSituacao(SituacaoAluno.CURSANDO);
        }

        alunoDisciplinaRepository.save(ad);
    }
    public BoletimDTO gerarBoletim(Long alunoId) {
        Aluno aluno = alunoRepository.findById(alunoId).orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado"));
        List<AlunoDisciplina> lista = alunoDisciplinaRepository.findByAlunoId(alunoId);
        List<BoletimDisciplinaDTO> disciplinas = lista.stream().map(ad -> {
            Double n1 = ad.getNota1Bim() != null ? ad.getNota1Bim() : 0.0;
            Double n2 = ad.getNota2Bim() != null ? ad.getNota2Bim() : 0.0;
            Integer faltasTotal = (ad.getFaltas1Bim() != null ? ad.getFaltas1Bim() : 0) + (ad.getFaltas2Bim() != null ? ad.getFaltas2Bim() : 0);
            Double media = (n1 + n2) / 2.0;
            String situacao = ad.getSituacao() != null ? ad.getSituacao().name() : SituacaoAluno.CURSANDO.name();
            return new BoletimDisciplinaDTO(ad.getDisciplina().getId(), ad.getDisciplina().getCodigo(), ad.getDisciplina().getDescricao(),
                    ad.getNota1Bim(), ad.getNota2Bim(), faltasTotal, media, situacao, ad.getMatriculado());
        }).collect(Collectors.toList());


        return new BoletimDTO(aluno.getId(), aluno.getNome(), disciplinas);
    }
}

