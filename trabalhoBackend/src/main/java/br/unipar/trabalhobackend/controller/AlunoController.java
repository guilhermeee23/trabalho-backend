package br.unipar.trabalhobackend.controller;

import br.unipar.trabalhobackend.dto.AlunoDTO;
import br.unipar.trabalhobackend.dto.AlunoDisciplinaDTO;
import br.unipar.trabalhobackend.dto.BoletimDTO;
import br.unipar.trabalhobackend.dto.CriarAlunoDTO;
import br.unipar.trabalhobackend.repository.AlunoDisciplinaRepository;
import br.unipar.trabalhobackend.service.AlunoService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/aluno")

public class AlunoController {

    private final AlunoService alunoService;
    private final AlunoDisciplinaRepository alunoDisciplinaRepository;

    public AlunoController(AlunoService alunoService, AlunoDisciplinaRepository alunoDisciplinaRepository) {
        this.alunoService = alunoService;
        this.alunoDisciplinaRepository = alunoDisciplinaRepository;
    }
    @PostMapping
    public ResponseEntity<AlunoDTO> create(@Validated @RequestBody CriarAlunoDTO dto) {
        return ResponseEntity.ok(alunoService.criarAluno(dto));
    }

    @PutMapping
    public ResponseEntity<AlunoDTO> update(@RequestBody AlunoDTO dto) {
        return ResponseEntity.ok(alunoService.atualizarAluno(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(alunoService.findById(id));
    }

    @GetMapping("/todos")
    public ResponseEntity<List<AlunoDTO>> getTodos() {
        return ResponseEntity.ok(alunoService.findAll());
    }

    @PutMapping("/{idAluno}/disciplina/{idDisciplina}/1bim")
    public ResponseEntity<?> atualizar1Bim(@PathVariable Long idAluno, @PathVariable Long idDisciplina, @RequestBody AlunoDisciplinaDTO body) {
        alunoService.atualizar1Bim(idAluno, idDisciplina, body.getNota1Bim(), body.getFaltas1Bim());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{idAluno}/disciplina/{idDisciplina}/2bim")
    public ResponseEntity<?> atualizar2Bim(@PathVariable Long idAluno, @PathVariable Long idDisciplina, @RequestBody AlunoDisciplinaDTO body) {
        alunoService.atualizar2Bim(idAluno, idDisciplina, body.getNota2Bim(), body.getFaltas2Bim());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/boletim")
    public ResponseEntity<BoletimDTO> boletim(@PathVariable Long id) {
        return ResponseEntity.ok(alunoService.gerarBoletim(id));
    }



}
