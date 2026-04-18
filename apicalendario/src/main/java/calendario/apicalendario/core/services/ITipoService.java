package calendario.apicalendario.core.services;

import java.util.List;
import calendario.apicalendario.domain.entities.Tipo;

public interface ITipoService {
    public List<Tipo> listar();
    public Tipo obtenerId(int id);
}
