package mk.ukim.finki.teamsassistant.service;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.teamsassistant.integration.AgendaClient;
import mk.ukim.finki.teamsassistant.integration.SummarizationClient;
import mk.ukim.finki.teamsassistant.model.Meeting;
import mk.ukim.finki.teamsassistant.model.ProcessedDocument;
import mk.ukim.finki.teamsassistant.model.Summary;
import mk.ukim.finki.teamsassistant.model.User;
import mk.ukim.finki.teamsassistant.repository.MeetingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MeetingService {

    private final MeetingRepository meetingRepository;
    private final UserService userService;
    private final AgendaClient agendaClient;
    private final SummarizationClient summarizationClient;

    public List<Meeting> findAll() {
        return meetingRepository.findAllByOrderByScheduledAtDesc();
    }

    public Meeting findById(Long id) {
        return meetingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Состанокот не постои: " + id));
    }

    public Meeting create(String title, String description, LocalDateTime scheduledAt, Long organizerId) {
        User organizer = userService.findById(organizerId);
        return meetingRepository.save(new Meeting(title, description, scheduledAt, organizer));
    }

    public void delete(Long id) {
        meetingRepository.deleteById(id);
    }

    @Transactional
    public Meeting generateAgenda(Long meetingId, List<MultipartFile> documents) {
        Meeting meeting = findById(meetingId);

        List<MultipartFile> files = documents.stream().filter(f -> !f.isEmpty()).toList();
        if (files.isEmpty()) {
            throw new IllegalArgumentException("Прикачи барем еден документ.");
        }

        String content = agendaClient.generateAgenda(files);
        List<String> names = files.stream().map(MultipartFile::getOriginalFilename).toList();

        meeting.setProcessedDocument(new ProcessedDocument(content, names));
        return meetingRepository.save(meeting);
    }

    @Transactional
    public Meeting summarize(Long meetingId, MultipartFile video) {
        Meeting meeting = findById(meetingId);

        if (video == null || video.isEmpty()) {
            throw new IllegalArgumentException("Прикачи видео од состанокот.");
        }

        String content = summarizationClient.summarizeVideo(video);

        meeting.setSummary(new Summary(content, video.getOriginalFilename()));
        return meetingRepository.save(meeting);
    }
}