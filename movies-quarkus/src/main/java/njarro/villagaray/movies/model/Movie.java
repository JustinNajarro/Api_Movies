package njarro.villagaray.movies.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Movie extends PanacheEntity {
    @NotBlank
    public String title;

    public String director;

    @ManyToOne
    public Category category;
}
