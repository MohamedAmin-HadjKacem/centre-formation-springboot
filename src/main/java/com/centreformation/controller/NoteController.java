package com.centreformation.controller;

import com.centreformation.entity.Note;
import com.centreformation.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NoteController {
    
    private final NoteService noteService;
    
    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }
    
    @GetMapping
    public ResponseEntity<List<Note>> getAllNotes() {
        return ResponseEntity.ok(noteService.getAllNotes());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Note> getNoteById(@PathVariable Long id) {
        return noteService.getNoteById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<List<Note>> getNotesByEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(noteService.getNotesByEtudiantId(etudiantId));
    }
    
    @GetMapping("/cours/{coursId}")
    public ResponseEntity<List<Note>> getNotesByCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(noteService.getNotesByCoursId(coursId));
    }
    
    @GetMapping("/etudiant/{etudiantId}/cours/{coursId}")
    public ResponseEntity<Note> getNoteByEtudiantAndCours(
            @PathVariable Long etudiantId, 
            @PathVariable Long coursId) {
        return noteService.getNoteByEtudiantAndCours(etudiantId, coursId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/moyenne/etudiant/{etudiantId}")
    public ResponseEntity<Map<String, Double>> getMoyenneEtudiant(@PathVariable Long etudiantId) {
        Double moyenne = noteService.getMoyenneEtudiant(etudiantId);
        return ResponseEntity.ok(Map.of("moyenne", moyenne != null ? moyenne : 0.0));
    }
    
    @GetMapping("/moyenne/cours/{coursId}")
    public ResponseEntity<Map<String, Double>> getMoyenneCours(@PathVariable Long coursId) {
        Double moyenne = noteService.getMoyenneCours(coursId);
        return ResponseEntity.ok(Map.of("moyenne", moyenne != null ? moyenne : 0.0));
    }
    
    @PostMapping
    public ResponseEntity<Note> createNote(@Valid @RequestBody Note note) {
        Note savedNote = noteService.saveNote(note);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedNote);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(
            @PathVariable Long id, 
            @Valid @RequestBody Note note) {
        try {
            Note updatedNote = noteService.updateNote(id, note);
            return ResponseEntity.ok(updatedNote);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        try {
            noteService.deleteNote(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
