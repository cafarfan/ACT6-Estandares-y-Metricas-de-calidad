package co.gestionproyectos.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import co.gestionproyectos.entity.Equipo;
import co.gestionproyectos.entity.Proyecto;
import java.util.List;


public interface JpaEquipo extends JpaRepository<Equipo, Integer>{
	
	List<Equipo> findByProyecto(Proyecto proyecto);
	List<Equipo> findByUsuarioId(int usuarioId);

}
