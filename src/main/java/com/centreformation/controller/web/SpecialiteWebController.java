package com.centreformation.controller.web;

import com.centreformation.entity.Specialite;
import com.centreformation.repository.SpecialiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/specialites")
public class SpecialiteWebController {

    @Autowired
    private SpecialiteRepository specialiteRepository;

    @GetMapping
    public String listSpecialites(Model model) {
        model.addAttribute("specialites", specialiteRepository.findAll());
        return "specialites/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("specialite", new Specialite());
        return "specialites/form";
    }

    @PostMapping
    public String createSpecialite(@Valid @ModelAttribute Specialite specialite, 
                                   BindingResult result, 
                                   RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "specialites/form";
        }
        
        specialiteRepository.save(specialite);
        redirectAttributes.addFlashAttribute("success", "Spécialité créée avec succès!");
        return "redirect:/specialites";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Specialite specialite = specialiteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Spécialité non trouvée"));
        model.addAttribute("specialite", specialite);
        return "specialites/form";
    }

    @PostMapping("/{id}")
    public String updateSpecialite(@PathVariable Long id, 
                                   @Valid @ModelAttribute Specialite specialite, 
                                   BindingResult result, 
                                   RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "specialites/form";
        }
        
        specialite.setId(id);
        specialiteRepository.save(specialite);
        redirectAttributes.addFlashAttribute("success", "Spécialité modifiée avec succès!");
        return "redirect:/specialites";
    }

    @GetMapping("/{id}/delete")
    public String deleteSpecialite(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        specialiteRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Spécialité supprimée avec succès!");
        return "redirect:/specialites";
    }
}
