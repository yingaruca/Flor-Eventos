package eventosweb.modelo.dao;

import java.util.List;

import eventosweb.modelo.entities.Usuario;

public interface UsuarioDao {
	//alta
	Usuario insertarUno (Usuario usuario);
	
	
	//buscar por idPerfil y email
	List<Usuario> buscarAdmin(String email, String password, int idPerfil);
	
	List<Usuario> buscarPorEmailYPassword(String email, String password);
	
	//Ver datos
	Usuario buscarUno(Integer idUsuario);
	
	//update usuario
	Usuario updateUsuario(Usuario usuario);


	List<Usuario> buscarPorEmail(String email);
	List<Usuario> buscarTodos();
	

	
	

}
