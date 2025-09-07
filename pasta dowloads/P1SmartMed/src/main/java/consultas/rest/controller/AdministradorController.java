package consultas.rest.controller;

import consultas.model.AdministradorModel;
import consultas.rest.dto.AdministradorDTO;
import consultas.service.AdministradorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(name = "/administrador")
public class AdministradorController {

    @Autowired
    private AdministradorService administradorService;

    @GetMapping()
    public ResponseEntity<List<AdministradorDTO>> listarTodos() {
        List<AdministradorDTO> AdministradorDTOList = administradorService.listarTodos();
        return ResponseEntity.ok(AdministradorDTOList);
    }


    @PostMapping()
    public ResponseEntity<AdministradorDTO> salvar(@Valid @RequestBody AdministradorModel novoAdministrador) {
        AdministradorDTO novoAdministradorDTO = administradorService.salvar(novoAdministrador);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoAdministradorDTO);
    }


    @DeleteMapping
    public void deletar(@Valid @RequestBody AdministradorModel administradorExistente) {

        administradorService.deletar(administradorExistente);

    }



}
