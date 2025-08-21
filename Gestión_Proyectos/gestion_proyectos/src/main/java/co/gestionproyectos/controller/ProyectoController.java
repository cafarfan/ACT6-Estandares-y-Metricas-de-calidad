package co.gestionproyectos.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.gestionproyectos.entity.Proyecto;
import co.gestionproyectos.services.ProyectoServiceI;

@RestController
@RequestMapping(value = "proyect/proyectos")
public class ProyectoController {

	@Autowired
	ProyectoServiceI proyectoService;

	@GetMapping(value = "proyectos")
	public List<Proyecto> listarProyectos() {
		return proyectoService.listProyectos();
	}

	@GetMapping(value = "proyectos-id")
	public ResponseEntity<Proyecto> getProyectoById(@RequestParam("id") int id) {
        return proyectoService.findIdProyecto(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
	
    @GetMapping(value = "proyecto-nom")
    public List<Proyecto> getProyectosByNombre(@RequestParam("nombre") String nombre) {
        return proyectoService.findByNombre(nombre);
    }

    @GetMapping(value ="proyecto-res")
    public List<Proyecto> getProyectosByResponsable(@RequestParam("responsableId") int responsableId) {
        return proyectoService.findByResponsableId(responsableId);
    }

    @PostMapping
    public ResponseEntity<Proyecto> crearProyecto(@RequestBody Proyecto proyecto) {
        Proyecto nuevo = proyectoService.insertProyecto(proyecto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping
    public Proyecto updateProyecto(@RequestBody Proyecto proyecto) {
        return proyectoService.updateProyecto(proyecto);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteProyecto(@RequestParam("id") int id) {
        boolean deleted = proyectoService.deleteProyecto(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
