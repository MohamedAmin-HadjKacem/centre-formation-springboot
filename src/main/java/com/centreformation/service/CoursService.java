package com.centreformation.service;

import com.centreformation.entity.Cours;
import java.util.List;
import java.util.Optional;

public interface CoursService {
    
    List<Cours> getAllCours();
    
    Optional<Cours> getCoursById(Long id);
    
    Optional<Cours> getCoursByCode(String code);
    
    List<Cours> getCoursByFormateurId(Long formateurId);
    
    Cours saveCours(Cours cours);
    
    Cours updateCours(Long id, Cours cours);
    
    void deleteCours(Long id);
    
    boolean existsByCode(String code);
}
