package eventosweb.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import eventosweb.modelo.entities.Destacado;
import eventosweb.modelo.entities.EstadoEvento;
import eventosweb.modelo.entities.Evento;


public interface EventoRepository extends JpaRepository<Evento, Integer> {
public List<Evento> findByNombreContaining(String cadena);
public List<Evento> findByDestacadoAndEstado(Destacado destacado, EstadoEvento estado);
@Query("SELECT e FROM Evento e WHERE e.destacado = :destacado AND e.estado = :estado")
List<Evento> findDestacadosYActivos(@Param("destacado") Destacado destacado, @Param("estado") EstadoEvento estado);
	//@Query("from Perfil p where p.nombre like ?1")
	//public List<Perfil> findByPerfil(String cadena);
	
}
