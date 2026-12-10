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
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    private LocalDateTime scheduledAt;

    @ManyToOne(optional = false)
    private User organizer;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private ProcessedDocument processedDocument;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private Summary summary;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Meeting(String title, String description, LocalDateTime scheduledAt, User organizer) {
        this.title = title;
        this.description = description;
        this.scheduledAt = scheduledAt;
        this.organizer = organizer;
    }
}