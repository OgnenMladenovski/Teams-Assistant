package mk.ukim.finki.teamsassistant.integration;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

// TODO: replace with real agenda service
@Component
public class MockAgendaClient implements AgendaClient {

    @Override
    public String generateAgenda(List<MultipartFile> documents) {
        StringBuilder sb = new StringBuilder("ДНЕВЕН РЕД (MOCK)\n\n");
        for (int i = 0; i < documents.size(); i++) {
            sb.append(i + 1)
                    .append(". Точка генерирана од документот: ")
                    .append(documents.get(i).getOriginalFilename())
                    .append("\n");
        }
        sb.append("\nПредложени теми за разговор: (MOCK)");
        return sb.toString();
    }
}