package br.unipar.trabalhobackend.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoletimDisciplinaDTO {

    private Long disciplinaId;
    private String disciplinaCodigo;
    private String disciplinaDescricao;
    private Double nota1Bim;
    private Double nota2Bim;
    private Integer faltasTotal;
    private Double mediaFinal;
    private String situacao;
    private Boolean matriculado;

}
