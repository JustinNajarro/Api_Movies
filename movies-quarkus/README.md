# Movies API (Quarkus)

API REST de películas con Quarkus, Panache y H2 en memoria, con cobertura de pruebas vía JaCoCo.

Requisitos: Java 21 y Maven 3.9+.

## Ejecutar pruebas con cobertura

    mvn clean verify

Abre el reporte: `target/jacoco-report/index.html`

## Levantar la API

    mvn quarkus:dev

Endpoints en http://localhost:8080/api/movies (GET lista paginada `?page=0&size=10`, GET/PUT/DELETE `/{id}`, POST).
