package com.centreformation.service;

import com.centreformation.entity.Etudiant;
import com.centreformation.repository.EtudiantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EtudiantServiceImpl implements EtudiantService {
    
    private final EtudiantRepository etudiantRepository;
    
    public EtudiantServiceImpl(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Etudiant> getEtudiantById(Long id) {
        return etudiantRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Etudiant> getEtudiantByMatricule(String matricule) {
        return etudiantRepository.findByMatricule(matricule);
    }
    
    @Override
    public Etudiant saveEtudiant(Etudiant etudiant) {
        if (etudiantRepository.existsByMatricule(etudiant.getMatricule())) {
            throw new IllegalArgumentException("Un étudiant avec ce matricule existe déjà");
        }
        if (etudiantRepository.existsByEmail(etudiant.getEmail())) {
            throw new IllegalArgumentException("Un étudiant avec cet email existe déjà");
        }
        return etudiantRepository.save(etudiant);
    }
    
    @Override
    public Etudiant updateEtudiant(Long id, Etudiant etudiant) {
        return etudiantRepository.findById(id)
            .map(existingEtudiant -> {
                existingEtudiant.setMatricule(etudiant.getMatricule());
                existingEtudiant.setNom(etudiant.getNom());
                existingEtudiant.setPrenom(etudiant.getPrenom());
                existingEtudiant.setEmail(etudiant.getEmail());
                existingEtudiant.setDateInscription(etudiant.getDateInscription());
                existingEtudiant.setGroupe(etudiant.getGroupe());
                return etudiantRepository.save(existingEtudiant);
            })
            .orElseThrow(() -> new IllegalArgumentException("Étudiant non trouvé avec l'ID: " + id));
    }
    
    @Override
    public void deleteEtudiant(Long id) {
        if (!etudiantRepository.existsById(id)) {
            throw new IllegalArgumentException("Étudiant non trouvé avec l'ID: " + id);
        }
        etudiantRepository.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByMatricule(String matricule) {
        return etudiantRepository.existsByMatricule(matricule);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return etudiantRepository.existsByEmail(email);
    }
}
