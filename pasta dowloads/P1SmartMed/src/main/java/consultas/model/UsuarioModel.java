package consultas.model;

import consultas.rest.dto.ConsultaDTO;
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
@Table(name = "usuarios")
public class UsuarioModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true, length = 100)
    private String nomeUsuario;

    @Column(nullable = false, unique = true)
    private String senha;

    @Column(nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 200)
    private Perfil perfil;

    @Column(nullable = false)
    private Boolean ativo = true;

    public enum Perfil {
        ADMINISTRADOR("Administrador"),
                MEDICO("Medico"),
                RECEPCIONISTA("Recepcionista");
        private String descricao;
        Perfil(String descricao) {
            this.descricao = descricao;
        }
        public String getDescricao() {
            return descricao;
        }
    }
    public UsuarioDTO toDTO(){
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, UsuarioDTO.class);
    }
}
