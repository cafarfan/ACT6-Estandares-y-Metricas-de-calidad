package co.gestionproyectos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.gestionproyectos.entity.Equipo;
import co.gestionproyectos.jpa.JpaEquipo;

@Repository
public class EquipoRepository implements EquipoRepositoryI {

	@Autowired
	JpaEquipo jpaEquipo;

	@Override
	public Equipo insertEquipo(Equipo equipo) {

		return jpaEquipo.save(equipo);
	}

	@Override
	public Equipo updateEquipo(Equipo equipo) {

		return jpaEquipo.save(equipo);
	}

	@Override
	public int deleteEquipo(Equipo equipo) {
		try {
			jpaEquipo.delete(equipo);
			return 1;
		} catch (Exception e) {
			return 0;
		}
	}

	@Override
	public Optional<Equipo> findIdEquipo(int id) {

		return jpaEquipo.findById(id);
	}

	@Override
	public List<Equipo> listEquipos() {

		return jpaEquipo.findAll();
	}

	@Override
	public List<Equipo> findByUsuario(int usuarioId) {

		return jpaEquipo.findByUsuarioId(usuarioId);
	}

}
