package co.gestionproyectos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"co.gestionproyectos.jpa"})
@EntityScan(basePackages = {"co.gestionproyectos.entity"})
@ComponentScan(basePackages = {"co.gestionproyectos.controller","co.gestionproyectos.repository","co.gestionproyectos.services"})
public class GestionProyectosApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionProyectosApplication.class, args);
	}

}
