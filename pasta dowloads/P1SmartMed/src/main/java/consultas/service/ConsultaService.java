package consultas.service;

import consultas.exception.*;
import consultas.model.ConsultaModel;
import consultas.model.MedicoModel;
import consultas.model.PacienteModel;
import consultas.repository.ConsultaRepository;
import consultas.repository.FormaPagamentoRepository;
import consultas.repository.MedicoRepository;
import consultas.repository.PacienteRepository;
import consultas.rest.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ConsultaService {
    @Autowired
    private ConsultaRepository consultaRepository;
    @Autowired
    private MedicoRepository medicoRepository;
    @Autowired
    private PacienteRepository pacienteRepository;
    @Autowired
    private FormaPagamentoRepository formaPagamentoRepository;

    private final ModelMapper modelMapper = new ModelMapper();


    @Transactional(readOnly = true)
    public ConsultaDTO obterPorId(int id) {
        ConsultaModel Consulta = consultaRepository.findById(BigDecimal.ONE).orElseThrow(() -> new ObjectNotFoundException("Recepcionista com ID " + id + " não encontrado."));
        return Consulta.toDTO();
    }

    @Transactional
    public List<ConsultaDTO> obterPorPaciente(PacienteModel paciente) {
        List<ConsultaModel> ConsultasPaciente = consultaRepository.findAllByPaciente(paciente);
        return ConsultasPaciente.stream()
                .map(consulta -> consulta.toDTO())
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ConsultaDTO> obterPorStatus(String status) {
        List<ConsultaModel> consultasStatus = consultaRepository.findAllByStatus(status);
        return consultasStatus.stream()
                .map(consulta -> consulta.toDTO())
                .collect(Collectors.toList());
    }

    @Transactional
    public List<ConsultaDTO> obterPorMedico(MedicoModel medico) {
        List<ConsultaModel> ConsultasMedico = consultaRepository.findAllByMedico();
        return ConsultasMedico.stream()
                .map(consulta -> consulta.toDTO())
                .collect(Collectors.toList());
    }
    @Transactional
    public ConsultaDTO salvar(ConsultaModel novaConsulta) {
        try {
            if (novaConsulta.getPaciente() == null || novaConsulta.getPaciente().getId() == 0) {
                throw new ObjectNotFoundException("Paciente não informado.");
            }

            PacienteModel paciente = pacienteRepository.findById(novaConsulta.getPaciente().getId())
                    .orElseThrow(() -> new ObjectNotFoundException("Paciente com ID " + novaConsulta.getPaciente().getId() + " não encontrado."));

            novaConsulta.setPaciente(paciente);
            validarRegrasNegocio(novaConsulta);
            ConsultaModel consultaSalva = consultaRepository.save(novaConsulta);
            return convertToDTO(consultaSalva);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar a consulta!");
        } catch (BusinessRuleException | ObjectNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new SQLException("Erro! Não foi possível salvar a consulta. Falha na conexão com o banco de dados!");
        }
    }
    @Transactional
    public ConsultaDTO atualizar(ConsultaModel consultaExistente) {
        try {
            if (!consultaRepository.existsById(consultaExistente.getId())) {
                throw new ObjectNotFoundException("Consulta com ID " + consultaExistente.getId() + " não encontrada.");
            }
            PacienteModel paciente = pacienteRepository.findById(consultaExistente.getPaciente().getId())
                    .orElseThrow(() -> new ObjectNotFoundException("Paciente com ID " + consultaExistente.getPaciente().getId() + " não encontrado."));

            consultaExistente.setPaciente(paciente);
            validarRegrasNegocioAtualizacao(consultaExistente);
            ConsultaModel consultaAtualizada = consultaRepository.save(consultaExistente);
            return convertToDTO(consultaAtualizada);

        } catch (ObjectNotFoundException | BusinessRuleException e) {
            throw e;
        } catch (Exception e) {
            throw new SQLException("Erro! Não foi possível atualizar a consulta. Falha na conexão com o banco de dados!");
        }
    }
    @Transactional
    public void deletar(ConsultaModel consultaExistente) {
        try {
            if (!consultaRepository.existsById(consultaExistente.getId())) {
                throw new ObjectNotFoundException("Consulta inexistente na base de dados!");
            }
            ConsultaModel consulta = consultaRepository.findById(consultaExistente.getId())
                    .orElseThrow(() -> new ObjectNotFoundException("Consulta não encontrada."));

            if (consulta.getStatus() == ConsultaModel.StatusConsulta.REALIZADA) {
                throw new BusinessRuleException("Não é possível deletar uma consulta já realizada!");
            }
            consultaRepository.delete(consultaExistente);

        } catch (ObjectNotFoundException | BusinessRuleException e) {
            throw e;
        } catch (Exception e) {
            throw new SQLException("Erro! Não foi possível deletar a consulta. Falha na conexão com o banco de dados!");
        }
    }
    @Transactional(readOnly = true)
    public List<ConsultaDTO> obterPorPaciente(int pacienteId) {
        PacienteModel paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new ObjectNotFoundException("Paciente com ID " + pacienteId + " não encontrado."));

        List<ConsultaModel> consultas = consultaRepository.findAllByPaciente(paciente);
        return consultas.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ConsultaDTO> obterPorStatus(ConsultaModel.StatusConsulta status) {
        List<ConsultaModel> consultas = consultaRepository.findAllByStatus(String.valueOf(status));
        return consultas.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Autowired
    private ConsultaDTO convertToDTO(ConsultaModel consulta) {
        ConsultaDTO dto = modelMapper.map(consulta, ConsultaDTO.class);
        dto.setPacienteId(consulta.getPaciente().getId());
        dto.setPacienteNome(consulta.getPaciente().getNome());
        dto.setPacienteCpf(consulta.getPaciente().getCpf());
        return dto;
    }

    private void validarRegrasNegocio(ConsultaModel consulta) {
        if (consulta.getDataConsulta().isBefore(LocalDateTime.now())) {
            throw new BusinessRuleException("Não é possível agendar consulta para data/hora no passado!");
        }
        if (consultaRepository.existsByPacienteAndDataConsulta(consulta.getPaciente(), consulta.getDataConsulta())) {
            throw new BusinessRuleException("Já existe uma consulta agendada para este paciente nesta data e horário!");
        }
    }

    private void validarRegrasNegocioAtualizacao(ConsultaModel consulta) {
        ConsultaModel consultaExistente = consultaRepository.findById(consulta.getId())
                .orElseThrow(() -> new ObjectNotFoundException("Consulta não encontrada."));
        if (consultaExistente.getStatus() == ConsultaModel.StatusConsulta.REALIZADA) {
            throw new BusinessRuleException("Não é possível alterar uma consulta já realizada!");
        }

        if (!consulta.getDataConsulta().equals(consultaExistente.getDataConsulta())) {
            if (consulta.getDataConsulta().isBefore(LocalDateTime.now())) {
                throw new BusinessRuleException("Não é possível alterar consulta para data/hora no passado!");
            }
            if (consultaRepository.existsByPacienteAndDataConsulta(consulta.getPaciente(), consulta.getDataConsulta())) {
                throw new BusinessRuleException("Já existe uma consulta agendada para este paciente nesta data e horário!");
            }
        }
    }

    public Map<String, Object> gerarRelatorioFaturamento(LocalDate dataInicio, LocalDate dataFim, String status) {
        List<ConsultaModel> consultas = consultaRepository.findAllByStatus(status).stream()
                .filter(c -> c.getStatus() == ConsultaModel.StatusConsulta.REALIZADA)
                .filter(c -> {
                    LocalDate data = c.getDataConsulta().toLocalDate();
                    return !data.isBefore(dataInicio) && !data.isAfter(dataFim);
                }).toList();

        double total = consultas.stream().mapToDouble(ConsultaModel::getValor).sum();

        Map<Integer, Double> porFormaPagamento = consultas.stream()
                .collect(Collectors.groupingBy(
                        ConsultaModel::getFormaPagamentoID, // chave = id da forma de pagamento
                        Collectors.summingDouble(ConsultaModel::getValor) // soma os valores das consultas
                ));

         Map<Integer, Double> porConvenio = consultas.stream()
                .collect(Collectors.groupingBy(
                        ConsultaModel::getConvenioID,Collectors.summingDouble(ConsultaModel::getValor)
                ));

         Map<String, Object> resposta = new HashMap<>();
resposta.put("total", total);
resposta.put("porFormaPagamento", porFormaPagamento);
resposta.put("porConvenio", porConvenio);

    return resposta;}
    @Transactional
    public ConsultaDTO agendarAutomatico(AgendamentoAutomaticoDTO dto) {
        MedicoModel medico = null;

        if (dto.getMedicoID() != null) {
            medico = medicoRepository.findById(Math.toIntExact(dto.getMedicoID()))
                    .orElseThrow(() -> new RuntimeException("Médico não encontrado"));
        } else if (dto.getEspecialidadeID() != null) {
            // pega o primeiro médico da especialidade
            medico = (MedicoModel) medicoRepository.findFirstByEspecialidadeId(dto.getEspecialidadeID())
                    .orElseThrow(() -> new RuntimeException("Nenhum médico encontrado para a especialidade"));
        }

        // busca consultas já agendadas para o médico a partir da data inicial
        List<ConsultaModel> ocupadas = consultaRepository.findConsultasPorMedicoEData(
                (long) medico.getId(), dto.getDataHoraInicial()
        );

        LocalDateTime horario = dto.getDataHoraInicial();
        int duracao = dto.getDuracaoConsultaMinutos();

        // procurar primeiro horário livre
        for (ConsultaModel consulta : ocupadas) {
            LocalDateTime inicioOcupado = consulta.getDataConsulta();
            LocalDateTime fimOcupado = inicioOcupado.plusMinutes(30);

            if (horario.plusMinutes(duracao).isBefore(inicioOcupado)) {
                break; // encontramos espaço antes da próxima consulta
            } else {
                horario = fimOcupado; // pula para depois da consulta ocupada
            }
        }

        // calcular valor (desconto convênio = 50%)
        double valor = medico.getValorConsultaReferencia();
        if (dto.getConvenioID() != null) {
            valor = valor * 0.5;
        }

        // salvar consulta
        ConsultaModel nova = new ConsultaModel();
        nova.setPaciente(pacienteRepository.findById(Math.toIntExact(dto.getPacienteID()))
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado")));
        nova.setMedico(medico);
        nova.setEspecialidade(medico.getEspecialidade());
        nova.setDataConsulta(horario);
        nova.setValor(valor);
        nova.setStatus(ConsultaModel.StatusConsulta.valueOf("AGENDADA"));
        consultaRepository.save(nova);

        return new ConsultaDTO(
                nova.getId(), nova.getDataConsulta(),
                medico.getNome(), medico.getEspecialidade().getNome(),
                nova.getPaciente().getNome(), valor
        );
    }
    @Transactional
    public CancelamentoConsultaResponse cancelar(CancelamentoConsultaRequest req) {
        ConsultaModel consulta = consultaRepository.findById(req.getConsultaID())
                .orElseThrow(() -> new ObjectNotFoundException(
                        "Consulta com ID " + req.getConsultaID() + " não encontrada."));

        // Somente AGENDAda
         if (consulta.getStatus() != ConsultaModel.StatusConsulta.AGENDADA) {
             throw new BusinessRuleException("Somente consultas AGENDAda podem ser canceladas.");
         }

         // Data deve ser futura
         LocalDateTime agora = LocalDateTime.now();
         if (!consulta.getDataConsulta().isAfter(agora)) {
             throw new BusinessRuleException("Somente é possível cancelar consultas futuras.");
         }

         // Motivo obrigatório -> salva em observações (concatena se já existir)
        String obsAtual = consulta.getObservacoes() == null ? "" : consulta.getObservacoes().trim();
         String obsFinal = (obsAtual.isEmpty() ? "" : (obsAtual + " | ")) + "Cancelada: " + req.getMotivo();
         consulta.setObservacoes(obsFinal);

         // Atualiza status
        consulta.setStatus(ConsultaModel.StatusConsulta.CANCELADA);

           consultaRepository.save(consulta);

           return new CancelamentoConsultaResponse(
                   "Consulta cancelada com sucesso",
                   consulta.getStatus().name()
           );
    }

    public List<ConsultaHistoricoDTO> buscarHistorico(ConsultaHistoricoFiltroDTO filtro) {
        List<ConsultaModel> consultas = consultaRepository.buscarHistorico(
                filtro.getPacienteID(),
                filtro.getStatus(),
                filtro.getMedicoID(),
                filtro.getDataInicio(),
                filtro.getDataFim()
        );

        return consultas.stream().map(c ->
                new ConsultaHistoricoDTO(
                        c.getDataConsulta(),
                        (String) c.getMedico().getNome(),
                        c.getMedico().getEspecialidade().getNome(),
                        c.getValor(),
                        c.getStatus(),
                        c.getObservacoes()
                )
        ).collect(Collectors.toList());
    }
}




