package com.aluracursos.reto_libros;

import com.aluracursos.reto_libros.principal.Principal;
import com.aluracursos.reto_libros.repository.AutorRepository;
import com.aluracursos.reto_libros.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RetoLibrosApplication implements CommandLineRunner {
    @Autowired // Spring busca el repositorio y lo inyecta automáticamente
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    public static void main(String[] args) {
        SpringApplication.run(RetoLibrosApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Pasamos el repositorio al constructor de Principal
        Principal principal = new Principal(libroRepository, autorRepository);
        principal.muestraElMenu();
    }
}
