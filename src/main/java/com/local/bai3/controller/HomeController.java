package com.local.bai3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(@CookieValue(value = "theme", defaultValue = "light") String theme, Model model) {
        if (!theme.equals("dark")) {
            theme = "light";
        }
        model.addAttribute("theme", theme);
        return "home-page";
    }
}