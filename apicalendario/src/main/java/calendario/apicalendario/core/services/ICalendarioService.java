package calendario.apicalendario.core.services;

import calendario.apicalendario.domain.dtos.FestivosDTO;
import calendario.apicalendario.domain.entities.Calendario;
import calendario.apicalendario.domain.entities.Tipo;

import java.util.List;

public interface ICalendarioService {
    public List<Calendario> listar(int año);
    public List<Calendario> generar(int año);
    public List<FestivosDTO> obtenerFestivos(int año);
}
