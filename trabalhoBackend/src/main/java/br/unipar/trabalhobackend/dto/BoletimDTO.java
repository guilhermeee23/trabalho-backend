package br.unipar.trabalhobackend.dto;

import lombok.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoletimDTO {

    private Long alunoId;
    private String alunoNome;
    private List<BoletimDisciplinaDTO> disciplinas;

}
