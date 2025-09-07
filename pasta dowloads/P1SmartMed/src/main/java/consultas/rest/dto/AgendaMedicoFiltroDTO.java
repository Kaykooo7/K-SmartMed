package consultas.rest.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AgendaMedicoFiltroDTO {
    private Long medicoID;
    private LocalDate data;

    public Long getMedicoID() { return medicoID; }
    public void setMedicoID(Long medicoID) { this.medicoID = medicoID; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
}
