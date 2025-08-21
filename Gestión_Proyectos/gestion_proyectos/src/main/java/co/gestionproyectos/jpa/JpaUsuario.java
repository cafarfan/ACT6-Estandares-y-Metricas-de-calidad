package co.gestionproyectos.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import co.gestionproyectos.entity.Usuario;

public interface JpaUsuario extends JpaRepository<Usuario, Integer>{
	
	Usuario findByEmail (String email);
	Usuario findByNombre (String nombre);
	Usuario findByUsuario (String usuario);
	
	

}
