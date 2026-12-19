package njarro.villagaray.movies;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class MovieResourceTest {

    private static final String JSON = "{\"title\":\"%s\",\"director\":\"%s\"}";

    private int createMovie(String title, String director) {
        return given().contentType("application/json").body(String.format(JSON, title, director))
                .when().post("/api/movies")
                .then().statusCode(201).body("title", is(title))
                .extract().path("id");
    }

    @Test
    void crudCompleto() {
        int id = createMovie("Inception", "Nolan");

        given().when().get("/api/movies/" + id).then().statusCode(200).body("director", is("Nolan"));

        given().contentType("application/json").body(String.format(JSON, "Interstellar", "Nolan"))
                .when().put("/api/movies/" + id).then().statusCode(200).body("title", is("Interstellar"));

        given().when().delete("/api/movies/" + id).then().statusCode(204);
        given().when().get("/api/movies/" + id).then().statusCode(404);
    }

    @Test
    void listadoPaginado() {
        createMovie("A", "X");
        createMovie("B", "Y");
        given().queryParam("page", 0).queryParam("size", 1)
                .when().get("/api/movies").then().statusCode(200).body("size()", is(1));
    }

    @Test
    void paginacionInvalidaDevuelve400() {
        given().queryParam("size", 0).when().get("/api/movies").then().statusCode(400);
        given().queryParam("page", -1).when().get("/api/movies").then().statusCode(400);
    }

    @Test
    void tituloVacioDevuelve400() {
        given().contentType("application/json").body(String.format(JSON, "", "Z"))
                .when().post("/api/movies").then().statusCode(400);
    }

    @Test
    void noExistenteDevuelve404() {
        given().when().get("/api/movies/99999").then().statusCode(404);
        given().contentType("application/json").body(String.format(JSON, "T", "D"))
                .when().put("/api/movies/99999").then().statusCode(404);
        given().when().delete("/api/movies/99999").then().statusCode(404);
    }
}
