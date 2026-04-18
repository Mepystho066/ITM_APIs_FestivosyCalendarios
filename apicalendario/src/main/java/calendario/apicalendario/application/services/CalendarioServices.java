package calendario.apicalendario.application.services;

import org.springframework.stereotype.Service;

import calendario.apicalendario.core.services.ICalendarioService;
import calendario.apicalendario.domain.dtos.FestivosDTO;
import calendario.apicalendario.domain.entities.Calendario;
import calendario.apicalendario.domain.entities.Tipo;
import calendario.apicalendario.infrastructure.integration.FestivoCliente;
import calendario.apicalendario.infrastructure.repository.ICalendarioRepository;
import calendario.apicalendario.infrastructure.repository.ITipoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.*;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CalendarioServices implements ICalendarioService{
    private ICalendarioRepository repository;
    private FestivoCliente integration;
    private ITipoRepository reposioTipo;
    private static final Logger logger = LoggerFactory.getLogger(CalendarioServices.class);

    public CalendarioServices(ICalendarioRepository repository, FestivoCliente integration, ITipoRepository reposioTipo){
        this.repository = repository;
        this.integration = integration;
        this.reposioTipo = reposioTipo;
    }

    @Override
    public List<Calendario> listar(int año) {

        LocalDate inicio = LocalDate.of(año, 1, 1);
        LocalDate fin = LocalDate.of(año, 12, 31);
        Date fechaInicio = Date.from(inicio.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date fechaFin = Date.from(fin.atStartOfDay(ZoneId.systemDefault()).toInstant());
        return repository.findByFechaBetween(fechaInicio, fechaFin);
    }

   @Override
    public List<Calendario> generar(int año) {
    try {
        Tipo tipoLaboral = reposioTipo.getTipoById(1);
        Tipo tipoFinDeSemana = reposioTipo.getTipoById(2);
        Tipo tipoFestivo = reposioTipo.getTipoById(3);
        List<FestivosDTO> festivosDTO = integration.obtenerFestivos(año);


        Set<LocalDate> diasFestivos = festivosDTO.stream()
                .map(FestivosDTO::getFecha)
                .collect(Collectors.toSet());

        List<Calendario> calendarioAnual = new ArrayList<>();
        LocalDate fecha = LocalDate.of(año, 1, 1);

        while (fecha.getYear() == año) {

            Calendario diaCalendario = new Calendario();

            diaCalendario.setFecha(
                    Date.from(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant())
            );

            String diaSemana = fecha.getDayOfWeek()
                    .getDisplayName(TextStyle.FULL, new Locale("es", "ES"));

            diaCalendario.setDescripcion(diaSemana);

            if (diasFestivos.contains(fecha)) {
                diaCalendario.setTipo(tipoFestivo);
            } else {
                DayOfWeek dow = fecha.getDayOfWeek();
                if (dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY) {
                    diaCalendario.setTipo(tipoFinDeSemana);
                } else {
                    diaCalendario.setTipo(tipoLaboral);
                }
            }

            calendarioAnual.add(diaCalendario);
            fecha = fecha.plusDays(1);
        }
        // System.out.println(calendarioAnual.size());
        repository.saveAll(calendarioAnual);
        return calendarioAnual;

    } catch (Exception e) {
        logger.error("Error generando calendario", e);
        return null;    
    }
    
}

    @Override
    public List<FestivosDTO> obtenerFestivos(int año) {
        return integration.obtenerFestivos(año);
    }

}
