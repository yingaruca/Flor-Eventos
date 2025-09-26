package eventosweb.modelo.dto;

import java.util.List;
import java.util.Objects;

import eventosweb.modelo.entities.Usuario;

public class UsuarioDto {
	private int idUsuario;
	private String email;
	private String nombre;
	private String apellidos;
	private int idPerfil;
	private String nombrePerfil;
	
	
	public UsuarioDto() {
		// TODO Auto-generated constructor stub
	}


	public UsuarioDto(int idUsuario, String email, String nombre, String apellidos, int idPerfil, String nombrePerfil) {
		super();
		this.idUsuario = idUsuario;
		this.email = email;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.idPerfil = idPerfil;
		this.nombrePerfil = nombrePerfil;
	}


	public int getIdUsuario() {
		return idUsuario;
	}


	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellidos() {
		return apellidos;
	}


	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}


	public int getIdPerfil() {
		return idPerfil;
	}


	public void setIdPerfil(int idPerfil) {
		this.idPerfil = idPerfil;
	}


	public String getNombrePerfil() {
		return nombrePerfil;
	}


	public void setNombrePerfil(String nombrePerfil) {
		this.nombrePerfil = nombrePerfil;
	}


	@Override
	public int hashCode() {
		return Objects.hash(idUsuario);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UsuarioDto other = (UsuarioDto) obj;
		return idUsuario == other.idUsuario;
	}


	@Override
	public String toString() {
		return "UsuarioDto [idUsuario=" + idUsuario + ", email=" + email + ", nombre=" + nombre + ", apellidos="
				+ apellidos + ", idPerfil=" + idPerfil + ", nombrePerfil=" + nombrePerfil + "]";
	}
	
	public static UsuarioDto convert(Usuario usuario) {
		
		UsuarioDto udto = new UsuarioDto();
		udto.setApellidos(usuario.getApellidos());
		udto.setEmail(usuario.getEmail());
		udto.setIdPerfil(usuario.getPerfil().getIdPerfil());
		udto.setIdUsuario(usuario.getIdUsuario());
		udto.setNombre(usuario.getNombre());
		udto.setNombrePerfil(usuario.getPerfil().getNombre());
	
		return udto;
	}
	
	public static List<UsuarioDto> converList(List<Usuario> usuario){
		return usuario.stream()
				.map(ele -> UsuarioDto.convert(ele))
				.toList();
	}


}