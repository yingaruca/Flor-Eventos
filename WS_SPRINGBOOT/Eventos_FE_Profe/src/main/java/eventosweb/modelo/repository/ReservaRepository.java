package eventosweb.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import eventosweb.modelo.entities.Reserva;
import eventosweb.modelo.entities.Evento;


public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
	List<Reserva> findByEventoIdEvento(Integer idEvento);
	
	public List<Reserva> findByEventoIdEvento(int idEvento);
	public List<Reserva> findByUsuario_IdUsuario(int idUsuario);
	public List<Reserva> findByUsuario_Email(String  email);
	
	public Reserva findByEvento_IdEventoAndUsuario_IdUsuario(int idEvento, int idUsuario);
	
	public  Reserva findByEventoIdEventoAndIdReserva(int  idEvento, int idReserva);
	
}


