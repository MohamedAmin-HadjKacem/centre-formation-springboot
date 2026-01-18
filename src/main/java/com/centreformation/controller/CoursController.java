package com.centreformation.controller;

import com.centreformation.entity.Cours;
import com.centreformation.service.CoursService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
@CrossOrigin(origins = "*")
public class CoursController {
    
    private final CoursService coursService;
    
    public CoursController(CoursService coursService) {
        this.coursService = coursService;
    }
    
    @GetMapping
    public ResponseEntity<List<Cours>> getAllCours() {
        return ResponseEntity.ok(coursService.getAllCours());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Cours> getCoursById(@PathVariable Long id) {
        return coursService.getCoursById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/code/{code}")
    public ResponseEntity<Cours> getCoursByCode(@PathVariable String code) {
        return coursService.getCoursByCode(code)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<Cours>> getCoursByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(coursService.getCoursByFormateurId(formateurId));
    }
    
    @PostMapping
    public ResponseEntity<Cours> createCours(@Valid @RequestBody Cours cours) {
        try {
            Cours savedCours = coursService.saveCours(cours);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCours);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Cours> updateCours(
            @PathVariable Long id, 
            @Valid @RequestBody Cours cours) {
        try {
            Cours updatedCours = coursService.updateCours(id, cours);
            return ResponseEntity.ok(updatedCours);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCours(@PathVariable Long id) {
        try {
            coursService.deleteCours(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
