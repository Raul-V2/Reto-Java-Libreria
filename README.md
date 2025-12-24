# 📚 LiterAlura - Challenge Alura Libros

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)

LiterAlura es un catálogo de libros interactivo que consume datos de la API **Gutendex**. El sistema permite realizar búsquedas de libros, persistir los datos en una base de datos relacional y realizar consultas avanzadas sobre autores y títulos registrados.

---

## Funcionalidades

El sistema ofrece un menú interactivo por consola con las siguientes opciones:
<img width="535" height="357" alt="image" src="https://github.com/user-attachments/assets/a4ec5a46-5836-4be0-b399-fc85d0105ac5" />

Donde:
1.  **🔍 Buscar libro por título**: Consulta la API Gutendex, recupera la información y la guarda automáticamente en PostgreSQL (evitando duplicados).
   
   ![opcion1](https://github.com/user-attachments/assets/62b3bf0d-effa-44e7-9dfd-6e247bc8a26a)

3.  **📋 Listar libros registrados**: Muestra todos los libros almacenados en la base de datos.
   ![opcion2](https://github.com/user-attachments/assets/cfe5a6d4-7ff3-4f8b-9af7-668a98df2cf2)
   
4.  **👥 Listar autores registrados**: Muestra los autores únicos guardados y sus respectivos libros.
  ![opcion3](https://github.com/user-attachments/assets/0a4ab4b0-dc56-4992-b6b5-d84d013b5c87)
   
5.  **⏳ Listar autores vivos en un determinado año**: Filtra autores basándose en su cronología.
  ![opcion4](https://github.com/user-attachments/assets/6584643a-97b0-4402-aa99-a58546064b9d)
   
6.  **🌐 Listar libros por idioma**: Permite filtrar la colección por códigos de idioma (es, en, fr, pt).
   ![opcion5](https://github.com/user-attachments/assets/0c9814dd-a2c7-404c-b166-9d2be81d226a)

7.  **🏆 Top 10 Libros**: Muestra los libros con mayor número de descargas registrados.
  ![opcion6](https://github.com/user-attachments/assets/1b6272a7-13d1-4b73-9237-d7ece7014ebb)
   
8.  **👤 Buscar autor por nombre**: Búsqueda avanzada de autores mediante filtros de texto.
  ![opcion7](https://github.com/user-attachments/assets/1e8a4552-cf75-460b-ab29-18814bb0f593)
   

---

## Tecnologías Utilizadas

* **Lenguaje:** Java 17+
* **Framework:** Spring Boot 3.x
* **Persistencia:** Spring Data JPA / Hibernate
* **Base de Datos:** PostgreSQL
* **API Externa:** [Gutendex](https://gutendex.com/)
* **Serialización:** Jackson (Manejo de JSON)

---

## Arquitectura del Proyecto

El proyecto sigue una estructura limpia y escalable:
* `model`: Clases de entidad (JPA) y Records (DTOs) para la API.
* `repository`: Interfaces para el manejo de consultas a la base de datos.
* `service`: Lógica para el consumo de API y conversión de datos.
* `principal`: Clase que gestiona el flujo del menú y la interacción con el usuario.


---

## Autor

Raúl Vidaurre Vallejos - @Raul-V2

---

## Configuración

Para ejecutar este proyecto localmente, asegúrate de configurar tu archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tu_base_de_datos
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update

