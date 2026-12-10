package mk.ukim.finki.teamsassistant.integration;

import org.springframework.web.multipart.MultipartFile;
import java.util.List;

// Agenda from documents - Hristina and Evica
public interface AgendaClient {
    String generateAgenda(List<MultipartFile> documents);
}