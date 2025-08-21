package co.gestionproyectos.services;

import java.util.List;
import java.util.Optional;

import co.gestionproyectos.entity.Usuario;

public interface UsuarioServiceI {

	Usuario insertUsuario (Usuario usuario);
	Usuario updateUsuario (Usuario usuario);
	boolean deleteUsuario (int id);
	Optional<Usuario> findIdUsuario (int id);
	List<Usuario> listUsuarios();
	Optional<Usuario> finByEmail (String email);
	Optional<Usuario> findByNombre (String nombre);
	Optional<Usuario> findByUsuario (String usuario);
	
}
