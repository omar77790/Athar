
package com.athar;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.security.Principal;

@Controller
public class MainController {

    private final DiaryRepository diaryRepository;

    public MainController(DiaryRepository diaryRepository) {
        this.diaryRepository = diaryRepository;
    }

    @GetMapping("/")
    public String home(Model model, Principal principal) {

        String username = principal.getName();

        model.addAttribute(
            "diaries",
            diaryRepository.findAllByUsername(username)
        );

        return "index";
    }

    @PostMapping("/save")
    public String saveDiary(
            @RequestParam String title,
            @RequestParam String content,
            Principal principal) {

        String username = principal.getName();

        Diary diary = new Diary(username, title, content);

        diaryRepository.save(diary);

        return "redirect:/";
    }
}
