package consultas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PaginaRecepcionistaResponse {

    private List<RecepcionistaDTO> conteudo;
    private int totalPaginas;
    private int paginaAtual;
}
