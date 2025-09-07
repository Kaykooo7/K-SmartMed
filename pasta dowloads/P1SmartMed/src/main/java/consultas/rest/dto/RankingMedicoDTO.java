package consultas.rest.dto;

import lombok.Data;

@Data
public class RankingMedicoDTO {
    private String medico;
    private Long quantidadeConsultas;

    public RankingMedicoDTO(String medico, Long quantidadeConsultas) {
        this.medico = medico;
        this.quantidadeConsultas = quantidadeConsultas;
    }

    public String getMedico() { return medico; }
    public Long getQuantidadeConsultas() { return quantidadeConsultas; }
}

