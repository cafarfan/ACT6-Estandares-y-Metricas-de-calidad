package co.gestionproyectos.repository;

import java.util.List;
import java.util.Optional;

import co.gestionproyectos.entity.Equipo;

public interface EquipoRepositoryI {

	Equipo insertEquipo(Equipo equipo);
    Equipo updateEquipo(Equipo equipo);
    int deleteEquipo(Equipo equipo);
    Optional<Equipo> findIdEquipo(int id);
    List<Equipo> listEquipos();
    List<Equipo> findByUsuario(int usuarioId);
	
}
