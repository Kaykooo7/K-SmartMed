package consultas.rest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RelatorioEspecialidadeRequest {

    @NotNull
    private LocalDate dataInicio;
    @NotNull
    private LocalDate dataFim;
}
