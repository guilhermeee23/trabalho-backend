package br.unipar.trabalhobackend.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Disciplina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    private Professor professor;


    @Column(nullable = false, unique = true)
    private String codigo;


    @Column(nullable = false)
    private String descricao;


    @Column(columnDefinition = "text")
    private String ementa;
}
