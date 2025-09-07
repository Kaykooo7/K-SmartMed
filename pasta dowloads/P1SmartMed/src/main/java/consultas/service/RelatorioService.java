package consultas.service;

import consultas.repository.ConsultaRepository;
import consultas.rest.dto.RankingMedicoDTO;
import consultas.rest.dto.RankingMedicoFiltroDTO;
import consultas.rest.dto.RelatorioEspecialidadeItemDTO;
import consultas.rest.dto.RelatorioEspecialidadeRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RelatorioService {

    private final ConsultaRepository consultaRepository;

    public RelatorioService(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    public List<RelatorioEspecialidadeItemDTO> especialidadesMaisAtendidas(RelatorioEspecialidadeRequest req) {
        LocalDateTime ini = req.getDataInicio().atStartOfDay();
        LocalDateTime fim = req.getDataFim().atTime(23, 59, 59);
        return consultaRepository.relatorioEspecialidades(ini, fim)
                .stream()
                .map(row -> new RelatorioEspecialidadeItemDTO(
                        (String) row[0],
                        (Long) row[1]
                ))
                .collect(Collectors.toList());
    }

    public List<RankingMedicoDTO> rankingMedicosMaisAtivos(RankingMedicoFiltroDTO filtro) {
        return consultaRepository.findRankingMedicosMaisAtivos(filtro.getMes(), filtro.getAno());
    }
}

