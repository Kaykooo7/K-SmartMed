package consultas.service;

import consultas.exception.*;
import consultas.model.FormaPagamentoModel;
import consultas.repository.FormaPagamentoRepository;
import consultas.rest.dto.FormaPagamentoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FormaPagamentoService {
    @Autowired
    private FormaPagamentoRepository formaPagamentoRepository;

    @Transactional(readOnly = true)
    public FormaPagamentoDTO obterPorId(int id) {
        FormaPagamentoModel formaPagamento = formaPagamentoRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Forma de pagamento com ID " + id + " não encontrada."));
        return formaPagamento.toDTO();
    }

    @Transactional(readOnly = true)
    public List<FormaPagamentoDTO> obterTodos() {
        List<FormaPagamentoModel> formasPagamento = formaPagamentoRepository.findAll();
        return formasPagamento.stream()
                .map(FormaPagamentoModel::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public FormaPagamentoDTO salvar(FormaPagamentoModel novaFormaPagamento) {

        try {
            if (formaPagamentoRepository.existsByDescricao(novaFormaPagamento.getDescricao())) {
                throw new ConstraintException("Já existe uma forma de pagamento com a descrição '" +
                        novaFormaPagamento.getDescricao() + "' na base de dados!");
            }
            return formaPagamentoRepository.save(novaFormaPagamento).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar a forma de pagamento '" +
                    novaFormaPagamento.getDescricao() + "'!");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar a forma de pagamento '" +
                        novaFormaPagamento.getDescricao() + "'.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar a forma de pagamento '" +
                    novaFormaPagamento.getDescricao() + "'. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar a forma de pagamento '" +
                    novaFormaPagamento.getDescricao() + "'. Falha na conexão com o banco de dados!");
        }
    }

    @Transactional
    public FormaPagamentoDTO atualizar(FormaPagamentoModel formaPagamentoExistente) {

        try {
            if (!formaPagamentoRepository.existsById(formaPagamentoExistente.getId())) {
                throw new ObjectNotFoundException("A forma de pagamento com ID " +
                        formaPagamentoExistente.getId() + " não existe na base de dados!");
            }
            return formaPagamentoRepository.save(formaPagamentoExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar a forma de pagamento '" +
                    formaPagamentoExistente.getDescricao() + "'!");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao atualizar a forma de pagamento '" +
                        formaPagamentoExistente.getDescricao() + "': Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar a forma de pagamento '" +
                    formaPagamentoExistente.getDescricao() + "'. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar a forma de pagamento '" +
                    formaPagamentoExistente.getDescricao() + "'. Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar a forma de pagamento '" +
                    formaPagamentoExistente.getDescricao() + "'. Não encontrada no banco de dados!");
        }
    }

    @Transactional
    public void deletar(FormaPagamentoModel formaPagamentoExistente) {

        try {
            if (!formaPagamentoRepository.existsById(formaPagamentoExistente.getId())) {
                throw new ObjectNotFoundException("Forma de pagamento inexistente na base de dados!");
            }
            formaPagamentoRepository.delete(formaPagamentoExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar a forma de pagamento '" +
                    formaPagamentoExistente.getDescricao() + "'!");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar a forma de pagamento '" +
                        formaPagamentoExistente.getDescricao() + "': Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar a forma de pagamento '" +
                    formaPagamentoExistente.getDescricao() + "'. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível deletar a forma de pagamento '" +
                    formaPagamentoExistente.getDescricao() + "'. Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar a forma de pagamento '" +
                    formaPagamentoExistente.getDescricao() + "'. Não encontrada no banco de dados!");
        }
    }
}
