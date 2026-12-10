package mk.ukim.finki.teamsassistant.integration;

import org.springframework.web.multipart.MultipartFile;

// Video to text - Marko and Marija
public interface SummarizationClient {
    String summarizeVideo(MultipartFile video);
}