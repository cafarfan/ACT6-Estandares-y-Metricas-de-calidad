package co.gestionproyectos.repository;

import java.util.List;

import co.gestionproyectos.entity.Usuario;

public interface UsuarioRepositoryI {

	Usuario insertUsuario (Usuario usuario);
	Usuario updateUsuario (Usuario usuario);
	int deleteUsuario (Usuario usuario);
	Usuario findIdUsuario (int id);
	List<Usuario> listUsuarios();
	Usuario findIdEmail (String email);
	Usuario findIdNombre (String nombre);
	Usuario findByUsuario (String usuario);
}
