package consultas.rest.dto;

import consultas.model.RecepcionistaModel;
import lombok.Data;

import java.util.List;

@Data
public class RecepcionistaRespostaPaginadaDTO {

    private List<RecepcionistaModel> conteudo;
    private int paginaAtual;
    private int totalPaginas;
    private long totalElementos;

    public RecepcionistaRespostaPaginadaDTO(List<RecepcionistaModel> conteudo, int paginaAtual, int totalPaginas, long totalElementos) {
        this.conteudo = conteudo;
        this.paginaAtual = paginaAtual;
        this.totalPaginas = totalPaginas;
        this.totalElementos = totalElementos;
    }

    public List<RecepcionistaModel> getConteudo() { return conteudo; }
    public int getPaginaAtual() { return paginaAtual; }
    public int getTotalPaginas() { return totalPaginas; }
    public long getTotalElementos() { return totalElementos; }
}
