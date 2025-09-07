package consultas.repository;

import consultas.model.EspecialidadeModel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EspecialidadeRepository {
    Optional<EspecialidadeModel> findById(int id);
    boolean existsById(int id);
    List<EspecialidadeModel> findAll();
    Optional<EspecialidadeModel> findByNome(String nome);
    boolean existsByNome(String nome);
    EspecialidadeModel save(EspecialidadeModel especialidadeModel);
    boolean existsByNomeAndIdNot(String nome, int id);
    EspecialidadeModel delete(EspecialidadeModel especialidadeModel);

}
