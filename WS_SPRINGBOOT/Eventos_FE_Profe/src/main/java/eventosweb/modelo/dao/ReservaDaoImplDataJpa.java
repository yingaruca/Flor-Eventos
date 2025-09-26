package eventosweb.modelo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import eventosweb.modelo.dto.ReservaDto;
import eventosweb.modelo.entities.Evento;
import eventosweb.modelo.entities.Reserva;
import eventosweb.modelo.entities.Usuario;
import eventosweb.modelo.repository.EventoRepository;
import eventosweb.modelo.repository.ReservaRepository;
import eventosweb.modelo.repository.UsuarioRepository;

@Repository
public class ReservaDaoImplDataJpa implements ReservaDao{

	 @Autowired
	    private ReservaRepository rrepo;

	    @Autowired
	    private EventoRepository erepo;

	    @Autowired
	    private UsuarioRepository urepo;
//forma 1
	@Override
	public List<Reserva> buscarReserva(Integer idEvento) {
		return rrepo.findByEventoIdEvento(idEvento);
	}

	
	
	//forma 2
	@Override
	public List<Reserva> buscarPorEvento(int idEvento) {
		// TODO Auto-generated method stub
		return rrepo.findByEventoIdEvento(idEvento);
	}

	@Override
	public List<Reserva> buscarPorUsuario(int idUsuario) {
		// TODO Auto-generated method stub
		return rrepo.findByUsuario_IdUsuario(idUsuario);
	}

	@Override
	public List<Reserva> buscarPorEmail(String email) {
		// TODO Auto-generated method stub
		return rrepo.findByUsuario_Email(email);
	}

	@Override
	public Reserva buscarUno(int idReserva) {
		// TODO Auto-generated method stub
		return null;
	}


//insertar reserva
	@Override
	public Reserva crearReserva(int idEvento, int idUsuario) {
		
        Evento evento = erepo.getReferenceById(idEvento);
        Usuario usuario = urepo.getReferenceById(idUsuario);

        Reserva reserva = new Reserva();
        reserva.setEvento(evento);
        reserva.setUsuario(usuario);
        reserva.setCantidad(1);
        reserva.setPrecioVenta(evento.getPrecio());
        reserva.setObservaciones("Reserva realizada correctamente");

        return rrepo.save(reserva);
    }



	@Override
	public int eliminarReserva(Integer idReserva) {
		int filas = 0;
		if (rrepo.existsById(idReserva)) {
			try {
				rrepo.deleteById(idReserva);
				filas = 1;
			} catch (Exception e) {
				System.out.println(e.getMessage());
				filas = -1;
			}
		}
		else 
			filas = 0;
		
		return filas;
	}



	@Override
	public Reserva updateReserva(Reserva reserva) {
		
			
		    Reserva existente = rrepo.findById(reserva.getIdReserva()).orElse(null);

		    if (existente != null) {
		        
		        existente.setCantidad(reserva.getCantidad());

		        return rrepo.save(existente); 
		    } else {
		        return null;
		    }
		
	}



	@Override
	public Reserva modificarReserva(int idEvento, int idUsuario, int cantidad) {
        Evento evento = erepo.getReferenceById(idEvento);
        Usuario usuario = urepo.getReferenceById(idUsuario);
        Reserva reserva = new Reserva();
       
        reserva.setEvento(evento);
        reserva.setUsuario(usuario);
		reserva.setCantidad(cantidad);
        reserva.setPrecioVenta(evento.getPrecio() * cantidad);
        reserva.setObservaciones("Reserva realizada correctamente");
        return rrepo.save(reserva);
	}
	
	
}


