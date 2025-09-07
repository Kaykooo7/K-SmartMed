package consultas.model;


import consultas.rest.dto.MedicoDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.br.CPF;
import org.modelmapper.ModelMapper;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "medico")
public class MedicoModel {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nome", length = 255, nullable = false)
    @NotNull(message = "O nome não pode ser nulo.")
    @NotBlank(message = "O nome é obrigatório.")
    private String nomeMedico;

    @Column(name = "crm", length = 8, nullable = false, unique = true)
    @CPF(message = "CRM inválido.")
    private String crm;

    @Column(name = "telefone", length = 11, nullable = false)
    @Length(min = 11, max = 11, message = "O campo deve ter exatamente 11 números. Ex: 79981130366")
    @NotNull(message = "O telefone não pode ser nulo.")
    @NotBlank(message = "O telefone é obrigatório.")
    private String telefone;

    @Column(name = "email", length = 64, nullable = true)
    @Email(message = "E-mail inválido.")
    private String email;

    @Column(name = "valorConsultaReferencia", nullable = false)
    @NotNull(message = "O valor não pode ser nulo.")
    @Length(min = 2, message = "O valor mínimo cobrado são R$10 reais.")
    private double valorConsultaReferencia;

    @Column(name = "ativo",nullable = false)
    private boolean ativo;

    @ManyToOne
    @JoinColumn(name = "especialidadeID" , nullable = false)
    @NotNull(message = "A especialidade é necessária.")
    private EspecialidadeModel especialidade;


    public MedicoDTO toDTO() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, MedicoDTO.class);
    }

    public double getValorConsultaReferencia() {
        return valorConsultaReferencia;
    }

    public Object getNome() {
        return nomeMedico;
    }
}
