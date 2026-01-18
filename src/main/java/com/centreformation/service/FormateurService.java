package com.centreformation.service;

import com.centreformation.entity.Formateur;
import java.util.List;
import java.util.Optional;

public interface FormateurService {
    
    List<Formateur> getAllFormateurs();
    
    Optional<Formateur> getFormateurById(Long id);
    
    List<Formateur> getFormateursBySpecialiteId(Long specialiteId);
    
    Formateur saveFormateur(Formateur formateur);
    
    Formateur updateFormateur(Long id, Formateur formateur);
    
    void deleteFormateur(Long id);
    
    boolean existsByEmail(String email);
}
