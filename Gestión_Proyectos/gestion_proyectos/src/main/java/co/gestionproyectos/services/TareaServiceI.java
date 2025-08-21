package co.gestionproyectos.services;

import java.util.List;
import java.util.Optional;

import co.gestionproyectos.entity.Tarea;

public interface TareaServiceI {
	
	Tarea insertTarea(Tarea tarea);
    Tarea updateTarea(Tarea tarea);
    boolean deleteTarea(int id);
    Optional<Tarea> findIdTarea(int id);
    List<Tarea> listTareas();
    Optional<Tarea> buscarPorEstado(String estado);

}
