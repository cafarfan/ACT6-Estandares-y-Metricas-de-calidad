package co.gestionproyectos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gestionproyectos.entity.Proyecto;
import co.gestionproyectos.repository.ProyectoRepositoryI;

@Service
public class ProyectoService implements ProyectoServiceI {

	@Autowired
	ProyectoRepositoryI dao;

	@Override
	public Proyecto insertProyecto(Proyecto proyecto) {

		return dao.insertProyecto(proyecto);
	}

	 @Override
	    public Optional<Proyecto> findIdProyecto(int id) {
	        return dao.findIdProyecto(id);
	    }

	@Override
	public boolean deleteProyecto(int id) {
		Optional<Proyecto> proyecto = dao.findIdProyecto(id);
		if (proyecto == null) {
			return false;
		}
		return dao.deleteProyecto(id) > 0;
	}

	@Override
	public List<Proyecto> listProyectos() {

		return dao.listProyectos();
	}

	@Override
	public List<Proyecto> findByNombre(String nombre) {

		return dao.findByNombre(nombre);
	}

	@Override
	public List<Proyecto> findByResponsableId(Integer responsableId) {

		return dao.findByResponsableId(responsableId);
	}

	@Override
	public Proyecto updateProyecto(Proyecto proyecto) {
	    return dao.updateProyecto(proyecto);
	}

	
}
