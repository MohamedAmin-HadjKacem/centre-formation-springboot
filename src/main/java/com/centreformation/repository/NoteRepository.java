package com.centreformation.repository;

import com.centreformation.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    
    List<Note> findByEtudiantId(Long etudiantId);
    
    List<Note> findByCoursId(Long coursId);
    
    Optional<Note> findByEtudiantIdAndCoursId(Long etudiantId, Long coursId);
    
    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.etudiant.id = :etudiantId")
    Double findMoyenneByEtudiantId(Long etudiantId);
    
    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.cours.id = :coursId")
    Double findMoyenneByCoursId(Long coursId);
}
