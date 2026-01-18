package com.centreformation.service;

import com.centreformation.entity.Specialite;
import com.centreformation.repository.SpecialiteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SpecialiteService {
    
    private final SpecialiteRepository specialiteRepository;
    
    public SpecialiteService(SpecialiteRepository specialiteRepository) {
        this.specialiteRepository = specialiteRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Specialite> getAllSpecialites() {
        return specialiteRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<Specialite> getSpecialiteById(Long id) {
        return specialiteRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<Specialite> getSpecialiteByNom(String nom) {
        return specialiteRepository.findByNom(nom);
    }
    
    public Specialite saveSpecialite(Specialite specialite) {
        if (specialiteRepository.existsByNom(specialite.getNom())) {
            throw new IllegalArgumentException("Une spécialité avec ce nom existe déjà");
        }
        return specialiteRepository.save(specialite);
    }
    
    public Specialite updateSpecialite(Long id, Specialite specialite) {
        return specialiteRepository.findById(id)
            .map(existingSpecialite -> {
                existingSpecialite.setNom(specialite.getNom());
                return specialiteRepository.save(existingSpecialite);
            })
            .orElseThrow(() -> new IllegalArgumentException("Spécialité non trouvée avec l'ID: " + id));
    }
    
    public void deleteSpecialite(Long id) {
        if (!specialiteRepository.existsById(id)) {
            throw new IllegalArgumentException("Spécialité non trouvée avec l'ID: " + id);
        }
        specialiteRepository.deleteById(id);
    }
}
