package consultas.rest.controller;

import consultas.model.AdministradorModel;
import consultas.model.UsuarioModel;
import consultas.rest.dto.AdministradorDTO;
import consultas.rest.dto.UsuarioDTO;
import consultas.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(name = "/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping()
    public ResponseEntity<List<UsuarioDTO>> listarTodos() {
        List<UsuarioDTO> UsuarioDTOList = usuarioService.listarTodos();
        return ResponseEntity.ok(UsuarioDTOList);
    }


    @PostMapping()
    public ResponseEntity<UsuarioDTO> salvar(@Valid @RequestBody UsuarioModel novoUsuario) {
        UsuarioDTO novoUsuarioDTO = usuarioService.salvar(novoUsuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoUsuarioDTO);
    }


    @DeleteMapping
    public void deletar(@Valid @RequestBody UsuarioModel usuarioExistente) {

        usuarioService.deletar(usuarioExistente);

    }




}
