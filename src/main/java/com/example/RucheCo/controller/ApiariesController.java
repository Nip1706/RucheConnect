package com.example.RucheCo.controller;

import com.example.RucheCo.model.Apiaries;
import com.example.RucheCo.service.ApiariesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Controller
@RequestMapping("/apiaries")
public class ApiariesController {

    private final ApiariesService apiariesService;

    @Autowired
    public ApiariesController(ApiariesService apiariesService) {
        this.apiariesService = apiariesService;
    }

    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            return authentication.getName();
        }
        throw new IllegalStateException("User not authenticated.");
    }

    @GetMapping
    public String listApiaries(Model model) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId();
        List<Apiaries> apiaries = apiariesService.getAllApiariesForUser(userId).get();
        model.addAttribute("apiaries", apiaries);
        return "ruchers/list";
    }

    @GetMapping("/new")
    public String newApiaryForm(Model model) {
        model.addAttribute("apiary", new Apiaries());
        return "ruchers/new";
    }

    @PostMapping("/save")
    public String saveApiary(@ModelAttribute("apiary") Apiaries apiary) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId();
        apiariesService.createApiary(apiary, userId).get();
        return "redirect:/apiaries";
    }

    @GetMapping("/edit/{id}")
public String editApiaryForm(@PathVariable("id") String id, Model model) throws ExecutionException, InterruptedException {
    String userId = getCurrentUserId();
    Apiaries apiary = apiariesService.getApiary(id).get();
    if (apiary != null && apiary.getOwnerId().equals(userId)) {
        model.addAttribute("rucher", apiary); // <-- ici "rucher" pour correspondre au template
        return "ruchers/edit";
    } else {
        return "error";
    }
}


    @PostMapping("/update/{id}")
    public String updateApiary(@PathVariable("id") String id, @ModelAttribute("apiary") Apiaries apiary) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId();
        Apiaries existingApiary = apiariesService.getApiary(id).get();
        if (existingApiary != null && existingApiary.getOwnerId().equals(userId)) {
            apiariesService.updateApiary(id, apiary).get();
            return "redirect:/apiaries";
        } else {
            return "error";
        }
    }

    @GetMapping("/api")
    @ResponseBody
    public List<Apiaries> getApiariesForCurrentUser() throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId();
        return apiariesService.getAllApiariesForUser(userId).get();
    }

    @GetMapping("/delete/{id}")
    public String deleteApiary(@PathVariable("id") String id) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId();
        Apiaries existingApiary = apiariesService.getApiary(id).get();
        if (existingApiary != null && existingApiary.getOwnerId().equals(userId)) {
            apiariesService.deleteApiary(id).get();
            return "redirect:/apiaries";
        } else {
            return "error";
        }
    }
}