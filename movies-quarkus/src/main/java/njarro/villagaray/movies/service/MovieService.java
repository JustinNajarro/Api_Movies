package njarro.villagaray.movies.service;

import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import njarro.villagaray.movies.model.Movie;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MovieService {

    public static final int MAX_PAGE_SIZE = 100;

    public List<Movie> list(int page, int size) {
        if (page < 0 || size < 1) {
            throw new IllegalArgumentException("Datos invalidos");
        }
        return Movie.findAll(Sort.by("id")).page(Page.of(page, Math.min(size, MAX_PAGE_SIZE))).list();
    }

    public Optional<Movie> findById(Long id) {
        return Movie.findByIdOptional(id);
    }

    @Transactional
    public Movie create(Movie movie) {
        movie.id = null;
        movie.persist();
        return movie;
    }

    @Transactional
    public Optional<Movie> update(Long id, Movie data) {
        return Movie.<Movie>findByIdOptional(id).map(m -> {
            m.title = data.title;
            m.director = data.director;
            m.category = data.category;
            return m;
        });
    }

    @Transactional
    public boolean delete(Long id) {
        return Movie.deleteById(id);
    }
}
