package com.centreformation.service;

import com.centreformation.entity.Inscription;
import com.centreformation.repository.InscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InscriptionService {
    
    private final InscriptionRepository inscriptionRepository;
    
    public InscriptionService(InscriptionRepository inscriptionRepository) {
        this.inscriptionRepository = inscriptionRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Inscription> getAllInscriptions() {
        return inscriptionRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<Inscription> getInscriptionById(Long id) {
        return inscriptionRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public List<Inscription> getInscriptionsByEtudiantId(Long etudiantId) {
        return inscriptionRepository.findByEtudiantId(etudiantId);
    }
    
    @Transactional(readOnly = true)
    public List<Inscription> getInscriptionsByCoursId(Long coursId) {
        return inscriptionRepository.findByCoursId(coursId);
    }
    
    public Inscription saveInscription(Inscription inscription) {
        if (inscriptionRepository.existsByEtudiantIdAndCoursId(
                inscription.getEtudiant().getId(), 
                inscription.getCours().getId())) {
            throw new IllegalArgumentException("L'étudiant est déjà inscrit à ce cours");
        }
        return inscriptionRepository.save(inscription);
    }
    
    public void deleteInscription(Long id) {
        if (!inscriptionRepository.existsById(id)) {
            throw new IllegalArgumentException("Inscription non trouvée avec l'ID: " + id);
        }
        inscriptionRepository.deleteById(id);
    }
}
