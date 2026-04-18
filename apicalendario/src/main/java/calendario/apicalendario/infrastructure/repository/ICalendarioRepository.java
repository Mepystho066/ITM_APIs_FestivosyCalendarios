package calendario.apicalendario.infrastructure.repository;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import calendario.apicalendario.domain.entities.Calendario;


@Repository
public interface ICalendarioRepository extends JpaRepository<Calendario, Long> {
    List<Calendario> findByFechaBetween(Date fechaInicio, Date fechaFin);
}
