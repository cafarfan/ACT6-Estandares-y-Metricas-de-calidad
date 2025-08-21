package co.gestionproyectos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.gestionproyectos.entity.Proyecto;
import co.gestionproyectos.jpa.JpaProyecto;

@Repository
public class ProyectoRepository implements ProyectoRepositoryI {

	@Autowired
	JpaProyecto jpaProyecto;

	@Override
	public Proyecto insertProyecto(Proyecto proyecto) {

		return jpaProyecto.save(proyecto);
	}

	@Override
	public Proyecto updateProyecto(Proyecto proyecto) {

		return jpaProyecto.save(proyecto);
	}

	@Override
	public int deleteProyecto(int id) {
	    if (jpaProyecto.existsById(id)) {
	        jpaProyecto.deleteById(id);
	        return 1;
	    }
	    return 0;
	}

	@Override
	public Optional<Proyecto> findIdProyecto(int id) {

		return jpaProyecto.findById(id);
	}

	@Override
	public List<Proyecto> listProyectos() {

		return jpaProyecto.findAll();
	}

	@Override
	public List<Proyecto> findByNombre(String nombre) {

		return jpaProyecto.findByNombreProyecto(nombre);
	}

	@Override
	public List<Proyecto> findByResponsableId(Integer responsableId) {

		return jpaProyecto.findByResponsableProyecto(responsableId);
	}

}
