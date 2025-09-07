package consultas.repository;

import consultas.model.FormaPagamentoModel;
import consultas.rest.dto.ConsultaDTO;
import consultas.rest.dto.FormaPagamentoDTO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormaPagamentoRepository {
    boolean existsByDescricao(String descricao);

    List<FormaPagamentoModel> findAll();

    boolean existsById(int id);

    Optional<FormaPagamentoModel> findById(int id);

    FormaPagamentoModel save(FormaPagamentoModel formaPagamentoModel);

    void delete(FormaPagamentoModel formaPagamentoModel);

    FormaPagamentoDTO getValor();
}
