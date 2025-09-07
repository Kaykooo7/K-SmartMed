package consultas.service;

import consultas.exception.*;
import consultas.model.AdministradorModel;
import consultas.repository.AdministradorRepository;
import consultas.rest.dto.AdministradorDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdministradorService {

    private AdministradorRepository administradorRepository;




    @Transactional
    public AdministradorDTO buscarPorId(Integer id) {
        AdministradorModel Administrador = administradorRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Administrador com ID " + id + " não encontrado."));
        return Administrador.toDTO();
    }

    @Transactional(readOnly = true)
    public List<AdministradorDTO> listarTodos() {
        List<AdministradorModel> administradores = administradorRepository.findAll();
        return administradores.stream()
                .map(administrador -> administrador.toDTO())
                .collect(Collectors.toList());
    }

    @Transactional
    public AdministradorDTO salvar(AdministradorModel novoAdministrador) {
        try {

            if (administradorRepository.existsById(novoAdministrador.toDTO().getId())) {
                throw new ConstraintException("Já existe um administrador com esse ID  na base de dados!");
            }


            return administradorRepository.save(novoAdministrador).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar o administrador " + novoAdministrador.toDTO().getNome() + " !");
        } catch (ConstraintException e) {

            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar o administrador " + novoAdministrador.toDTO().getNome() + ".");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar o administrador " + novoAdministrador.toDTO().getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar o administrador " + novoAdministrador.toDTO().getNome() + ". Falha na conexão com o banco de dados!");
        }
    }

    @Transactional
    public void deletar(AdministradorModel administradorExistente){
        try {
            if (!administradorRepository.existsById(administradorExistente.toDTO().getId())) {
                throw new ConstraintException("Médico inexistente na base de dados!");
            }


            administradorRepository.delete(administradorExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar o administrador " + administradorExistente.toDTO().getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar o administrador " + administradorExistente.toDTO().getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar o administrador " + administradorExistente.toDTO().getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar ou deletar " + administradorExistente.toDTO().getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar o administrador" + administradorExistente.toDTO().getNome() + ". Não encontrado no banco de dados!");
        }

    }
}
