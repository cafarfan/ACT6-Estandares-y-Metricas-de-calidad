package co.gestionproyectos.repository;

import java.util.List;

import co.gestionproyectos.entity.Tarea;

public interface TareaRepositoryI {
	
	Tarea insertTarea(Tarea tarea);
    Tarea updateTarea(Tarea tarea);
    int deleteTarea(int id);
    Tarea findIdTarea(int id);
    List<Tarea> listTareas();
    Tarea buscarPorEstado(String estado);

}
