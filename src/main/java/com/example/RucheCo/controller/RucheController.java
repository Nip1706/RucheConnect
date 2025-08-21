package com.example.RucheCo.controller;

import com.example.RucheCo.service.RucheService;


import com.example.RucheCo.model.Hives;
import com.example.RucheCo.model.Apiaries;
import com.example.RucheCo.service.ApiariesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/ruches")
public class RucheController {

    @Autowired
    private RucheService rucheService;
    
    @Autowired
private ApiariesService rucherService;

    
    @GetMapping("/new/{id}")
public String newRucheForm(@PathVariable("id") String id, Model model) {
    Hives ruche = new Hives();
    ruche.setRucherId(id);
    model.addAttribute("ruche", ruche);
    return "ruches/new";
}



    @GetMapping("/{rucherId}")
public String listRuches(@PathVariable String rucherId, Model model) throws Exception {
    model.addAttribute("ruches", rucheService.getRuchesByRucherId(rucherId).get());
    model.addAttribute("rucherId", rucherId);
    model.addAttribute("ruche", new Hives(null, null, rucherId));

    // 💡 Nouvelle ligne : récupérer le rucher pour obtenir son nom
    Apiaries rucher = rucherService.getApiary(rucherId).get();
    model.addAttribute("rucherNom", rucher.getName()); // utilisé dans le <h1>

    return "ruches/list";
}


    @PostMapping("/add")
    public String addRuche(@ModelAttribute Hives ruche) throws Exception {
        rucheService.createRuche(ruche).get();
        return "redirect:/ruches/" + ruche.getRucherId();
    }

    @GetMapping("/edit/{id}")
    public String editRucheForm(@PathVariable String id, Model model) throws Exception {
        Hives ruche = rucheService.getRuche(id).get();
        model.addAttribute("ruche", ruche);
        model.addAttribute("rucherId", ruche.getRucherId());
        return "ruches/edit";
    }

    @PostMapping("/update/{id}")
    public String updateRuche(@PathVariable String id, @ModelAttribute Hives ruche) throws Exception {
        rucheService.updateRuche(id, ruche).get();
        return "redirect:/ruches/" + ruche.getRucherId();
    }

    @GetMapping("/delete/{id}/{rucherId}")
    public String deleteRuche(@PathVariable String id, @PathVariable String rucherId) throws Exception {
        rucheService.deleteRuche(id).get();
        return "redirect:/ruches/" + rucherId;
    }
}
