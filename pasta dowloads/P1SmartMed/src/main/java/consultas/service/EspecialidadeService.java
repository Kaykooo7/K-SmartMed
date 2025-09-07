package consultas.service;

import consultas.exception.*;
import consultas.model.EspecialidadeModel;
import consultas.repository.EspecialidadeRepository;
import consultas.rest.dto.EspecialidadeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EspecialidadeService {
    @Autowired
    private EspecialidadeRepository especialidadeRepository;

    @Transactional(readOnly = true)
    public EspecialidadeDTO obterPorId(int id) {
        EspecialidadeModel especialidade = especialidadeRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Especialidade com ID " + id + " não encontrada."));
        return especialidade.toDTO();
    }

    @Transactional(readOnly = true)
    public List<EspecialidadeDTO> obterTodas() {
        List<EspecialidadeModel> especialidades = especialidadeRepository.findAll();
        return especialidades.stream()
                .map(especialidade -> especialidade.toDTO())
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EspecialidadeDTO obterPorNome(String nome) {
        Optional<EspecialidadeModel> especialidade = Optional.ofNullable(especialidadeRepository.findByNome(nome).orElseThrow(() -> new ObjectNotFoundException("Especialidade com ID " + nome + " não encontrada.")));
        return especialidade.get().toDTO();
    }
    @Transactional
    public EspecialidadeDTO salvar(EspecialidadeModel novaEspecialidade) {
        try {
            if (especialidadeRepository.existsByNome(novaEspecialidade.getNome())) {
                throw new ConstraintException("Já existe uma especialidade com esse nome '" + novaEspecialidade.getNome() + "' na base de dados!");
            }

            return especialidadeRepository.save(novaEspecialidade).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar a especialidade '" + novaEspecialidade.getNome() + "'!");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar a especialidade '" + novaEspecialidade.getNome() + "'.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar a especialidade '" + novaEspecialidade.getNome() + "'. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar a especialidade '" + novaEspecialidade.getNome() + "'. Falha na conexão com o banco de dados!");
        }
    }
    @Transactional
    public EspecialidadeDTO atualizar(EspecialidadeModel especialidadeExistente) {
        try {
            if (!especialidadeRepository.existsById(especialidadeExistente.getId())) {
                throw new ObjectNotFoundException("Especialidade com ID " + especialidadeExistente.getId() + " não encontrada!");
            }
            if (especialidadeRepository.existsByNomeAndIdNot(especialidadeExistente.getNome(), especialidadeExistente.getId())) {
                throw new ConstraintException("Já existe uma especialidade com esse nome '" + especialidadeExistente.getNome() + "' na base de dados!");
            }
            return especialidadeRepository.save(especialidadeExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar a especialidade '" + especialidadeExistente.getNome() + "'!");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao atualizar a especialidade '" + especialidadeExistente.getNome() + "': Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar a especialidade '" + especialidadeExistente.getNome() + "'. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar a especialidade '" + especialidadeExistente.getNome() + "'. Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar a especialidade '" + especialidadeExistente.getNome() + "'. Não encontrada no banco de dados!");
        }
    }
    @Transactional
    public void deletar(EspecialidadeModel especialidadeExistente) {
        try {
            if (!especialidadeRepository.existsById(especialidadeExistente.getId())) {
                throw new ObjectNotFoundException("Especialidade inexistente na base de dados!");
            }
            especialidadeRepository.delete(especialidadeExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar a especialidade '" + especialidadeExistente.getNome() + "'. Pode estar vinculada a outros registros!");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar a especialidade '" + especialidadeExistente.getNome() + "': Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar a especialidade '" + especialidadeExistente.getNome() + "'. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível deletar a especialidade '" + especialidadeExistente.getNome() + "'. Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar a especialidade '" + especialidadeExistente.getNome() + "'. Não encontrada no banco de dados!");
        }
    }
}
