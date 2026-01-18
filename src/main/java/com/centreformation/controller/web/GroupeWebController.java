package com.centreformation.controller.web;

import com.centreformation.entity.Groupe;
import com.centreformation.repository.GroupeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/groupes")
public class GroupeWebController {

    @Autowired
    private GroupeRepository groupeRepository;

    @GetMapping
    public String listGroupes(Model model) {
        model.addAttribute("groupes", groupeRepository.findAll());
        return "groupes/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("groupe", new Groupe());
        return "groupes/form";
    }

    @PostMapping
    public String createGroupe(@Valid @ModelAttribute Groupe groupe, 
                              BindingResult result, 
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "groupes/form";
        }
        
        groupeRepository.save(groupe);
        redirectAttributes.addFlashAttribute("success", "Groupe créé avec succès!");
        return "redirect:/groupes";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Groupe groupe = groupeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Groupe non trouvé"));
        model.addAttribute("groupe", groupe);
        return "groupes/form";
    }

    @PostMapping("/{id}")
    public String updateGroupe(@PathVariable Long id, 
                              @Valid @ModelAttribute Groupe groupe, 
                              BindingResult result, 
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "groupes/form";
        }
        
        groupe.setId(id);
        groupeRepository.save(groupe);
        redirectAttributes.addFlashAttribute("success", "Groupe modifié avec succès!");
        return "redirect:/groupes";
    }

    @GetMapping("/{id}/delete")
    public String deleteGroupe(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        groupeRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Groupe supprimé avec succès!");
        return "redirect:/groupes";
    }
}
