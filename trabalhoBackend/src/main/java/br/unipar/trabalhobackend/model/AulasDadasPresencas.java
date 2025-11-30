package br.unipar.trabalhobackend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AulasDadasPresencas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private AulasDadas aulaDada;

    @ManyToOne
    private Aluno aluno;

    private Boolean falta;
}
