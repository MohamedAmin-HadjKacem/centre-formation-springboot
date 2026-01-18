package com.centreformation.controller;

import com.centreformation.entity.Groupe;
import com.centreformation.service.GroupeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groupes")
@CrossOrigin(origins = "*")
public class GroupeController {
    
    private final GroupeService groupeService;
    
    public GroupeController(GroupeService groupeService) {
        this.groupeService = groupeService;
    }
    
    @GetMapping
    public ResponseEntity<List<Groupe>> getAllGroupes() {
        return ResponseEntity.ok(groupeService.getAllGroupes());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Groupe> getGroupeById(@PathVariable Long id) {
        return groupeService.getGroupeById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/nom/{nom}")
    public ResponseEntity<Groupe> getGroupeByNom(@PathVariable String nom) {
        return groupeService.getGroupeByNom(nom)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Groupe> createGroupe(@Valid @RequestBody Groupe groupe) {
        try {
            Groupe savedGroupe = groupeService.saveGroupe(groupe);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedGroupe);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Groupe> updateGroupe(
            @PathVariable Long id, 
            @Valid @RequestBody Groupe groupe) {
        try {
            Groupe updatedGroupe = groupeService.updateGroupe(id, groupe);
            return ResponseEntity.ok(updatedGroupe);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroupe(@PathVariable Long id) {
        try {
            groupeService.deleteGroupe(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
