package calendario.apicalendario.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import calendario.apicalendario.domain.entities.Tipo;

public interface ITipoRepository extends JpaRepository<Tipo, Long>  {
    @Query("SELECT t FROM Tipo t WHERE LOWER(t.tipo) LIKE LOWER(CONCAT('%', :tipo, '%'))")
    List<Tipo> buscar(@Param("tipo") String tipo);
    Tipo getTipoById(int id);
}
