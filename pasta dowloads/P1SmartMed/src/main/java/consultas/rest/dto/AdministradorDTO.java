package consultas.rest.dto;

import lombok.Data;

@Data
public class AdministradorDTO {

    private int id;
    private String nome;
    private String cpf;
    private UsuarioDTO usuario;
}
