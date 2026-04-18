package calendario.apicalendario.domain.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "tipo")
public class Tipo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Secuencia_de_tipo")
    @SequenceGenerator(name="Secuencia_de_tipo", sequenceName = "tipo_secuencia", allocationSize = 1)
    @Column(name = "id")
    private Integer id;

    @Column(name = "tipo")
    private String tipo;

    public Tipo() {
    }

    public Tipo(Integer id, String tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
