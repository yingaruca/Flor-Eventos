package eventosweb.modelo.dao;

import java.util.List;

import eventosweb.modelo.dto.ReservaDto;
import eventosweb.modelo.entities.Reserva;

public interface ReservaDao {
	
	
	//forma 1
	List<Reserva> buscarReserva(Integer idEvento);
	
	
	//forma 2
	List<Reserva> buscarPorEvento (int idEvento);
	List<Reserva> buscarPorUsuario(int idUsuario);
	List<Reserva> buscarPorEmail (String email);
	Reserva buscarUno(int idReserva);
	
	//insertar reserva
	
	Reserva crearReserva(int idEvento, int idUsuario);

	//eliminar reserva
	int eliminarReserva(Integer idReserva);
	
	//alta reserva
	Reserva updateReserva(Reserva reserva);
	
	Reserva modificarReserva(int idEvento, int idUsuario, int cantidad);
	
}


