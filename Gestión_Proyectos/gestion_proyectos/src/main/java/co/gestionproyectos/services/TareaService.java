package co.gestionproyectos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gestionproyectos.entity.Tarea;
import co.gestionproyectos.repository.TareaRepositoryI;

@Service
public class TareaService implements TareaServiceI {
	
	@Autowired
	TareaRepositoryI dao;

	@Override
	public Tarea insertTarea(Tarea tarea) {
		
		return dao.insertTarea(tarea);
	}

	@Override
	public Tarea updateTarea(Tarea tarea) {
		Tarea existente = dao.findIdTarea(tarea.getId());
		if (existente == null) {
			throw new RuntimeException("La tarea con ID" + tarea.getId() + "no existe.");
		}
		return dao.updateTarea(tarea);
	}

	@Override
	public boolean deleteTarea(int id) {
		Tarea tarea = dao.findIdTarea(id);
		if(tarea == null) {
			return false;
		}
		return dao.deleteTarea(id) > 0;
	}

	@Override
	public Optional<Tarea> findIdTarea(int id) {
		
		return Optional.ofNullable(dao.findIdTarea(id));
	}

	@Override
	public List<Tarea> listTareas() {
		
		return dao.listTareas();
	}

	@Override
	public Optional<Tarea> buscarPorEstado(String estado) {
		
		return Optional.ofNullable(dao.buscarPorEstado(estado));
	}
	
	

}
