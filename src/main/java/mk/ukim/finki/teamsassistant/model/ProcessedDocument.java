package mk.ukim.finki.teamsassistant.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ProcessedDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String content;

    @ElementCollection
    private List<String> sourceFileNames = new ArrayList<>();

    private LocalDateTime createdAt = LocalDateTime.now();

    public ProcessedDocument(String content, List<String> sourceFileNames) {
        this.content = content;
        this.sourceFileNames = new ArrayList<>(sourceFileNames);
    }
}