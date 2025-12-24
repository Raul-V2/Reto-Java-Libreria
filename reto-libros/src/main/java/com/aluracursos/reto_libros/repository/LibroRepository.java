package com.aluracursos.reto_libros.repository;

import com.aluracursos.reto_libros.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByIdioma(String idioma);

    List<Libro> findTop10ByOrderByNumeroDeDescargasDesc();

    Optional<Libro> findByTituloIgnoreCase(String titulo);
}
