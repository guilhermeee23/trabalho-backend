package br.unipar.trabalhobackend.dto;

import lombok.*;
import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;

@Data
public class CriarAulaDTO {

    @NotNull
    private LocalDate data;
    private String observacoes;

}
