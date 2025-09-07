package consultas.model;

import consultas.rest.dto.AgendamentoRequest;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "agendamento")
public class AgendamentoModel {

    @Id
    @GeneratedValue
    @Column
    private int id;

    @OneToOne
    @JoinColumn(name = "especialidade")
    private EspecialidadeModel especialidade;

    @ManyToOne
    @JoinColumn(name = "paciente", nullable = false)
    private PacienteModel paciente;

    @OneToOne
    @JoinColumn(name = "convenio")
    private ConvenioModel convenio;

    @Column
    @NotNull(message = "este campo deve ser preenchido.")
    @NotBlank
    private int duracaoMinutos;

    public AgendamentoRequest toDTO(){
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, AgendamentoRequest.class);
    }

}
