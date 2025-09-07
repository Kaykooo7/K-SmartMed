package consultas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CancelamentoConsultaResponse {

    private String mensagem;
    private String statusAtual;
}
