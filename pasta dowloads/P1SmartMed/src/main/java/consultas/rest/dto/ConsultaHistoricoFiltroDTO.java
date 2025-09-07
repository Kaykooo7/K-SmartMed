package consultas.rest.dto;

import lombok.Data;

import java.time.LocalDate;
//esse também é o certo
@Data
public class ConsultaHistoricoFiltroDTO {
    private Long pacienteID;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private Long medicoID;
    private String status;

    // Getters e setters
    public Long getPacienteID() { return pacienteID; }
    public void setPacienteID(Long pacienteID) { this.pacienteID = pacienteID; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
    public Long getMedicoID() { return medicoID; }
    public void setMedicoID(Long medicoID) { this.medicoID = medicoID; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
