package eventosweb.restcontroller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import eventosweb.modelo.dao.ReservaDao;
import eventosweb.modelo.dto.ReservaDto;

import eventosweb.modelo.entities.Reserva;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/reserva")
public class ReservaRestController {

   
	@Autowired
	private ReservaDao rdao;

	
   
	//forma 1
    
  //Ver Reserva en pagina de admin de Evento
	@GetMapping("/evento/{idEvento}")
	public List<Reserva> uno(@PathVariable("idEvento") Integer idEvento){
		
		return rdao.buscarReserva(idEvento);
	}
	

	
	//forma 2
	
	//Ver Reserva en pagina de admin de Evento
	@GetMapping("idEvento/{idEvento}")
	public List<ReservaDto> evento(@PathVariable("idEvento") int idEvento){
		
		return ReservaDto.converList(rdao.buscarPorEvento(idEvento));
	}
	
	
	//Ver Reserva en pagina de usuario (Usuario)
	@GetMapping("idUsuario/{idUsuario}")
	public List<ReservaDto> usuario(@PathVariable("idUsuario") int idUsuario){
		
		return ReservaDto.converList(rdao.buscarPorUsuario(idUsuario));
	}
	
	
	//ver reserva en pagina de cliente
	@GetMapping("email/{email}")
	public List<Reserva> email(@PathVariable("email") String email){
		return rdao.buscarPorEmail(email);
	}
	
	
	// modificar
	@PostMapping("/crear")
	public int reservarEvento(@RequestBody ReservaDto request) {
		  Reserva nueva = rdao.crearReserva(request.getIdEvento(), request.getIdUsuario());
		    if(nueva != null) {
		    	return 1;
		    }else {
		    	return 0;
		    }
		   
		}
	
	//eliminar reserva
	@DeleteMapping("/eliminar/{idReserva}")
	public int eliminar (@PathVariable("idReserva") Integer idReserva) {
		int resultado = rdao.eliminarReserva(idReserva);
		if(resultado == 1) {
			return 1;
		}else {
			return -1;
		}
	}
	
	//modificar 
	@PutMapping("/update")
	public int  update(@RequestBody Reserva reserva) {
		int fila = 0;
		if(rdao.updateReserva(reserva) != null) {
			fila = 1;
		}else {
			fila = 0;
		}
		
		return fila;
	}
	//reservar en pagina evento y se puede modificar cantidad
	@PostMapping("/modificar")
	public Reserva modificar(@RequestBody ReservaDto request) {
		   Reserva nueva = rdao.modificarReserva(
		        request.getIdEvento(),
		        request.getIdUsuario(),
		        request.getCantidad()
		    );
	return nueva;
	}	
		

}


