package consultas.rest.dto;

import lombok.Data;

@Data
public class FormaPagamentoDTO {
    private int id;
    private String descricao;
    private double valor;
}
