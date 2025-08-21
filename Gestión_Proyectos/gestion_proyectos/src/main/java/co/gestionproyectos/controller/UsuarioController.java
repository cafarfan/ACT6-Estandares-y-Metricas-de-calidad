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

import co.gestionproyectos.entity.Usuario;
import co.gestionproyectos.services.UsuarioServiceI;

@RestController
@RequestMapping(value = "user/usuario")
public class UsuarioController {

	@Autowired
	UsuarioServiceI usuarioService;

    @GetMapping(value = "usuario")
    public List<Usuario> getAllUsuarios() {
        return usuarioService.listUsuarios();
    }

    @GetMapping(value = "usuario-id")
    public ResponseEntity<Usuario> getUsuarioById(@RequestParam("id") int id) {
        return usuarioService.findIdUsuario(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(value = "usuario-nom")
    public ResponseEntity<Usuario> getUsuariosByNombre(@RequestParam("nombre") String nombre) {
        return usuarioService.findByNombre(nombre)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping(value = "usuario-email")
    public ResponseEntity<Usuario> getUsuarioByEmail(@RequestParam("email") String email) {
        return usuarioService.finByEmail(email)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Usuario createUsuario(@RequestBody Usuario usuario) {
        return usuarioService.insertUsuario(usuario);
    }

    @PutMapping
    public Usuario updateUsuario(@RequestBody Usuario usuario) {
        return usuarioService.updateUsuario(usuario);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUsuario(@RequestParam("id") int id) {
        boolean deleted = usuarioService.deleteUsuario(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
