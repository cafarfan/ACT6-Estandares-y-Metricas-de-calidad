package co.gestionproyectos.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.gestionproyectos.entity.Tarea;
import co.gestionproyectos.jpa.JpaTarea;

@Repository
public class TareaRepository implements TareaRepositoryI{
	
	@Autowired
	JpaTarea jpaTarea;

	@Override
	public Tarea insertTarea(Tarea tarea) {
		
		return jpaTarea.save(tarea);
	}

	@Override
	public Tarea updateTarea(Tarea tarea) {
		
		return jpaTarea.save(tarea);
	}

	@Override
	public int deleteTarea(int id) {
		jpaTarea.deleteById(id);
		return id;
	}

	@Override
	public Tarea findIdTarea(int id) {
		
		return jpaTarea.findById(id).orElse(null);
	}

	@Override
	public List<Tarea> listTareas() {
		
		return jpaTarea.findAll();
	}

	@Override
	public Tarea buscarPorEstado(String estado) {
		
		return jpaTarea.findByEstado(estado);
	}

}
