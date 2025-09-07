package consultas.repository;

import consultas.model.EspecialidadeModel;
import consultas.model.MedicoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface MedicoRepository extends JpaRepository<MedicoModel, Integer> {

     Optional<MedicoModel> findById(int id);

        boolean existsById(int id);

        Optional<MedicoModel> findByNome(String nome);

    Optional<MedicoModel> findByEspecialidade(EspecialidadeModel especialidade);

    List<MedicoModel> findAllByAtivoIsTrue();

    Optional<MedicoModel> findFirstByEspecialidadeId(Long especialidadeID);
}

