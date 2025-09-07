package consultas.rest.controller;


import consultas.model.RecepcionistaModel;
import consultas.rest.dto.PacienteDTO;
import consultas.rest.dto.RecepcionistaDTO;
import consultas.service.RecepcionistaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/recepcionista")
public class RecepcionistaController {

    @Autowired
    private RecepcionistaService recepcionistaService;

    @GetMapping()
    public ResponseEntity<List<RecepcionistaDTO>> obterTodos() {
        List<RecepcionistaDTO> RecepcionistaDTOList = recepcionistaService.obterTodos();
        return ResponseEntity.ok(RecepcionistaDTOList);
    }

    @GetMapping()
    public ResponseEntity<RecepcionistaDTO> obterAtivos() {
        List<RecepcionistaDTO> RecepcionistaDTOList = recepcionistaService.obterAtivos();
        return ResponseEntity.ok(RecepcionistaDTOList.get(0));
    }


    @PostMapping()
    public ResponseEntity<RecepcionistaDTO> salvar(@Valid @RequestBody RecepcionistaModel novoRecepcionista) {
        RecepcionistaDTO novoRecepcionistaDTO = recepcionistaService.salvar(novoRecepcionista);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoRecepcionistaDTO);
    }


    @PutMapping
    public ResponseEntity<RecepcionistaDTO> atualizar(@Valid @RequestBody RecepcionistaModel recepcionistaExistente) {
        RecepcionistaDTO recepcionistaExistenteDTO = recepcionistaService.atualizar(recepcionistaExistente);
        return ResponseEntity.status(HttpStatus.OK).body(recepcionistaExistenteDTO);
    }

    @DeleteMapping
    public void deletar(@Valid @RequestBody RecepcionistaModel recepcionistaExistente) {

        recepcionistaService.deletar(recepcionistaExistente);
    }
}
