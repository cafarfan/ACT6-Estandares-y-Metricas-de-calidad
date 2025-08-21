package co.gestionproyectos.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.gestionproyectos.entity.Equipo;
import co.gestionproyectos.services.EquipoServiceI;

@RestController
@RequestMapping(value = "equip/equipos")
public class EquipoController {

	@Autowired
	EquipoServiceI equipoService;

	@GetMapping(value = "equipos")
	public List<Equipo> getAllEquipos() {
		return equipoService.listEquipos();
	}

	@GetMapping(value = "equipos-id")
    public ResponseEntity<Equipo> getEquipoById(@RequestParam("id") int id) {
        return equipoService.findIdEquipo(id)
                .map(ResponseEntity::ok)                     
                .orElseGet(() -> ResponseEntity.notFound().build()); 
    }

	@GetMapping(value = "equipos-us")
	public List<Equipo> getEquiposByUsuario(@RequestParam("usuarioId") int usuarioId) {
		return equipoService.findByUsuario(usuarioId);
	}

	@PostMapping
	public Equipo createEquipo(@RequestBody Equipo equipo) {
		return equipoService.insertEquipo(equipo);
	}

	@PutMapping
	public Equipo updateEquipo(@RequestBody Equipo equipo) {
		return equipoService.updateEquipo(equipo);
	}

	@DeleteMapping
	public ResponseEntity<Void> deleteEquipo(@RequestParam("id") int id) {
		boolean deleted = equipoService.deleteEquipo(id);
		return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
	}
}
