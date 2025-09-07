package consultas.service;

import consultas.model.ConsultaModel;
import consultas.model.MedicoModel;
import consultas.repository.ConsultaRepository;
import consultas.repository.MedicoRepository;
import consultas.rest.dto.AgendaMedicoDTO;
import consultas.rest.dto.AgendaMedicoFiltroDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AgendaService {

    @Autowired
        private final ConsultaRepository consultaRepository;
        private final MedicoRepository medicoRepository;

        public AgendaService(ConsultaRepository consultaRepository, MedicoRepository medicoRepository) {
            this.consultaRepository = consultaRepository;
            this.medicoRepository = medicoRepository;
        }

        public AgendaMedicoDTO consultarAgenda(AgendaMedicoFiltroDTO filtro) {
            MedicoModel medico = medicoRepository.findById(Math.toIntExact(filtro.getMedicoID()))
                    .orElseThrow(() -> new RuntimeException("Médico não encontrado"));

            if (!medico.isAtivo()) {
                throw new RuntimeException("Médico inativo não pode ter agenda consultada");
            }

            LocalDate data = filtro.getData();
            List<ConsultaModel> consultas = consultaRepository.findConsultasByMedicoAndData((long) medico.getId(), data);

            // horários já ocupados
            List<String> ocupados = consultas.stream()
                    .map(c -> c.getDataConsulta().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                    .collect(Collectors.toList());

            // gerar horários padrão do dia (08:00 - 18:00, intervalo de 30 min)
            List<String> todosHorarios = new ArrayList<>();
            LocalTime inicio = LocalTime.of(8, 0);
            LocalTime fim = LocalTime.of(18, 0);

            while (!inicio.isAfter(fim.minusMinutes(30))) {
                if (!data.equals(LocalDate.now()) || !inicio.isBefore(LocalTime.now())) {
                    todosHorarios.add(inicio.format(DateTimeFormatter.ofPattern("HH:mm")));
                }
                inicio = inicio.plusMinutes(30);
            }

            // horários disponíveis
            List<String> disponiveis = todosHorarios.stream()
                    .filter(h -> !ocupados.contains(h))
                    .collect(Collectors.toList());

            return new AgendaMedicoDTO((String) medico.getNome(), data.toString(), ocupados, disponiveis);
        }
    }

