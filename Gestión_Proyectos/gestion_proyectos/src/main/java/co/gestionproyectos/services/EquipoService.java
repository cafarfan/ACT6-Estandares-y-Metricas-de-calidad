package co.gestionproyectos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gestionproyectos.entity.Equipo;
import co.gestionproyectos.repository.EquipoRepositoryI;

@Service
public class EquipoService implements EquipoServiceI {

	@Autowired
	EquipoRepositoryI dao;

	@Override
	public Equipo insertEquipo(Equipo equipo) {

		return dao.insertEquipo(equipo);
	}

	@Override
	public Equipo updateEquipo(Equipo equipo) {
		return dao.findIdEquipo(equipo.getId()).map(e -> dao.updateEquipo(equipo))
				.orElseThrow(() -> new RuntimeException("El equipo con ID " + equipo.getId() + " no existe."));
	}

	@Override
	public boolean deleteEquipo(int id) {
		return dao.findIdEquipo(id).map(e -> dao.deleteEquipo(e) > 0).orElse(false);
	}

	@Override
	public List<Equipo> listEquipos() {

		return dao.listEquipos();
	}

	@Override
	public List<Equipo> findByUsuario(int usuarioId) {

		return dao.findByUsuario(usuarioId);
	}

	@Override
	public Optional<Equipo> findIdEquipo(int id) {
		return dao.findIdEquipo(id);
	}

}
