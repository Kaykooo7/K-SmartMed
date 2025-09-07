package consultas.repository;

import consultas.model.ConsultaModel;
import consultas.model.FormaPagamentoModel;
import consultas.model.PacienteModel;
import consultas.rest.dto.ConsultaDTO;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ConsultaRepository extends JpaRepository<ConsultaModel, Integer> {
    Optional<ConsultaModel> findById(BigDecimal id);
    boolean existsById(BigDecimal id);

    ConsultaModel getFormaPagamento(FormaPagamentoModel formaPagamento);

    List<ConsultaModel> findAllByPaciente(PacienteModel paciente);

    List<ConsultaModel> findAllByMedico();

    List<ConsultaModel> findAllByStatus(String status);

    boolean existsByPacienteAndDataConsulta(PacienteModel paciente, LocalDateTime dataConsulta);

    void delete(ConsultaModel consultaExistente);

    ConsultaModel save(ConsultaModel novaConsulta);


    List<ConsultaDTO> findAllByPaciente(Specification<ConsultaModel> filtrar, Sort dataHora);

    @Query("""
     select c.medico.especialidade.nome as especialidade, count(c) as qtd
          from ConsultaModel c
               where c.status = consultas.model.ConsultaModel.StatusConsulta.REALIZADA
                    and c.dataConsulta between :inicio and :fim
                         group by c.medico.especialidade.nome
                              order by count(c) desc
                                    """)
    List<Object[]> relatorioEspecialidades(@Param("inicio") LocalDateTime inicio,
                                           @Param("fim") LocalDateTime fim);

    @Query("SELECT c FROM ConsultaModel c " +
            "WHERE c.medico.id = :medicoId " +
            "AND c.dataConsulta >= :inicio " +
            "ORDER BY c.dataConsulta ASC")
    List<ConsultaModel> findConsultasPorMedicoEData(@Param("medicoId") Long medicoId,
                                                    @Param("inicio") LocalDateTime inicio);

    @Query("""
        SELECT c FROM ConsultaModel c
        WHERE c.paciente.id = :pacienteID
          AND (:status IS NULL OR c.status = :status)
          AND (:medicoID IS NULL OR c.medico.id = :medicoID)
          AND (c.dataConsulta BETWEEN :dataInicio AND :dataFim)
        ORDER BY c.dataConsulta DESC
    """)
    List<ConsultaModel> buscarHistorico(
            @Param("pacienteID") Long pacienteID,
            @Param("status") String status,
            @Param("medicoID") Long medicoID,
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim
    );
    @Query("""
    SELECT c FROM ConsultaModel c
    WHERE c.medico.id = :medicoID
      AND DATE(c.dataConsulta) = :data
    ORDER BY c.dataConsulta
""")
    List<ConsultaModel> findConsultasByMedicoAndData(@Param("medicoID") Long medicoID, @Param("data") LocalDate data);

    @Query("""
    SELECT new consultas.rest.dto.RankingMedicoDTO(c.medico.nome, COUNT(c))
    FROM ConsultaModel c
    WHERE c.status = 'REALIZADA'
      AND MONTH(c.dataConsulta) = :mes
      AND YEAR(c.dataConsulta) = :ano
    GROUP BY c.medico
    ORDER BY COUNT(c) DESC
""")
    List<consultas.rest.dto.RankingMedicoDTO> findRankingMedicosMaisAtivos(
            @Param("mes") int mes,
            @Param("ano") int ano
    );
}
