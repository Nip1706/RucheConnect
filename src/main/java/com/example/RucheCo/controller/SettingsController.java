package com.example.RucheCo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SettingsController {

    @GetMapping("/settings")
    public String settingsPage(Model model) {
        model.addAttribute("activePage", "parametres");
        return "settings";
    }
}
