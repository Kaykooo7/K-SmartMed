package consultas.service;

import consultas.exception.*;
import consultas.model.MedicoModel;
import consultas.repository.MedicoRepository;
import consultas.rest.dto.MedicoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class MedicoService {
    @Autowired
    private MedicoRepository medicoRepository;



    @Transactional(readOnly = true)
    public MedicoDTO obterPorId(int id) {
        MedicoModel Medico = medicoRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Médico com ID " + id + " não encontrado."));
        return Medico.toDTO();
    }

    @Transactional(readOnly = true)
    public List<MedicoDTO> obterTodos() {
        List<MedicoModel> medicos = medicoRepository.findAll();
        return medicos.stream()
                .map(medico -> medico.toDTO())
                .collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public List<MedicoDTO> obterAtivos(int id){
        List<MedicoModel> medicosAtivos = medicoRepository.findAllByAtivoIsTrue();
        return medicosAtivos.stream()
                .map(medico -> medico.toDTO())
                .collect(Collectors.toList());
    }

    @Transactional
    public MedicoDTO salvar(MedicoModel novoMedico) {

        try {


            if (medicoRepository.existsById(novoMedico.toDTO().getId())) {
                throw new ConstraintException("Já existe um médico com esse ID  na base de dados!");
            }


            return medicoRepository.save(novoMedico).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar o médico " + novoMedico.toDTO().getNome() + " !");
        } catch (ConstraintException e) {

            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar o médico " + novoMedico.toDTO().getNome() + ".");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar o médico " + novoMedico.toDTO().getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar o médico " + novoMedico.toDTO().getNome() + ". Falha na conexão com o banco de dados!");
        }
    }


    @Transactional
    public MedicoDTO atualizar(MedicoModel medicoExistente) {

        try {

            if (!medicoRepository.existsById(medicoExistente.toDTO().getId())) {
                throw new ConstraintException("O médico com esse ID " + medicoExistente.toDTO().getId() + " não existe na base de dados!");
            }

            return medicoRepository.save(medicoExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar o paciente " + medicoExistente.toDTO().getNome() + " !");
        } catch (ConstraintException e) {

            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao atualizar o médico " + medicoExistente.toDTO().getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar o médico " + medicoExistente.toDTO().getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar o médico " + medicoExistente.toDTO().getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar o médico" + medicoExistente.toDTO().getNome() + ". Não encontrado no banco de dados!");
        }
    }



    @Transactional
    public void deletar(MedicoModel medicoExistente) {

        try {
            if (!medicoRepository.existsById(medicoExistente.toDTO().getId())) {
                throw new ConstraintException("Médico inexistente na base de dados!");
            }


            medicoRepository.delete(medicoExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar o médico " + medicoExistente.toDTO().getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar o médico " + medicoExistente.toDTO().getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar o médico " + medicoExistente.toDTO().getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar ou deletar " + medicoExistente.toDTO().getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar o médico" + medicoExistente.toDTO().getNome() + ". Não encontrado no banco de dados!");
        }
    }

}
