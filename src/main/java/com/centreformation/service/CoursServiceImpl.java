package com.centreformation.service;

import com.centreformation.entity.Cours;
import com.centreformation.repository.CoursRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CoursServiceImpl implements CoursService {
    
    private final CoursRepository coursRepository;
    
    public CoursServiceImpl(CoursRepository coursRepository) {
        this.coursRepository = coursRepository;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Cours> getCoursById(Long id) {
        return coursRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Cours> getCoursByCode(String code) {
        return coursRepository.findByCode(code);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Cours> getCoursByFormateurId(Long formateurId) {
        return coursRepository.findByFormateurId(formateurId);
    }
    
    @Override
    public Cours saveCours(Cours cours) {
        if (coursRepository.existsByCode(cours.getCode())) {
            throw new IllegalArgumentException("Un cours avec ce code existe déjà");
        }
        return coursRepository.save(cours);
    }
    
    @Override
    public Cours updateCours(Long id, Cours cours) {
        return coursRepository.findById(id)
            .map(existingCours -> {
                existingCours.setCode(cours.getCode());
                existingCours.setTitre(cours.getTitre());
                existingCours.setDescription(cours.getDescription());
                existingCours.setFormateur(cours.getFormateur());
                return coursRepository.save(existingCours);
            })
            .orElseThrow(() -> new IllegalArgumentException("Cours non trouvé avec l'ID: " + id));
    }
    
    @Override
    public void deleteCours(Long id) {
        if (!coursRepository.existsById(id)) {
            throw new IllegalArgumentException("Cours non trouvé avec l'ID: " + id);
        }
        coursRepository.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByCode(String code) {
        return coursRepository.existsByCode(code);
    }
}
