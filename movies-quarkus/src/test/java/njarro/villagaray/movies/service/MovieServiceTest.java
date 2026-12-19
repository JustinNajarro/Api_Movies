package njarro.villagaray.movies.service;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import njarro.villagaray.movies.model.Movie;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class MovieServiceTest {

    @Inject
    MovieService service;

    @Test
    void listaRechazaParametrosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> service.list(-1, 10));
        assertThrows(IllegalArgumentException.class, () -> service.list(0, 0));
    }

    @Test
    void creaYBuscaPelicula() {
        Movie m = new Movie();
        m.title = "Matrix";
        m.director = "Wachowski";
        Movie saved = service.create(m);
        assertNotNull(saved.id);
        assertTrue(service.findById(saved.id).isPresent());
    }
}
