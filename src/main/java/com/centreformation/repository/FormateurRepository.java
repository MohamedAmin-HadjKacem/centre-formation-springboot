package com.centreformation.repository;

import com.centreformation.entity.Formateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormateurRepository extends JpaRepository<Formateur, Long> {
    
    Optional<Formateur> findByEmail(String email);
    
    List<Formateur> findBySpecialiteId(Long specialiteId);
    
    boolean existsByEmail(String email);
}
