package com.centreformation.controller;

import com.centreformation.entity.Specialite;
import com.centreformation.service.SpecialiteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/specialites")
@CrossOrigin(origins = "*")
public class SpecialiteController {
    
    private final SpecialiteService specialiteService;
    
    public SpecialiteController(SpecialiteService specialiteService) {
        this.specialiteService = specialiteService;
    }
    
    @GetMapping
    public ResponseEntity<List<Specialite>> getAllSpecialites() {
        return ResponseEntity.ok(specialiteService.getAllSpecialites());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Specialite> getSpecialiteById(@PathVariable Long id) {
        return specialiteService.getSpecialiteById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/nom/{nom}")
    public ResponseEntity<Specialite> getSpecialiteByNom(@PathVariable String nom) {
        return specialiteService.getSpecialiteByNom(nom)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Specialite> createSpecialite(@Valid @RequestBody Specialite specialite) {
        try {
            Specialite savedSpecialite = specialiteService.saveSpecialite(specialite);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedSpecialite);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Specialite> updateSpecialite(
            @PathVariable Long id, 
            @Valid @RequestBody Specialite specialite) {
        try {
            Specialite updatedSpecialite = specialiteService.updateSpecialite(id, specialite);
            return ResponseEntity.ok(updatedSpecialite);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpecialite(@PathVariable Long id) {
        try {
            specialiteService.deleteSpecialite(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
