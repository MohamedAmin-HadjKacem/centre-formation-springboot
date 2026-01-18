package com.centreformation.repository;

import com.centreformation.entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    
    Optional<Cours> findByCode(String code);
    
    List<Cours> findByFormateurId(Long formateurId);
    
    boolean existsByCode(String code);
}
