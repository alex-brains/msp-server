package alex.by.mcp.repository;

import alex.by.mcp.model.Vinyl;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface VinylRepository extends ListCrudRepository<Vinyl, Long> {
    List<Vinyl> findAllByNameAndArtist(String name, String artist);
    List<Vinyl> findByName(String name);
    List<Vinyl> findByArtist(String artist);
}
