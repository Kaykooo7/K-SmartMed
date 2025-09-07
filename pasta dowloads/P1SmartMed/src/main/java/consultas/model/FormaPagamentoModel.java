package consultas.model;

import consultas.rest.dto.FormaPagamentoDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.modelmapper.ModelMapper;


@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "formaPagamento")
public class FormaPagamentoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "descricao", length = 64, nullable = false, unique = true)
    @NotNull(message = "A descrição não pode ser nula.")
    @NotBlank(message = "A descrição é obrigatória.")
    @Length(min = 3, max = 64, message = "A descrição deve ter entre 3 e 64 caracteres.")
    private String descricao;

    @Column(name = "valor")
    @NotNull
    private double valor;

    public FormaPagamentoDTO toDTO() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, FormaPagamentoDTO.class);
    }
}
