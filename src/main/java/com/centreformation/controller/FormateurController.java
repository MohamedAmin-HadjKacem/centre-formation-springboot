package com.centreformation.controller;

import com.centreformation.entity.Formateur;
import com.centreformation.service.FormateurService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formateurs")
@CrossOrigin(origins = "*")
public class FormateurController {
    
    private final FormateurService formateurService;
    
    public FormateurController(FormateurService formateurService) {
        this.formateurService = formateurService;
    }
    
    @GetMapping
    public ResponseEntity<List<Formateur>> getAllFormateurs() {
        return ResponseEntity.ok(formateurService.getAllFormateurs());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Formateur> getFormateurById(@PathVariable Long id) {
        return formateurService.getFormateurById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/specialite/{specialiteId}")
    public ResponseEntity<List<Formateur>> getFormateursBySpecialite(@PathVariable Long specialiteId) {
        return ResponseEntity.ok(formateurService.getFormateursBySpecialiteId(specialiteId));
    }
    
    @PostMapping
    public ResponseEntity<Formateur> createFormateur(@Valid @RequestBody Formateur formateur) {
        try {
            Formateur savedFormateur = formateurService.saveFormateur(formateur);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedFormateur);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Formateur> updateFormateur(
            @PathVariable Long id, 
            @Valid @RequestBody Formateur formateur) {
        try {
            Formateur updatedFormateur = formateurService.updateFormateur(id, formateur);
            return ResponseEntity.ok(updatedFormateur);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormateur(@PathVariable Long id) {
        try {
            formateurService.deleteFormateur(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
