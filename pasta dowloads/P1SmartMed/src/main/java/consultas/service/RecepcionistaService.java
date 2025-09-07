package consultas.service;

import consultas.exception.*;
import consultas.model.RecepcionistaModel;
import consultas.repository.RecepcionistaRepository;
import consultas.rest.dto.RecepcionistaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class RecepcionistaService {
    @Autowired
    private static RecepcionistaRepository recepcionistaRepository;



    @Transactional(readOnly = true)
    public RecepcionistaDTO obterPorId(int id) {
        RecepcionistaModel recepcionista = recepcionistaRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Recepcionista com ID " + id + " não encontrado."));
        return recepcionista.toDTO();
    }

    @Transactional(readOnly = true)
    public RecepcionistaDTO obterPorCpf(String cpf) {
        RecepcionistaModel Recepcionista = recepcionistaRepository.findByCpf(cpf).orElseThrow(() -> new ObjectNotFoundException("Recepcionista com CPF" + cpf + "não  encontrado." ));
        return Recepcionista.toDTO();
    }

    @Transactional(readOnly = true)
    public List<RecepcionistaDTO> obterTodos() {
        List<RecepcionistaModel> recepcionistas = recepcionistaRepository.findAll();
        return recepcionistas.stream()
                .map(recepcionista -> recepcionista.toDTO())
                .collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public List<RecepcionistaDTO> obterAtivos(){
        List<RecepcionistaModel> recepcionistasAtivos = recepcionistaRepository.findAllByAtivoIsTrue();
        return recepcionistasAtivos.stream()
                .map(recepcionista -> recepcionista.toDTO())
                .collect(Collectors.toList());
    }

    @Transactional
    public RecepcionistaDTO salvar(RecepcionistaModel novoRecepcionista) {

        try {


            if (recepcionistaRepository.existsById(novoRecepcionista.toDTO().getId())) {
                throw new ConstraintException("Já existe um recepcionista com esse ID  na base de dados!");
            }


            return recepcionistaRepository.save(novoRecepcionista).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar o recepcionista " + novoRecepcionista.toDTO().getNome() + " !");
        } catch (ConstraintException e) {

            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar o recepcionista " + novoRecepcionista.toDTO().getNome() + ".");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar o recepcionidta " + novoRecepcionista.toDTO().getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar o recepcionista " + novoRecepcionista.toDTO().getNome() + ". Falha na conexão com o banco de dados!");
        }
    }


    @Transactional
    public RecepcionistaDTO atualizar(RecepcionistaModel recepcionistaExistente) {

        try {

            if (!recepcionistaRepository.existsById(recepcionistaExistente.toDTO().getId())) {
                throw new ConstraintException("O recepcionista com esse ID " + recepcionistaExistente.toDTO().getId() + " não existe na base de dados!");
            }

            return recepcionistaRepository.save(recepcionistaExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar o recepcionista " + recepcionistaExistente.toDTO().getNome() + " !");
        } catch (ConstraintException e) {

            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao atualizar o recepcionista " + recepcionistaExistente.toDTO().getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar o recepcionista " + recepcionistaExistente.toDTO().getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar o recepcionista " + recepcionistaExistente.toDTO().getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar o recepcionista" + recepcionistaExistente.toDTO().getNome() + ". Não encontrado no banco de dados!");
        }
    }



    @Transactional
    public void deletar(RecepcionistaModel recepcionistaExistente) {

        try {
            if (!recepcionistaRepository.existsById(recepcionistaExistente.toDTO().getId())) {
                throw new ConstraintException("Recepcionista inexistente na base de dados!");
            }


            recepcionistaRepository.delete(recepcionistaExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar o recepcionista " + recepcionistaExistente.toDTO().getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar o recepcionista " + recepcionistaExistente.toDTO().getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar o recepcionista " + recepcionistaExistente.toDTO().getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar ou deletar " + recepcionistaExistente.toDTO().getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar o recepcionista" + recepcionistaExistente.toDTO().getNome() + ". Não encontrado no banco de dados!");
        }
    }

}
