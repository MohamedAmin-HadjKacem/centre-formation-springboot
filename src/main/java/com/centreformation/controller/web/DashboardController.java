package com.centreformation.controller.web;

import com.centreformation.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.stream.Collectors;
import java.util.HashMap;
import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    private EtudiantRepository etudiantRepository;
    
    @Autowired
    private CoursRepository coursRepository;
    
    @Autowired
    private FormateurRepository formateurRepository;
    
    @Autowired
    private GroupeRepository groupeRepository;
    
    @Autowired
    private SpecialiteRepository specialiteRepository;
    
    @Autowired
    private InscriptionRepository inscriptionRepository;
    
    @Autowired
    private NoteRepository noteRepository;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalEtudiants", etudiantRepository.count());
        model.addAttribute("totalCours", coursRepository.count());
        model.addAttribute("totalFormateurs", formateurRepository.count());
        model.addAttribute("totalGroupes", groupeRepository.count());
        model.addAttribute("totalSpecialites", specialiteRepository.count());
        model.addAttribute("totalInscriptions", inscriptionRepository.count());
        model.addAttribute("totalNotes", noteRepository.count());
        
        // Données pour les graphiques - transformer les entités en Map simples
        model.addAttribute("etudiants", etudiantRepository.findAll().stream()
            .limit(5)
            .map(e -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", e.getId());
                map.put("nom", e.getNom());
                map.put("prenom", e.getPrenom());
                map.put("email", e.getEmail());
                map.put("groupeNom", e.getGroupe() != null ? e.getGroupe().getNom() : "N/A");
                return map;
            })
            .collect(Collectors.toList()));
        
        model.addAttribute("cours", coursRepository.findAll().stream()
            .limit(5)
            .map(c -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", c.getId());
                map.put("titre", c.getTitre());
                map.put("code", c.getCode());
                map.put("formateurNom", c.getFormateur() != null ? c.getFormateur().getNom() : "N/A");
                return map;
            })
            .collect(Collectors.toList()));
        
        model.addAttribute("formateurs", formateurRepository.findAll().stream()
            .limit(5)
            .map(f -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", f.getId());
                map.put("nom", f.getNom());
                map.put("email", f.getEmail());
                map.put("specialiteNom", f.getSpecialite() != null ? f.getSpecialite().getNom() : "N/A");
                return map;
            })
            .collect(Collectors.toList()));
        
        model.addAttribute("groupes", groupeRepository.findAll().stream()
            .filter(g -> g != null && g.getNom() != null)
            .map(g -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", g.getId());
                map.put("nom", g.getNom());
                return map;
            })
            .collect(Collectors.toList()));
        
        return "dashboard";
    }
}
