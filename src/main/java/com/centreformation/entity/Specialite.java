package com.centreformation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "specialites")
public class Specialite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de la spécialité est obligatoire")
    @Column(nullable = false, unique = true)
    private String nom;

    // Relation OneToMany avec Formateurs
    @OneToMany(mappedBy = "specialite", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Formateur> formateurs = new ArrayList<>();

    public Specialite() {}

    public Specialite(String nom) {
        this.nom = nom;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public List<Formateur> getFormateurs() { return formateurs; }
    public void setFormateurs(List<Formateur> formateurs) { this.formateurs = formateurs; }
}
