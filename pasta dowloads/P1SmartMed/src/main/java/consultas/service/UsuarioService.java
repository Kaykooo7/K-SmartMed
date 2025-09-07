package consultas.service;

import consultas.exception.*;
import consultas.model.AdministradorModel;
import consultas.model.UsuarioModel;
import consultas.repository.UsuarioRepository;
import consultas.rest.dto.AdministradorDTO;
import consultas.rest.dto.UsuarioDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {


    private UsuarioRepository usuarioRepository;


    @Transactional
    public UsuarioDTO buscarPorId(Integer id) {
        UsuarioModel Usuario = usuarioRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Usuario com ID " + id + " não encontrado."));
        return Usuario.toDTO();
    }

    @Transactional(readOnly = true)
    public List<UsuarioDTO> listarTodos() {
        List<UsuarioModel> usuarios = usuarioRepository.findAll();
        return usuarios.stream()
                .map(usuario -> usuario.toDTO())
                .collect(Collectors.toList());
    }

    @Transactional
    public UsuarioDTO salvar(UsuarioModel novoUsuario) {
        try {

            if (usuarioRepository.existsById(novoUsuario.toDTO().getId())) {
                throw new ConstraintException("Já existe um usuario com esse ID  na base de dados!");
            }


            return usuarioRepository.save(novoUsuario).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar o usuario " + novoUsuario.toDTO().getNomeUsuario() + " !");
        } catch (ConstraintException e) {

            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar o usuario " + novoUsuario.toDTO().getNomeUsuario() + ".");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar o usuario " + novoUsuario.toDTO().getNomeUsuario() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar o usuario " + novoUsuario.toDTO().getNomeUsuario() + ". Falha na conexão com o banco de dados!");
        }
    }

    @Transactional
    public void deletar(UsuarioModel usuarioExistente) {
        try {
            if (!usuarioRepository.existsById(usuarioExistente.toDTO().getId())) {
                throw new ConstraintException("Usuario inexistente na base de dados!");
            }


            usuarioRepository.delete(usuarioExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar o usuario " + usuarioExistente.toDTO().getNomeUsuario() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar o usuario " + usuarioExistente.toDTO().getNomeUsuario() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar o usuario " + usuarioExistente.toDTO().getNomeUsuario() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar ou deletar " + usuarioExistente.toDTO().getNomeUsuario() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar o usuario" + usuarioExistente.toDTO().getNomeUsuario() + ". Não encontrado no banco de dados!");
        }

    }
}