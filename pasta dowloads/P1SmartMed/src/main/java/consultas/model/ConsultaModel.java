package consultas.model;

import consultas.rest.dto.ConsultaDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;

import java.time.LocalDateTime;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "consulta")
public class ConsultaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private BigDecimal id;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    @NotNull(message = "O status da consulta é obrigatório")
    private StatusConsulta status;

    @Column(name = "dataConsulta", nullable = false)
    private LocalDateTime dataConsulta;

    @Column(name = "valor", nullable = false)
    @Length(min = 2)
    @NotNull(message = "O valor da consulta não pode ser nulo!")
    private double valor;

    @Column(name = "observacoes", nullable = false, length = 1000)
    @Length(max = 1000, message = "As observações devem ter no máximo 1000 caracteres.")
    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "pacienteID", nullable = false)
    private PacienteModel paciente;

    @OneToOne
    @JoinColumn(name = "medicoID", nullable = false)
    private MedicoModel medico;

    @OneToOne
    @JoinColumn(name = "formaDePagamento" )
    private FormaPagamentoModel formaDePagamentoId;

    @OneToOne
    @JoinColumn(name = "convenio")
    private ConvenioModel convenio;

    @OneToOne
    @JoinColumn(name = "especialidade")
    private EspecialidadeModel especialidade;

    @OneToOne
    @JoinColumn(name = "recepcionistaID", nullable = false)
    private RecepcionistaModel recepcionista;

    public void setConvenioID(int convenioId) {
        this.convenio = new ConvenioModel();
    }

    public void setFormaDePagamentoID(int i) {
        this.formaDePagamentoId = new FormaPagamentoModel();
    }

    public Integer getConvenioID() {
        return convenio.getId();
    }



    public LocalDateTime getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDateTime horario) {
        this.dataConsulta = dataConsulta;
    }

    public void setEspecialidade(@NotNull(message = "A especialidade é necessária.") EspecialidadeModel especialidade) {

        this.especialidade = medico.getEspecialidade();
    }

    public Integer getFormaPagamentoID() {
        return formaDePagamentoId.getId();
    }


    public enum StatusConsulta {
        AGENDADA("Agendada"),
        CONFIRMADA("Confirmada"),
        REALIZADA("Realizada"),
        CANCELADA("Cancelada"),
        FALTA("Falta");
        private final String descricao;
        StatusConsulta(String descricao) {
            this.descricao = descricao;
        }
        public String getDescricao() {
            return descricao;
        }
    }
    public ConsultaDTO toDTO(){
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, ConsultaDTO.class);
    }

}

