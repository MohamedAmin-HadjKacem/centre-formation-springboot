package com.centreformation.service;

import com.centreformation.entity.Etudiant;
import java.util.List;
import java.util.Optional;

public interface EtudiantService {
    
    List<Etudiant> getAllEtudiants();
    
    Optional<Etudiant> getEtudiantById(Long id);
    
    Optional<Etudiant> getEtudiantByMatricule(String matricule);
    
    Etudiant saveEtudiant(Etudiant etudiant);
    
    Etudiant updateEtudiant(Long id, Etudiant etudiant);
    
    void deleteEtudiant(Long id);
    
    boolean existsByMatricule(String matricule);
    
    boolean existsByEmail(String email);
}
