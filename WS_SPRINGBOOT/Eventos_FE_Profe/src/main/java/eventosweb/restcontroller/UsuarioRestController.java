package eventosweb.restcontroller;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import eventosweb.modelo.dao.PerfilDao;
import eventosweb.modelo.dao.UsuarioDao;
import eventosweb.modelo.dto.UsuarioDto;
import eventosweb.modelo.entities.Evento;
import eventosweb.modelo.entities.Usuario;
import jakarta.servlet.http.HttpSession;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/usuario")
public class UsuarioRestController {
	
	@Autowired
	private UsuarioDao udao;
	@Autowired
	private PerfilDao pdao;
	
	
	
	//registro
	@PostMapping("/alta")
	public Usuario alta(@RequestBody Usuario usuario) {
		
		usuario.setPerfil(pdao.buscarUno(2));
		usuario.setEnabled(1);
		usuario.setFechaRegistro(LocalDate.now());
		
		return udao.insertarUno(usuario);
		
	}
	
	//admin
	@GetMapping("/loginAdmin/{email}/{password}")
	public int admin(@PathVariable("email") String email,@PathVariable("password") String password){
		
		int idPerfilAdmin = 1;
		List<Usuario> usuario = udao.buscarAdmin(email,password,idPerfilAdmin);
		
		if(usuario == null || usuario.isEmpty()) {
			return 0;
		}
		return usuario.get(0).getIdUsuario();
	}
	
	
	//inicio

		@GetMapping("/email/{email}/password/{password}")

		public int login(@PathVariable("email") String email, @PathVariable("password") String password){

		    List<Usuario> usuarios = udao.buscarPorEmail(email);

		    if (usuarios == null || usuarios.isEmpty()) {

		        System.out.println("No se encontró usuario con email: " + email);

		        return 0;

		    }

		    Usuario usuario = usuarios.get(0);

		    System.out.println("Usuario encontrado: " + usuario.getEmail() + ", pass BD: '" + usuario.getPassword() + "'");

		    if (usuario.getPassword().equals(password)) {

		        System.out.println("Contraseña correcta");

		        return usuario.getIdUsuario();

		    } else {

		        System.out.println("Contraseña incorrecta");

		        return 0;

		    }

		}
		
		
		//buscar por id

		@GetMapping("/{id}")

		public Usuario buscarPorId(@PathVariable("id") Integer id) {
		    return udao.buscarUno(id);

		}
		
	
	//Ver datos
	@GetMapping("/uno/{idUsuario}")
	public Usuario uno(@PathVariable("idUsuario") Integer idUsuario){
		return udao.buscarUno(idUsuario);
	}
	
	
	//update
	@PutMapping("/update")
	public int update(@RequestBody Usuario usuario) {
		
		usuario.setPerfil(pdao.buscarUno(2));
		usuario.setEnabled(1);
		usuario.setFechaRegistro(LocalDate.now());
		
		if(udao.updateUsuario(usuario) != null) {
			return 1;
		}else {
			return 0;
		}
		
	}

}
