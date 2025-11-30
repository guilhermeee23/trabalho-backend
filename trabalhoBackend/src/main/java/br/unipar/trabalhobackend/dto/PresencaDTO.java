package br.unipar.trabalhobackend.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PresencaDTO {

    private Long alunoId;
    private Boolean falta;

}
