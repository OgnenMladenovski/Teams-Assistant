package mk.ukim.finki.teamsassistant.web;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.teamsassistant.service.MeetingService;
import mk.ukim.finki.teamsassistant.service.UserService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/meetings")
@RequiredArgsConstructor
public class MeetingController {

    private final MeetingService meetingService;
    private final UserService userService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("meetings", meetingService.findAll());
        return "meetings/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("users", userService.findAll());
        return "meetings/form";
    }

    @PostMapping
    public String create(@RequestParam String title,
                         @RequestParam(required = false) String description,
                         @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime scheduledAt,
                         @RequestParam Long organizerId) {
        var meeting = meetingService.create(title, description, scheduledAt, organizerId);
        return "redirect:/meetings/" + meeting.getId();
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("meeting", meetingService.findById(id));
        return "meetings/details";
    }

    @PostMapping("/{id}/agenda")
    public String generateAgenda(@PathVariable Long id,
                                 @RequestParam("documents") List<MultipartFile> documents,
                                 RedirectAttributes redirect) {
        try {
            meetingService.generateAgenda(id, documents);
            redirect.addFlashAttribute("success", "Дневниот ред е генериран.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/meetings/" + id;
    }

    @PostMapping("/{id}/summary")
    public String summarize(@PathVariable Long id,
                            @RequestParam("video") MultipartFile video,
                            RedirectAttributes redirect) {
        try {
            meetingService.summarize(id, video);
            redirect.addFlashAttribute("success", "Сумаризацијата е генерирана.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/meetings/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        meetingService.delete(id);
        return "redirect:/meetings";
    }
}