package consultas.rest.controller;

import consultas.model.EspecialidadeModel;
import consultas.rest.dto.EspecialidadeDTO;
import consultas.service.EspecialidadeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/especialidade")
public class EspecialidadeController {
    @Autowired
    private EspecialidadeService especialidadeService;
    @GetMapping("/{id}")
    public ResponseEntity<EspecialidadeDTO> obterPorId(@PathVariable int id) {
        EspecialidadeDTO especialidadeDTO = especialidadeService.obterPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(especialidadeDTO);
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<EspecialidadeDTO> obterPorNome(@PathVariable String nome) {
        EspecialidadeDTO especialidadeDTO = especialidadeService.obterPorNome(nome);
        return ResponseEntity.status(HttpStatus.OK).body(especialidadeDTO);
    }

    @GetMapping()
    public ResponseEntity<List<EspecialidadeDTO>> obterTodas() {
        List<EspecialidadeDTO> especialidadeDTOList = especialidadeService.obterTodas();
        return ResponseEntity.ok(especialidadeDTOList);
    }

    @PostMapping()
    public ResponseEntity<EspecialidadeDTO> salvar(@Valid @RequestBody EspecialidadeModel novaEspecialidade) {
        EspecialidadeDTO novaEspecialidadeDTO = especialidadeService.salvar(novaEspecialidade);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaEspecialidadeDTO);
    }

    @PutMapping
    public ResponseEntity<EspecialidadeDTO> atualizar(@Valid @RequestBody EspecialidadeModel especialidadeExistente) {
        EspecialidadeDTO especialidadeExistenteDTO = especialidadeService.atualizar(especialidadeExistente);
        return ResponseEntity.status(HttpStatus.OK).body(especialidadeExistenteDTO);
    }

    @DeleteMapping
    public ResponseEntity<Void> deletar(@Valid @RequestBody EspecialidadeModel especialidadeExistente) {
        especialidadeService.deletar(especialidadeExistente);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
