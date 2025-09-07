package consultas.rest.dto;

import consultas.model.ConsultaModel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
// Esse é o certo
@Data
public class ConsultaHistoricoDTO {

    private LocalDateTime dataHora;
    private String medico;
    private String especialidade;
    private Double valor;
    private ConsultaModel.StatusConsulta status;
    private String observacoes;

    public ConsultaHistoricoDTO(LocalDateTime dataHora, String medico, String especialidade,
                                Double valor, ConsultaModel.StatusConsulta status, String observacoes) {
        this.dataHora = dataHora;
        this.medico = medico;
        this.especialidade = especialidade;
        this.valor = valor;
        this.status = status;
        this.observacoes = observacoes;
    }

    // Getters
    public LocalDateTime getDataHora() { return dataHora; }
    public String getMedico() { return medico; }
    public String getEspecialidade() { return especialidade; }
    public Double getValor() { return valor; }
    public ConsultaModel.StatusConsulta getStatus() { return status; }
    public String getObservacoes() { return observacoes; }
}