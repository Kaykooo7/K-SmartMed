package consultas.rest.controller;

import consultas.model.MedicoModel;
import consultas.rest.dto.AgendaMedicoDTO;
import consultas.rest.dto.AgendaMedicoFiltroDTO;
import consultas.rest.dto.MedicoDTO;
import consultas.service.AgendaService;
import consultas.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/medico")
public class MedicoController {

@Autowired
    private MedicoService medicoService;

    private final AgendaService agendaService;

    public MedicoController(AgendaService agendaService) {
        this.agendaService = agendaService;
    }


    @GetMapping()
    public ResponseEntity<List<MedicoDTO>> obterTodos() {
        List<MedicoDTO> MedicoDTOList = medicoService.obterTodos();
        return ResponseEntity.ok(MedicoDTOList);
    }


    @PostMapping()
    public ResponseEntity<MedicoDTO> salvar(@Valid @RequestBody MedicoModel novoMedico) {
        MedicoDTO novoMedicoDTO = medicoService.salvar(novoMedico);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoMedicoDTO);
    }


    @PutMapping
    public ResponseEntity<MedicoDTO> atualizar(@Valid @RequestBody MedicoModel medicoExistente) {
        MedicoDTO medicoExistenteDTO = medicoService.atualizar(medicoExistente);
        return ResponseEntity.status(HttpStatus.OK).body(medicoExistenteDTO);
    }

    @DeleteMapping
    public void deletar(@Valid @RequestBody MedicoModel medicoExistente) {

        medicoService.deletar(medicoExistente);

    }

    @PostMapping("/agenda")
    public ResponseEntity<AgendaMedicoDTO> consultarAgenda(@RequestBody AgendaMedicoFiltroDTO filtro) {
        return ResponseEntity.ok(agendaService.consultarAgenda(filtro));
    }
}
