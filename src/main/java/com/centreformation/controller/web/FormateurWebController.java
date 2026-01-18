package com.centreformation.controller.web;

import com.centreformation.entity.Formateur;
import com.centreformation.repository.FormateurRepository;
import com.centreformation.repository.SpecialiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/formateurs")
public class FormateurWebController {

    @Autowired
    private FormateurRepository formateurRepository;
    
    @Autowired
    private SpecialiteRepository specialiteRepository;

    @GetMapping
    public String listFormateurs(Model model) {
        model.addAttribute("formateurs", formateurRepository.findAll());
        return "formateurs/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("formateur", new Formateur());
        model.addAttribute("specialites", specialiteRepository.findAll());
        return "formateurs/form";
    }

    @PostMapping
    public String createFormateur(@Valid @ModelAttribute Formateur formateur, 
                                  BindingResult result, 
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("specialites", specialiteRepository.findAll());
            return "formateurs/form";
        }
        
        formateurRepository.save(formateur);
        redirectAttributes.addFlashAttribute("success", "Formateur créé avec succès!");
        return "redirect:/formateurs";
    }

    @GetMapping("/{id}")
    public String showFormateur(@PathVariable Long id, Model model) {
        Formateur formateur = formateurRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
        model.addAttribute("formateur", formateur);
        return "formateurs/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Formateur formateur = formateurRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
        model.addAttribute("formateur", formateur);
        model.addAttribute("specialites", specialiteRepository.findAll());
        return "formateurs/form";
    }

    @PostMapping("/{id}")
    public String updateFormateur(@PathVariable Long id, 
                                  @Valid @ModelAttribute Formateur formateur, 
                                  BindingResult result, 
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("specialites", specialiteRepository.findAll());
            return "formateurs/form";
        }
        
        formateur.setId(id);
        formateurRepository.save(formateur);
        redirectAttributes.addFlashAttribute("success", "Formateur modifié avec succès!");
        return "redirect:/formateurs";
    }

    @GetMapping("/{id}/delete")
    public String deleteFormateur(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        formateurRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Formateur supprimé avec succès!");
        return "redirect:/formateurs";
    }
}
