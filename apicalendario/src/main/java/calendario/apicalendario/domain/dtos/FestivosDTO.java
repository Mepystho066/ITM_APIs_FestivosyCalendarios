package calendario.apicalendario.domain.dtos;

import java.time.LocalDate;

public class FestivosDTO {
    
    private String festivo; 
    private LocalDate fecha; 
    public FestivosDTO(String festivo, LocalDate fecha){
        this.festivo = festivo;
        this.fecha = fecha;
    }

    public String getFestivo() {
        return festivo;
    }
    public void setFestivo(String festivo) {
        this.festivo = festivo;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
