package co.gestionproyectos.services;

import java.util.List;
import java.util.Optional;

import co.gestionproyectos.entity.Proyecto;

public interface ProyectoServiceI {

	Proyecto insertProyecto(Proyecto proyecto);

	Proyecto updateProyecto(Proyecto proyecto);

	boolean deleteProyecto(int id);

	Optional<Proyecto> findIdProyecto(int id);

	List<Proyecto> listProyectos();

	List<Proyecto> findByNombre(String nombre);

	List<Proyecto> findByResponsableId(Integer responsableId);


}
