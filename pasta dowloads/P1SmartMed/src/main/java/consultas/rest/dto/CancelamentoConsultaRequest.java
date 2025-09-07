package consultas.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CancelamentoConsultaRequest {

    @NotNull
    private int consultaId;

    @NotBlank
    private String motivo;

    public BigDecimal getConsultaID() {
        return new BigDecimal(consultaId);
    }
}

