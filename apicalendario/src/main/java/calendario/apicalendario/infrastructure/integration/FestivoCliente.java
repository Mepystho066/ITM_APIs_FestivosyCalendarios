package calendario.apicalendario.infrastructure.integration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import calendario.apicalendario.domain.dtos.FestivosDTO;

import java.util.Arrays;
import java.util.List;

@Service
public class FestivoCliente {
    @Autowired
    private RestTemplate restTemplate;

    public List<FestivosDTO> obtenerFestivos(int año){
        String url = "http://festivos:3000/api/festivos/obtener/" + año;
        ResponseEntity <FestivosDTO[]> respones = restTemplate.exchange(url,HttpMethod.GET,null,FestivosDTO[].class);
        return Arrays.asList(respones.getBody());
    }

}
