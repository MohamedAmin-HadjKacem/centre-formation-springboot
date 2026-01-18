package com.centreformation.service;

import com.centreformation.entity.Note;
import com.centreformation.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NoteService {
    
    private final NoteRepository noteRepository;
    
    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public List<Note> getNotesByEtudiantId(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }
    
    @Transactional(readOnly = true)
    public List<Note> getNotesByCoursId(Long coursId) {
        return noteRepository.findByCoursId(coursId);
    }
    
    @Transactional(readOnly = true)
    public Optional<Note> getNoteByEtudiantAndCours(Long etudiantId, Long coursId) {
        return noteRepository.findByEtudiantIdAndCoursId(etudiantId, coursId);
    }
    
    @Transactional(readOnly = true)
    public Double getMoyenneEtudiant(Long etudiantId) {
        return noteRepository.findMoyenneByEtudiantId(etudiantId);
    }
    
    @Transactional(readOnly = true)
    public Double getMoyenneCours(Long coursId) {
        return noteRepository.findMoyenneByCoursId(coursId);
    }
    
    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }
    
    public Note updateNote(Long id, Note note) {
        return noteRepository.findById(id)
            .map(existingNote -> {
                existingNote.setValeur(note.getValeur());
                existingNote.setEtudiant(note.getEtudiant());
                existingNote.setCours(note.getCours());
                return noteRepository.save(existingNote);
            })
            .orElseThrow(() -> new IllegalArgumentException("Note non trouvée avec l'ID: " + id));
    }
    
    public void deleteNote(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new IllegalArgumentException("Note non trouvée avec l'ID: " + id);
        }
        noteRepository.deleteById(id);
    }
}
