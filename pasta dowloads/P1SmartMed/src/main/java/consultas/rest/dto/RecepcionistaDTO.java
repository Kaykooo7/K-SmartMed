package consultas.rest.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RecepcionistaDTO {
    private int id;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private LocalDate DataAdmissao;
    private LocalDate DataDemissao;
    private String telefone;
    private String email;
    private boolean ativo;
}
