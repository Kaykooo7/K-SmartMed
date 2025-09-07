package consultas.model;

import consultas.rest.dto.EspecialidadeDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.modelmapper.ModelMapper;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EspecialidadeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nome", length = 64, nullable = false)
    @NotNull(message = "O nome não pode ser nulo.")
    @NotBlank(message = "O nome é obrigatório.")
    @Length(message = "O nome pode ter no máximo 64 caracteres.")
    private String nome;

    @Column(name = "descricao", nullable = false)
    @Length(max = 255)
    private String descricao;

    public EspecialidadeDTO toDTO(){
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, EspecialidadeDTO.class);
    }
}
