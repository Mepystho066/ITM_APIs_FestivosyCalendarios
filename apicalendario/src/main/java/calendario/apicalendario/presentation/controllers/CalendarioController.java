package calendario.apicalendario.presentation.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMethod;

import calendario.apicalendario.core.services.ICalendarioService;
import calendario.apicalendario.domain.dtos.FestivosDTO;
import calendario.apicalendario.domain.entities.Calendario;

@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {

    private ICalendarioService service;
    
    public CalendarioController(ICalendarioService service){
        this.service = service;
    }

    @RequestMapping(value="/listar/{año}", method=RequestMethod.GET)
    public List<Calendario> listar(@PathVariable int año) {
        return service.listar(año);
    }
    
    @RequestMapping(value="/", method=RequestMethod.GET)
    public String test() {
        return new String("Hola Mundo");
    }

    @RequestMapping(value="/generar/{año}", method=RequestMethod.GET)
    public List<Calendario> generar(@PathVariable int año) {
        return service.generar(año);
    }
    
    @RequestMapping(value="/obtener/{año}", method=RequestMethod.GET)
    public List<FestivosDTO> obtener(@PathVariable int año) {
        return service.obtenerFestivos(año);
    }
}
