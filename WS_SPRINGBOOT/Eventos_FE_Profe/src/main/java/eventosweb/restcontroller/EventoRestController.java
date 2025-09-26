package eventosweb.restcontroller;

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

import eventosweb.modelo.dao.EventoDao;
import eventosweb.modelo.entities.Evento;
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/evento")
public class EventoRestController {
	@Autowired
	private EventoDao edao;
	
	@GetMapping("/todos")
	public List<Evento> todos(){
		return edao.todos();
	}
	
	@GetMapping("/nombre/{cadena}")
	public List<Evento> subcadena(@PathVariable String cadena){
		return edao.porNombreContain(cadena);
	}
	
	@GetMapping("/uno/{idEvento}")
	public Evento uno(@PathVariable("idEvento") Integer idEvento){
		return edao.buscarUno(idEvento);
	}
	
	@PostMapping("/alta")
	public Evento alta(@RequestBody Evento evento){
		return edao.insertOne(evento);
	}
	
	@DeleteMapping("/eliminar/{idEvento}")
	public int elimina(@PathVariable("idEvento") Integer idEvento){
	    
	    int resultado = edao.eliminarEvento(idEvento);
	    
	    if (resultado == 1) {
	    	
	        return 1;  
	    } 
	    else if (resultado == 0) {
	        return -1;
	    } 
	    else {
	        return 0; 
	    }
	}

	
	@PutMapping("/update")
	public Evento update(@RequestBody Evento evento){
		return edao.updateEvento(evento);
	}
	
	@GetMapping("/destacados")
    public List<Evento> getEventosDestacadosActivos() {
        return edao.buscarDestacadosActivos();
    }
}
