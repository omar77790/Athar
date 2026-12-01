

package com.athar;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    private final DiaryRepository diaryRepository;

    public MainController(DiaryRepository diaryRepository) {
        this.diaryRepository = diaryRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("diaries", diaryRepository.findAll());
        return "index";
    }

    @PostMapping("/save")
    public String saveDiary(
            @RequestParam String title,
            @RequestParam String content) {

        Diary diary = new Diary("user1", title, content);
        diaryRepository.save(diary);

        return "redirect:/";
    }
}
