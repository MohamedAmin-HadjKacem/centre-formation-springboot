package com.centreformation.service;

import com.centreformation.entity.Formateur;
import com.centreformation.repository.FormateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FormateurServiceImpl implements FormateurService {
    
    private final FormateurRepository formateurRepository;
    
    public FormateurServiceImpl(FormateurRepository formateurRepository) {
        this.formateurRepository = formateurRepository;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Formateur> getAllFormateurs() {
        return formateurRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Formateur> getFormateurById(Long id) {
        return formateurRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Formateur> getFormateursBySpecialiteId(Long specialiteId) {
        return formateurRepository.findBySpecialiteId(specialiteId);
    }
    
    @Override
    public Formateur saveFormateur(Formateur formateur) {
        if (formateurRepository.existsByEmail(formateur.getEmail())) {
            throw new IllegalArgumentException("Un formateur avec cet email existe déjà");
        }
        return formateurRepository.save(formateur);
    }
    
    @Override
    public Formateur updateFormateur(Long id, Formateur formateur) {
        return formateurRepository.findById(id)
            .map(existingFormateur -> {
                existingFormateur.setNom(formateur.getNom());
                existingFormateur.setEmail(formateur.getEmail());
                existingFormateur.setSpecialite(formateur.getSpecialite());
                return formateurRepository.save(existingFormateur);
            })
            .orElseThrow(() -> new IllegalArgumentException("Formateur non trouvé avec l'ID: " + id));
    }
    
    @Override
    public void deleteFormateur(Long id) {
        if (!formateurRepository.existsById(id)) {
            throw new IllegalArgumentException("Formateur non trouvé avec l'ID: " + id);
        }
        formateurRepository.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return formateurRepository.existsByEmail(email);
    }
}
