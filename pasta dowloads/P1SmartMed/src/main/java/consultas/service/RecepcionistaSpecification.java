package consultas.service;


import consultas.model.RecepcionistaModel;
import consultas.rest.dto.FiltroRecepcionistaDTO;
import org.springframework.data.jpa.domain.Specification;

public class RecepcionistaSpecification {

    public static Specification<RecepcionistaModel>filtrar(FiltroRecepcionistaDTO f){
        return (root, query, cb) -> {
            var p = cb.conjunction();

            if (f.getStatus() != null) {
                if ("ATIVO".equalsIgnoreCase(f.getStatus())) {
                    p = cb.and(p, cb.isTrue(root.get("ativo")));
                } else if ("INATIVO".equalsIgnoreCase(f.getStatus())) {
                    p = cb.and(p, cb.isFalse(root.get("ativo")));
                }
            }

            if (f.getDataInicio() != null) {
                p = cb.and(p, cb.greaterThanOrEqualTo(root.get("dataAdmissao"), f.getDataInicio()));
            }
            if (f.getDataFim() != null) {
                p = cb.and(p, cb.lessThanOrEqualTo(root.get("dataAdmissao"), f.getDataFim()));
            }

            return p;
        };
    }
}
