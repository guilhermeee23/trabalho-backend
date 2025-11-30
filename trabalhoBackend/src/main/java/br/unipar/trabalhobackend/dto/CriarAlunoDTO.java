package br.unipar.trabalhobackend.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
public class CriarAlunoDTO {
    @NotBlank
    private String nome;

    @NotBlank
    private String cpf;

    @NotBlank
    private String ra;

    private Integer anoIngresso;
    private Integer periodoAtual;
}
