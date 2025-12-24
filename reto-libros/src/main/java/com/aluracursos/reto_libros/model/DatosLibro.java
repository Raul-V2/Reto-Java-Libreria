package com.aluracursos.reto_libros.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibro(
        @JsonAlias("title") String titulo,
        @JsonAlias("authors") List<DatosAutor> autor, // lista de objetos autor
        @JsonAlias("languages") List<String> idiomas, // lista de Strings
        @JsonAlias("download_count") Integer numeroDescargas
) {
}
