package co.gestionproyectos.repository;

import java.util.List;
import java.util.Optional;

import co.gestionproyectos.entity.Proyecto;

public interface ProyectoRepositoryI {
	
	Proyecto insertProyecto(Proyecto proyecto);
    Proyecto updateProyecto(Proyecto proyecto);
    int deleteProyecto(int id);
    Optional<Proyecto> findIdProyecto(int id);
    List<Proyecto> listProyectos();
    List<Proyecto> findByNombre(String nombre);
    List<Proyecto> findByResponsableId(Integer responsableId);

}
