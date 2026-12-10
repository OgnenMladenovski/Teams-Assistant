package mk.ukim.finki.teamsassistant.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Summary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String sourceVideoName;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Summary(String content, String sourceVideoName) {
        this.content = content;
        this.sourceVideoName = sourceVideoName;
    }
}