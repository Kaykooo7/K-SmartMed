package consultas.model;

import consultas.rest.dto.AdministradorDTO;
import consultas.rest.dto.UsuarioDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "administradores")
public class AdministradorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @OneToOne(optional = false)
    @JoinColumn(name = "usuario_id", referencedColumnName = "id")
    private UsuarioModel usuario;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(length = 11, unique = true)
    private String cpf;

    public AdministradorDTO toDTO(){
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, AdministradorDTO.class);
    }
}
