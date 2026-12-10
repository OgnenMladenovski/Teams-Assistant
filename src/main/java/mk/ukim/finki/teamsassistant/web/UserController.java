package mk.ukim.finki.teamsassistant.web;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.teamsassistant.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.findAll());
        return "users/list";
    }

    @PostMapping
    public String create(@RequestParam String email,
                         @RequestParam String username,
                         @RequestParam String password,
                         @RequestParam(required = false) String fullName,
                         RedirectAttributes redirect) {
        try {
            userService.create(email, username, password, fullName);
            redirect.addFlashAttribute("success", "Корисникот е успешно креиран.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/users";
    }
}