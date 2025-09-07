package consultas.service;

import consultas.model.RecepcionistaModel;
import consultas.repository.RecepcionistaRepository;
import consultas.rest.dto.FiltroRecepcionistaDTO;
import consultas.rest.dto.RecepcionistaRespostaPaginadaDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class RecepcionistaFiltroService {

    @Autowired
    private final RecepcionistaRepository recepcionistaRepository;

    public RecepcionistaFiltroService(RecepcionistaRepository recepcionistaRepository) {
        this.recepcionistaRepository = recepcionistaRepository;
    }


    public RecepcionistaRespostaPaginadaDTO listarComFiltroPaginado(FiltroRecepcionistaDTO filtro) {
        boolean ativo = filtro.getStatus().equalsIgnoreCase("ATIVO");

        Sort sort = Sort.by(Sort.Direction.fromString(filtro.getDirecao()), filtro.getOrdenarPor());
        Pageable pageable = PageRequest.of(filtro.getPagina(), filtro.getTamanhoPagina(), sort);

        Page<RecepcionistaModel> pagina = recepcionistaRepository.findByAtivoAndDataAdmissaoBetween(
                ativo,
                filtro.getDataInicio(),
                filtro.getDataFim(),
                pageable
        );

        return new RecepcionistaRespostaPaginadaDTO(
                pagina.getContent(),
                pagina.getNumber(),
                pagina.getTotalPages(),
                pagina.getTotalElements()
        );
    }

}