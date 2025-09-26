package eventosweb.modelo.dao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import eventosweb.modelo.entities.Usuario;
import eventosweb.modelo.repository.ReservaRepository;
import eventosweb.modelo.repository.UsuarioRepository;

@Repository
public class UsuarioDaoImplDataJpa implements UsuarioDao {

    private final ReservaRepository reservaRepository;
	
	@Autowired
	private UsuarioRepository urepo;

    UsuarioDaoImplDataJpa(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }
	
	@Override
	public Usuario insertarUno(Usuario usuario) {
		int filas = 0;
		try {
			filas = 1;
			return urepo.save(usuario);
			
		}catch(Exception e) {
			e.printStackTrace();
			filas = -1;
			return null;
		}
	}

	@Override
	public List<Usuario> buscarAdmin(String email, String password, int idPerfil) {
		
		return urepo.findByEmailAndPasswordAndPerfil_IdPerfil(email,password,idPerfil);
	
	}
	


	@Override
	public List<Usuario> buscarPorEmailYPassword(String email, String password) {
		
	    return urepo.findByEmailAndPassword(email, password);
	    
	}

	@Override
	public Usuario buscarUno(Integer idUsuario) {
		
		return urepo.findById(idUsuario).orElse(null);
	}

	@Override
	public Usuario updateUsuario(Usuario usuario) {
		
		return urepo.save(usuario);}


	public List<Usuario> buscarPorEmail(String email) {

	    return urepo.findByEmail(email);

	}

	@Override

	public List<Usuario> buscarTodos() {

		List<Usuario> usuarios = urepo.findAll();

	    usuarios.forEach(u -> System.out.println(u.getEmail()));

	    return usuarios;

	}
		
		

}
