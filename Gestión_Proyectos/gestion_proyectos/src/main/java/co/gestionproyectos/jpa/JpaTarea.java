package co.gestionproyectos.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import co.gestionproyectos.entity.Proyecto;
import co.gestionproyectos.entity.Tarea;

public interface JpaTarea extends JpaRepository<Tarea, Integer> {
	
	Tarea findByProyecto (Proyecto proyecto);
	Tarea findByEstado (String estado);

}
