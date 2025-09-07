package consultas.rest.dto;

import consultas.model.ConvenioModel;
import consultas.model.EspecialidadeModel;
import consultas.model.PacienteModel;

public class AgendamentoRequest {
    public int especialidadeId;
    public int pacienteId;
    public int convenioId;
    public int duracaoMinutos;
}
