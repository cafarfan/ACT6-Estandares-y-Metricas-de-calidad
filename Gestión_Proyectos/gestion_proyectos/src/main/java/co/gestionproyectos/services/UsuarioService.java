package co.gestionproyectos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gestionproyectos.entity.Usuario;
import co.gestionproyectos.repository.UsuarioRepositoryI;

@Service
public class UsuarioService implements UsuarioServiceI {

	@Autowired
	UsuarioRepositoryI dao;

	@Override
	public Usuario insertUsuario(Usuario usuario) {

		if (dao.findIdEmail(usuario.getEmail()) != null) {
			throw new RuntimeException("El email ya está registrado: " + usuario.getEmail());
		}
		if (dao.findIdUsuario(usuario.getId()) != null) {
			throw new RuntimeException("El nombre de usuario ya está registrado: " + usuario.getUsuario());
		}
		return dao.insertUsuario(usuario);
	}

	@Override
	public Usuario updateUsuario(Usuario usuario) {

		Usuario existente = dao.findIdUsuario(usuario.getId());
		if (existente == null) {
			throw new RuntimeException("El usuario con ID " + usuario.getId() + " no existe");
		}

		Usuario emailCheck = dao.findIdEmail(usuario.getEmail());
		if (emailCheck !=null && emailCheck.getId() != usuario.getId()) {
			throw new RuntimeException("El email ya está en uso: " + usuario.getEmail());
		}

		return dao.updateUsuario(usuario);
		
	}

	@Override
	public boolean deleteUsuario(int id) {
		Usuario usuario = dao.findIdUsuario(id);
		if (usuario == null) {
			return false;
		}
		return dao.deleteUsuario(usuario) > 0;
	}

	@Override
	public Optional<Usuario> findIdUsuario(int id) {
		
		return Optional.ofNullable(dao.findIdUsuario(id));
	}

	@Override
	public List<Usuario> listUsuarios() {
		
		return dao.listUsuarios();
	}

	@Override
	public Optional<Usuario> finByEmail(String email) {
		
		return Optional.ofNullable(dao.findIdEmail(email));
	}

	@Override
	public Optional<Usuario> findByNombre(String nombre) {
		
		return Optional.ofNullable(dao.findIdNombre(nombre));
	}

	@Override
	public Optional<Usuario> findByUsuario(String usuario) {
		
		return Optional.ofNullable(dao.findByUsuario(usuario));
	}
}
