package com.centreformation.controller.web;

import com.centreformation.entity.Etudiant;
import com.centreformation.entity.Groupe;
import com.centreformation.repository.EtudiantRepository;
import com.centreformation.repository.GroupeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/etudiants")
public class EtudiantWebController {

    @Autowired
    private EtudiantRepository etudiantRepository;
    
    @Autowired
    private GroupeRepository groupeRepository;

    @GetMapping
    public String listEtudiants(Model model) {
        List<Etudiant> etudiants = etudiantRepository.findAll();
        model.addAttribute("etudiants", etudiants);
        return "etudiants/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("groupes", groupeRepository.findAll());
        return "etudiants/form";
    }

    @PostMapping
    public String createEtudiant(@Valid @ModelAttribute Etudiant etudiant, 
                                 BindingResult result, 
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("groupes", groupeRepository.findAll());
            return "etudiants/form";
        }
        
        etudiantRepository.save(etudiant);
        redirectAttributes.addFlashAttribute("success", "Étudiant créé avec succès!");
        return "redirect:/etudiants";
    }

    @GetMapping("/{id}")
    public String showEtudiant(@PathVariable Long id, Model model) {
        Etudiant etudiant = etudiantRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
        model.addAttribute("etudiant", etudiant);
        return "etudiants/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Etudiant etudiant = etudiantRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("groupes", groupeRepository.findAll());
        return "etudiants/form";
    }

    @PostMapping("/{id}")
    public String updateEtudiant(@PathVariable Long id, 
                                @Valid @ModelAttribute Etudiant etudiant, 
                                BindingResult result, 
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("groupes", groupeRepository.findAll());
            return "etudiants/form";
        }
        
        etudiant.setId(id);
        etudiantRepository.save(etudiant);
        redirectAttributes.addFlashAttribute("success", "Étudiant modifié avec succès!");
        return "redirect:/etudiants";
    }

    @GetMapping("/{id}/delete")
    public String deleteEtudiant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        etudiantRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Étudiant supprimé avec succès!");
        return "redirect:/etudiants";
    }
}
