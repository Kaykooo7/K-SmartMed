package consultas.rest.controller;

import consultas.rest.dto.FiltroRecepcionistaDTO;
import consultas.rest.dto.RecepcionistaRespostaPaginadaDTO;
import consultas.service.RecepcionistaFiltroService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recepcionistas")
public class RecepcionistaFiltroController {

    @Autowired
    private final RecepcionistaFiltroService recepcionistaFiltroService;

    public RecepcionistaFiltroController(RecepcionistaFiltroService recepcionistaFiltroService) {
        this.recepcionistaFiltroService = recepcionistaFiltroService;
    }


    @PostMapping("/listar-paginado")
    public ResponseEntity<RecepcionistaRespostaPaginadaDTO> listarComFiltroPaginado(@RequestBody FiltroRecepcionistaDTO filtro) {
        return ResponseEntity.ok(recepcionistaFiltroService.listarComFiltroPaginado(filtro));
    }
}
