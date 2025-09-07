package consultas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RelatorioEspecialidadeItemDTO {

    private String especialidade;
    private Long quantidade;
}
