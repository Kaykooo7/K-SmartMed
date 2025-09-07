package consultas.rest.dto;

import consultas.model.ConsultaModel;

import consultas.model.FormaPagamentoModel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ConsultaDTO {
    private int id;
    private int pacienteId;
    private String pacienteNome;
    private String pacienteCpf;
    private LocalDateTime dataConsulta;
    private String medico;
    private String especialidade;
    private FormaPagamentoModel formaPagamento;
    private double valor;
    private String observacoes;
    private ConsultaModel.StatusConsulta status;

    public ConsultaDTO(BigDecimal id, LocalDateTime dataConsulta, Object nome, @NotNull(message = "O nome não pode ser nulo.") @NotBlank(message = "O nome é obrigatório.") @Length(message = "O nome pode ter no máximo 64 caracteres.") String nome1, @NotNull(message = "O nome não pode ser nulo.") @NotBlank(message = "O nome é obrigatório.") String nome2, double valor) {

    }

    public LocalDateTime getDataConsulta() {
        return dataConsulta;
    }
}
