package com.centreformation.service;

import com.centreformation.entity.Groupe;
import com.centreformation.repository.GroupeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class GroupeService {
    
    private final GroupeRepository groupeRepository;
    
    public GroupeService(GroupeRepository groupeRepository) {
        this.groupeRepository = groupeRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Groupe> getAllGroupes() {
        return groupeRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<Groupe> getGroupeById(Long id) {
        return groupeRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<Groupe> getGroupeByNom(String nom) {
        return groupeRepository.findByNom(nom);
    }
    
    public Groupe saveGroupe(Groupe groupe) {
        if (groupeRepository.existsByNom(groupe.getNom())) {
            throw new IllegalArgumentException("Un groupe avec ce nom existe déjà");
        }
        return groupeRepository.save(groupe);
    }
    
    public Groupe updateGroupe(Long id, Groupe groupe) {
        return groupeRepository.findById(id)
            .map(existingGroupe -> {
                existingGroupe.setNom(groupe.getNom());
                return groupeRepository.save(existingGroupe);
            })
            .orElseThrow(() -> new IllegalArgumentException("Groupe non trouvé avec l'ID: " + id));
    }
    
    public void deleteGroupe(Long id) {
        if (!groupeRepository.existsById(id)) {
            throw new IllegalArgumentException("Groupe non trouvé avec l'ID: " + id);
        }
        groupeRepository.deleteById(id);
    }
}
