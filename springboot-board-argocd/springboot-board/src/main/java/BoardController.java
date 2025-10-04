package com.example.board;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class BoardController {
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("posts", List.of("첫 번째 글", "두 번째 글", "세 번째 글"));
        return "index";
    }
}