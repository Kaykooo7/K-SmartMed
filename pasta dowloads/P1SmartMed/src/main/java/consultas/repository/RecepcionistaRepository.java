package consultas.repository;

import consultas.model.RecepcionistaModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

@Repository
public interface RecepcionistaRepository extends JpaRepository<RecepcionistaModel, Integer>, JpaSpecificationExecutor<RecepcionistaModel> {
    Optional<RecepcionistaModel> findByCpf(String cpf);

    Optional<RecepcionistaModel> findById(Integer id);

     boolean existsById(Integer id);

     List<RecepcionistaModel> findAllByAtivoIsTrue();

    Page<RecepcionistaModel> findByAtivoAndDataAdmissaoBetween(
            boolean ativo,
            LocalDate dataInicio,
            LocalDate dataFim,
            Pageable pageable
    );
}
