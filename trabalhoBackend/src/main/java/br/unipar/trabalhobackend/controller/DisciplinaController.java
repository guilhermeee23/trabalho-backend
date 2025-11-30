package br.unipar.trabalhobackend.controller;


import br.unipar.trabalhobackend.model.AlunoDisciplina;
import br.unipar.trabalhobackend.model.Disciplina;
import br.unipar.trabalhobackend.service.DisciplinaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/disciplina")

public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    public DisciplinaController(DisciplinaService disciplinaService) {
        this.disciplinaService = disciplinaService;
    }

    @PostMapping
    public ResponseEntity<Disciplina> create(@RequestBody Disciplina d) {
        return ResponseEntity.ok(disciplinaService.criar(d));
    }

    @PutMapping
    public ResponseEntity<Disciplina> update(@RequestBody Disciplina d) {
        return ResponseEntity.ok(disciplinaService.atualizar(d));
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Disciplina> getByCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(disciplinaService.findByCodigo(codigo));
    }

    @GetMapping("/todas")
    public ResponseEntity<List<Disciplina>> getAll() {
        return ResponseEntity.ok(disciplinaService.findAll());
    }

    @GetMapping("/professor/{professorId}")
    public ResponseEntity<List<Disciplina>> getByProfessor(@PathVariable Long professorId) {
        return ResponseEntity.ok(disciplinaService.findByProfessor(professorId));
    }

    @GetMapping("/{idDisciplina}/matriculados")
    public ResponseEntity<List<AlunoDisciplina>> getMatriculados(@PathVariable Long idDisciplina) {
        return ResponseEntity.ok(disciplinaService.listarMatriculados(idDisciplina));
    }



}
