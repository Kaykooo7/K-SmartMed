package consultas.rest.dto;

import consultas.model.UsuarioModel;
import lombok.Data;

@Data
public class UsuarioDTO {
    private int id;
    private String nomeUsuario;
    private String senha;
    private UsuarioModel.Perfil perfil;
    private boolean ativo;
}
