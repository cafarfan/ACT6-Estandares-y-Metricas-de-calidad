package co.gestionproyectos.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.gestionproyectos.entity.Usuario;
import co.gestionproyectos.jpa.JpaUsuario;

@Repository
public class UsuarioRepository implements UsuarioRepositoryI {

	@Autowired
	JpaUsuario jpaUsuario;

	@Override
	public Usuario insertUsuario(Usuario usuario) {

		return jpaUsuario.save(usuario);
	}

	@Override
	public Usuario updateUsuario(Usuario usuario) {

		return jpaUsuario.save(usuario);
	}

	@Override
	public int deleteUsuario(Usuario usuario) {
		if (!jpaUsuario.save(usuario).equals(null))
			return 1;
		return 0;
	}

	@Override
	public Usuario findIdUsuario(int id) {

		return jpaUsuario.findById(id).orElse(null);
	}

	@Override
	public List<Usuario> listUsuarios() {

		return jpaUsuario.findAll();
	}

	@Override
	public Usuario findIdEmail(String email) {

		return jpaUsuario.findByEmail(email);
	}

	@Override
	public Usuario findIdNombre(String nombre) {

		return jpaUsuario.findByNombre(nombre);
	}

	@Override
	public Usuario findByUsuario(String usuario) {
		
		return jpaUsuario.findByUsuario(usuario);
	}

}
