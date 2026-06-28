package alex.by.mcp.service;

import alex.by.mcp.model.Vinyl;
import alex.by.mcp.repository.VinylRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class VinylTools {
    private final VinylRepository vinylRepository;

    @McpTool(
            name = "findAll",
            description = "Get all the vinyls known to the system"
    )
    public String findAllVinyls() {
        return vinylRepository.findAll().stream()
                .map(vinyl -> vinyl.getName() + " by " + vinyl.getArtist())
                .collect(Collectors.joining(System.lineSeparator()));
    }

    @McpTool(
            name = "add",
            description = "Add a new vinyl to the collection"
    )
    public String addVinyl(
            @McpToolParam(description = "Name", required = true) String name,
            @McpToolParam(description = "Artist", required = true) String artist
    ) {
        final List<Vinyl> existing = vinylRepository.findAllByNameAndArtist(name, artist);
        if (!existing.isEmpty()) {
            return "The given album already exists";
        }

        final Vinyl vinyl = new Vinyl()
                .setName(name)
                .setArtist(artist);
        final Vinyl saved = vinylRepository.save(vinyl);

        return "Album was added to the system";
    }

    @McpTool(
            name = "search",
            description = "Search albums by name or artist"
    )
    public String search(
            @McpToolParam(description = "Keyword") String keyword
    ) {
        final List<Vinyl> byName = vinylRepository.findByName(keyword);
        final List<Vinyl> byArtist = vinylRepository.findByArtist(keyword);

        return Stream.concat(byName.stream(), byArtist.stream())
                .map(vinyl -> vinyl.getName() + " by " + vinyl.getArtist())
                .collect(Collectors.joining(System.lineSeparator()));
    }
}
