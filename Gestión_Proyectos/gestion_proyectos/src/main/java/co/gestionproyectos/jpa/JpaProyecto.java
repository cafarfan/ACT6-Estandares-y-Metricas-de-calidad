package co.gestionproyectos.jpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import co.gestionproyectos.entity.Proyecto;

public interface JpaProyecto extends JpaRepository<Proyecto, Integer> {

	
	List<Proyecto> findByNombreProyecto(String nombre);

	List<Proyecto> findByResponsableProyecto(Integer responsableProyecto);
}
