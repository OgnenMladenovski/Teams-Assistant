package mk.ukim.finki.teamsassistant.integration;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

// TODO: replace with real summarization service
@Component
public class MockSummarizationClient implements SummarizationClient {

    @Override
    public String summarizeVideo(MultipartFile video) {
        long sizeMb = video.getSize() / (1024 * 1024);
        return "СУМАРИЗАЦИЈА (MOCK)\n\n"
                + "Видео: " + video.getOriginalFilename() + " (" + sizeMb + " MB)\n"
                + "- Клучна одлука 1 ...\n"
                + "- Задача за следниот состанок ...";
    }
}