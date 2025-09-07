package consultas.rest.dto;

import consultas.model.MedicoModel;
import lombok.Data;

import java.time.LocalDate;

@Data
public class FiltroConsultaDTO {
    private long pacienteID ;
    private LocalDate DataInicio;
    private LocalDate DataFim;
    private MedicoModel medico;
    private String status;

    public Integer getPacienteId() {
        return Math.toIntExact(pacienteID);
    }

    public Object getPacienteID() {
        return pacienteID;
    }
}
