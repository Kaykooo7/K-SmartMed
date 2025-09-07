package consultas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class FiltroRecepcionistaDTO {
    private String status; // ATIVO ou INATIVO
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private int pagina;
    private int tamanhoPagina;
    private String ordenarPor; // nome ou dataAdmissao
    private String direcao;    // ASC ou DESC

}
