package com.centreformation.controller.web;

import com.centreformation.entity.Cours;
import com.centreformation.repository.CoursRepository;
import com.centreformation.repository.FormateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/cours")
public class CoursWebController {

    @Autowired
    private CoursRepository coursRepository;
    
    @Autowired
    private FormateurRepository formateurRepository;

    @GetMapping
    public String listCours(Model model) {
        model.addAttribute("coursList", coursRepository.findAll());
        return "cours/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("formateurs", formateurRepository.findAll());
        return "cours/form";
    }

    @PostMapping
    public String createCours(@Valid @ModelAttribute Cours cours, 
                             BindingResult result, 
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("formateurs", formateurRepository.findAll());
            return "cours/form";
        }
        
        coursRepository.save(cours);
        redirectAttributes.addFlashAttribute("success", "Cours créé avec succès!");
        return "redirect:/cours";
    }

    @GetMapping("/{id}")
    public String showCours(@PathVariable Long id, Model model) {
        Cours cours = coursRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
        model.addAttribute("cours", cours);
        return "cours/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Cours cours = coursRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
        model.addAttribute("cours", cours);
        model.addAttribute("formateurs", formateurRepository.findAll());
        return "cours/form";
    }

    @PostMapping("/{id}")
    public String updateCours(@PathVariable Long id, 
                             @Valid @ModelAttribute Cours cours, 
                             BindingResult result, 
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("formateurs", formateurRepository.findAll());
            return "cours/form";
        }
        
        cours.setId(id);
        coursRepository.save(cours);
        redirectAttributes.addFlashAttribute("success", "Cours modifié avec succès!");
        return "redirect:/cours";
    }

    @GetMapping("/{id}/delete")
    public String deleteCours(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        coursRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Cours supprimé avec succès!");
        return "redirect:/cours";
    }
}
