package com.centreformation.repository;

import com.centreformation.entity.Groupe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GroupeRepository extends JpaRepository<Groupe, Long> {
    
    Optional<Groupe> findByNom(String nom);
    
    boolean existsByNom(String nom);
}
