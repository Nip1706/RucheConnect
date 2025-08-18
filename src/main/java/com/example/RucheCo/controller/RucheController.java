package com.example.RucheCo.controller;

import com.example.RucheCo.service.RucheService;


import com.example.RucheCo.model.Ruche;
import com.example.RucheCo.model.Rucher;
import com.example.RucheCo.service.RucherService;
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
private RucherService rucherService;

    
    @GetMapping("/new/{id}")
public String newRucheForm(@PathVariable("id") String id, Model model) {
    Ruche ruche = new Ruche();
    ruche.setRucherId(id);
    model.addAttribute("ruche", ruche);
    return "ruches/new";
}



    @GetMapping("/{rucherId}")
public String listRuches(@PathVariable String rucherId, Model model) throws Exception {
    model.addAttribute("ruches", rucheService.getRuchesByRucherId(rucherId).get());
    model.addAttribute("rucherId", rucherId);
    model.addAttribute("ruche", new Ruche(null, null, rucherId));

    // 💡 Nouvelle ligne : récupérer le rucher pour obtenir son nom
    Rucher rucher = rucherService.getRucher(rucherId).get();
    model.addAttribute("rucherNom", rucher.getNom()); // utilisé dans le <h1>

    return "ruches/list";
}


    @PostMapping("/add")
    public String addRuche(@ModelAttribute Ruche ruche) throws Exception {
        rucheService.createRuche(ruche).get();
        return "redirect:/ruches/" + ruche.getRucherId();
    }

    @GetMapping("/edit/{id}")
    public String editRucheForm(@PathVariable String id, Model model) throws Exception {
        Ruche ruche = rucheService.getRuche(id).get();
        model.addAttribute("ruche", ruche);
        model.addAttribute("rucherId", ruche.getRucherId());
        return "ruches/edit";
    }

    @PostMapping("/update/{id}")
    public String updateRuche(@PathVariable String id, @ModelAttribute Ruche ruche) throws Exception {
        rucheService.updateRuche(id, ruche).get();
        return "redirect:/ruches/" + ruche.getRucherId();
    }

    @GetMapping("/delete/{id}/{rucherId}")
    public String deleteRuche(@PathVariable String id, @PathVariable String rucherId) throws Exception {
        rucheService.deleteRuche(id).get();
        return "redirect:/ruches/" + rucherId;
    }
}
