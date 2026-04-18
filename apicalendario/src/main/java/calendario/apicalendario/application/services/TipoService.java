package calendario.apicalendario.application.services;

import java.util.List;

import org.springframework.stereotype.Service;

import calendario.apicalendario.core.services.ITipoService;
import calendario.apicalendario.domain.entities.Tipo;
import calendario.apicalendario.infrastructure.repository.ITipoRepository;

@Service
public class TipoService implements ITipoService{
    private ITipoRepository repository;

    @Override
    public List<Tipo> listar() {
        return repository.findAll();
    }

    @Override
    public Tipo obtenerId(int id) {
        return repository.getTipoById(id);
    }
}
