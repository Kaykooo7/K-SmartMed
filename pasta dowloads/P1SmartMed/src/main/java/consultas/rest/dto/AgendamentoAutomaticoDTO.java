package consultas.rest.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AgendamentoAutomaticoDTO {

    private Long pacienteID;
    private Long especialidadeID;
    private Long medicoID;
    private LocalDateTime dataHoraInicial;
    private Integer duracaoConsultaMinutos;
    private Long convenioID;
    private Long formaPagamentoID;
}
