package consultas.rest.controller;
import consultas.model.ConsultaModel;
import consultas.model.MedicoModel;
import consultas.model.PacienteModel;
import consultas.repository.ConsultaRepository;
import consultas.repository.PacienteRepository;
import consultas.rest.dto.*;
import consultas.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/consulta")
public class ConsultaController {
    @Autowired
    private ConsultaService consultaService;

    @Autowired
    private PacienteRepository pacienteRepository;
    @Autowired
    private ConsultaRepository consultaRepository;

    @GetMapping()
    public ResponseEntity<ConsultaDTO> obterPorId(@PathVariable int id) {
        ConsultaDTO ConsultaDTO = consultaService.obterPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(ConsultaDTO);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ConsultaDTO>> obterPorStatus(@PathVariable ConsultaModel.StatusConsulta status) {
        List<ConsultaDTO> consultaDTOList = consultaService.obterPorStatus(String.valueOf(status));
        return ResponseEntity.ok(consultaDTOList);
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<ConsultaDTO>> obterPorPaciente(@PathVariable PacienteModel pacienteID) {
        List<ConsultaDTO> consultaDTOList = consultaService.obterPorPaciente(pacienteID);
        return ResponseEntity.ok(consultaDTOList);
    }

    @GetMapping("/medico/{medicoID}")
    public ResponseEntity<List<ConsultaDTO>> obterPorMedico(@PathVariable MedicoModel MedicoID) {
        List<ConsultaDTO> consultaDTOList = consultaService.obterPorMedico(MedicoID);
        return ResponseEntity.ok(consultaDTOList);
    }

    @PostMapping()
    public ResponseEntity<ConsultaDTO> salvar(@Valid @RequestBody ConsultaModel novaConsulta) {
        ConsultaDTO novaConsultaDTO = consultaService.salvar(novaConsulta);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaConsultaDTO);
    }

    @PutMapping
    public ResponseEntity<ConsultaDTO> atualizar(@Valid @RequestBody ConsultaModel consultaExistente) {
        ConsultaDTO consultaExistenteDTO = consultaService.atualizar(consultaExistente);
        return ResponseEntity.status(HttpStatus.OK).body(consultaExistenteDTO);
    }

    @DeleteMapping
    public ResponseEntity<Void> deletar(@Valid @RequestBody ConsultaModel consultaExistente) {
        consultaService.deletar(consultaExistente);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/agendar-automatico")
    public ResponseEntity<ConsultaDTO> agendarAutomatico(@RequestBody AgendamentoAutomaticoDTO dto) {
        ConsultaDTO consulta = consultaService.agendarAutomatico(dto);
        return ResponseEntity.ok(consulta);
    }

    @PostMapping("/historico")
    public ResponseEntity<List<ConsultaHistoricoDTO>> buscarHistorico(@RequestBody ConsultaHistoricoFiltroDTO filtro) {
        List<ConsultaHistoricoDTO> historico = consultaService.buscarHistorico(filtro);
        return ResponseEntity.ok(historico);
    }

    @PutMapping("/cancelar")
    public ResponseEntity<CancelamentoConsultaResponse> cancelar(@Valid @RequestBody CancelamentoConsultaRequest body) {
        return ResponseEntity.ok(consultaService.cancelar(body));
    }
}
