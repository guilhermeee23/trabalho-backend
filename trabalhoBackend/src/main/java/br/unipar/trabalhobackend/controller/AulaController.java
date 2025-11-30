package br.unipar.trabalhobackend.controller;

import br.unipar.trabalhobackend.dto.CriarAulaDTO;
import br.unipar.trabalhobackend.dto.PresencaDTO;
import br.unipar.trabalhobackend.model.AulasDadas;
import br.unipar.trabalhobackend.service.AulaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AulaController {

    private final AulaService aulaService;

    public AulaController(AulaService aulaService) {
        this.aulaService = aulaService;
    }

    @PostMapping("/api/aula/disciplina/{idDisciplina}")
    public ResponseEntity<AulasDadas> criarAula(@PathVariable Long idDisciplina, @RequestBody CriarAulaDTO dto) {
        return ResponseEntity.ok(aulaService.criarAula(idDisciplina, dto));
    }
    @PostMapping("/api/auladada/{idAulaDada}")
    public ResponseEntity<?> registrarPresencas(@PathVariable Long idAulaDada, @RequestBody List<PresencaDTO> presencas) {
        aulaService.registrarPresencas(idAulaDada, presencas);
        return ResponseEntity.ok().build();
    }
}
