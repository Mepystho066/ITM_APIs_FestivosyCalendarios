package calendario.apicalendario.domain.entities;
import java.util.Date;
import jakarta.persistence.*;
@Entity
@Table(name = "calendario")
public class Calendario {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Secuencia_de_calendario")
    @SequenceGenerator(name="Secuencia_de_calendario", sequenceName = "calendario_secuencia", allocationSize = 1)
    @Column(name = "id")
    private Long id;

    @Column(name = "fecha")
    private Date fecha;

    @Column(name = "descripcion")
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "idtipo", referencedColumnName = "id")
    private Tipo tipo;
    
    public Calendario() {
    }
    public Calendario(Long id, Date fecha, String descripcion, Tipo tipo) {  
        this.id  = id;
        this.fecha  = fecha;
        this.descripcion  = descripcion;
        this.tipo  = tipo;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Date getFecha() {
        return fecha;
    }
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public Tipo getTipo() {
        return tipo;
    }
    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
    
}
