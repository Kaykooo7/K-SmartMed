package consultas.rest.controller;

import consultas.rest.dto.RankingMedicoDTO;
import consultas.rest.dto.RankingMedicoFiltroDTO;
import consultas.rest.dto.RelatorioEspecialidadeItemDTO;
import consultas.rest.dto.RelatorioEspecialidadeRequest;
import consultas.service.RelatorioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/relatorios")
public class RelatoriosController {
    private final RelatorioService relatorioService;

    public RelatoriosController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @PostMapping("/especialidades-frequentes")
    public ResponseEntity<List<RelatorioEspecialidadeItemDTO>>especialidadesFrequentes(
            @Valid @RequestBody RelatorioEspecialidadeRequest body) {
        return ResponseEntity.ok(relatorioService.especialidadesMaisAtendidas(body));
    }

    @PostMapping("/medicos-mais-ativos")
    public ResponseEntity<List<RankingMedicoDTO>> rankingMedicos(@RequestBody RankingMedicoFiltroDTO filtro) {
        return ResponseEntity.ok(relatorioService.rankingMedicosMaisAtivos(filtro));
    }
}
