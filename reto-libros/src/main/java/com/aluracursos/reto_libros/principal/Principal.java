package com.aluracursos.reto_libros.principal;

import com.aluracursos.reto_libros.model.*;
import com.aluracursos.reto_libros.repository.AutorRepository;
import com.aluracursos.reto_libros.repository.LibroRepository;
import com.aluracursos.reto_libros.service.ConsumoApi;
import com.aluracursos.reto_libros.service.ConvierteDatos;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoApi consumoApi = new ConsumoApi();
    private final String URL_BASE = "https://gutendex.com/books/?search=";
    private ConvierteDatos conversor = new ConvierteDatos();

    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion !=0) {
            var menu = """
                    -------------------------------------------
                                    RETO LIBRERIA
                    -------------------------------------------
                    Elije la opcion:
                    1 - Buscar libro por Título
                    2 - Listar libros registrados
                    3 - Listar Autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    6 - Top 10 libros mas descargados
                    7 - Buscar Autor por nombre
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();
            switch (opcion){
                case 0:
                    System.out.println("Gracias por consultar. Cerrando la aplicación...");
                    break;
                case 1:
                    buscarLibros();
                    break;
                case 2:
                    mostrarLibros();
                    break;
                case 3:
                    mostrarAutores();
                    break;
                case 4:
                    buscarAutoresPorAnio();
                    break;
                case 5:
                    buscarLibrosPorIdioma();
                    break;
                case 6:
                    top10Libros();
                    break;
                case 7:
                    buscarAutorPorNombre();
                    break;
                default:
                    System.out.println("Opción inválida");

            }
        }
    }

    private void buscarAutorPorNombre() {
        System.out.println("""
                        -------------------------------------------
                                 BUSCAR AUTOR POR NOMBRE
                        -------------------------------------------
                        Ingrese el nombre del autor que desea buscar:
                        """);
        var nombreAutor = teclado.nextLine();
        List<Autor> autores = autorRepository.buscarAutoresPorNombre(nombreAutor);

        if (autores.isEmpty()) {
            System.out.println("No se encontró ningún autor con ese nombre.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    private void top10Libros() {
        System.out.println("""
                        -------------------------------------------
                                 TOP 10 LIBROS MÁS DESCARGADOS
                        -------------------------------------------
                        """);
        List<Libro> topLibros = libroRepository.findTop10ByOrderByNumeroDeDescargasDesc();
        topLibros.forEach(System.out::println);
    }


    private void buscarLibrosPorIdioma() {
        System.out.println("""
                            -------------------------------------------
                                     LISTA DE LIBRO POR IDIOMA
                            -------------------------------------------
                            Ingrese el idioma que esta buscando:
                            es - español
                            en - inglés
                            fr - frances
                            pt - portugués
                            """);
        var idioma = teclado.nextLine().toLowerCase();

        List<Libro> librosPorIdioma = libroRepository.findByIdioma(idioma);

        if (librosPorIdioma.isEmpty()) {
            System.out.println("No hay libros registrados en ese idioma.");
        } else {
            librosPorIdioma.forEach(System.out::println);
        }
    }

    private void buscarAutoresPorAnio() {
        System.out.println("""
                            -------------------------------------------
                                     LISTA DE AUTORES POR AÑO
                            -------------------------------------------
                            Que año desea buscar:
                            """);
        var anio = teclado.nextInt();
        teclado.nextLine();

        // Aquí llamarías a un método del repositorio, por ejemplo:
        List<Autor> autoresVivos = autorRepository.findAutoresVivosEnAnio(anio);
        if (autoresVivos.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
        } else {
            autoresVivos.forEach(System.out::println);
        }
    }

    private void mostrarAutores() {
        System.out.println("""
                            -------------------------------------------
                                     LISTA DE AUTORES REGISTRADOS
                            -------------------------------------------
                            """);
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(System.out::println);
    }

    private void mostrarLibros() {
        System.out.println("""
                            -------------------------------------------
                                     LISTA DE LIBROS REGISTRADOS
                            -------------------------------------------
                            """);
        List<Libro> libros = libroRepository.findAll(); // Trae todo de Postgres
        libros.forEach(System.out::println); // Imprime con el formato del toString
    }

    private void buscarLibros() {
        System.out.println("""
                            -------------------------------------------
                                     BUSCAR LIBRO POR TITULO
                            -------------------------------------------
                            """);
        DatosLibro datos = getDatosLibro();
        if (datos != null) {

            // VALIDACIÓN si el libro ya existe
            Optional<Libro> libroExistente = libroRepository.findByTituloIgnoreCase(datos.titulo());

            if (libroExistente.isPresent()) {
                System.out.println("El libro '" + datos.titulo() + "' ya está registrado.");
                return; // Salimos de la función para no duplicar
            }

            // Manejo del Autor (Evitar duplicados)
            DatosAutor datosAutor = datos.autor().get(0);
            Autor autor = autorRepository.findByNombreIgnoreCase(datosAutor.nombre())
                    .orElseGet(() -> {
                        Autor nuevoAutor = new Autor(datosAutor);
                        return autorRepository.save(nuevoAutor);
                    });

            // Crear y guardar el Libro
            Libro libro = new Libro(datos);
            libro.setAutor(autor);
            libroRepository.save(libro);

            System.out.println("Libro registrado con éxito:");
            System.out.println(libro);
        } else {
            System.out.println("Libro no encontrado.");
        }

    }

    private DatosLibro getDatosLibro() {
        System.out.println("Ingrese el nombre del libro que desea buscar:");
        var nombreLibro = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE + nombreLibro.replace(" ", "%20"));
        var datosBusqueda = conversor.obtenerDatos(json, Datos.class);

        // Retornamos el primer resultado si existe
        return datosBusqueda.resultados().stream()
                .findFirst()
                .orElse(null);
    }
}
