package alex.by.mcp.model;


import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("vinyls")
@Accessors(chain = true)
public class Vinyl {
    @Id
    private Long id;

    private String name;
    private String artist;
}
