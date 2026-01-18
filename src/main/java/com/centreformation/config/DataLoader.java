package com.centreformation.config;

import com.centreformation.entity.*;
import com.centreformation.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {
    
    private final SpecialiteRepository specialiteRepository;
    private final GroupeRepository groupeRepository;
    private final FormateurRepository formateurRepository;
    private final EtudiantRepository etudiantRepository;
    private final CoursRepository coursRepository;
    private final InscriptionRepository inscriptionRepository;
    private final NoteRepository noteRepository;
    
    public DataLoader(SpecialiteRepository specialiteRepository,
                     GroupeRepository groupeRepository,
                     FormateurRepository formateurRepository,
                     EtudiantRepository etudiantRepository,
                     CoursRepository coursRepository,
                     InscriptionRepository inscriptionRepository,
                     NoteRepository noteRepository) {
        this.specialiteRepository = specialiteRepository;
        this.groupeRepository = groupeRepository;
        this.formateurRepository = formateurRepository;
        this.etudiantRepository = etudiantRepository;
        this.coursRepository = coursRepository;
        this.inscriptionRepository = inscriptionRepository;
        this.noteRepository = noteRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Ne charger les données que si la base est vide
        if (specialiteRepository.count() == 0) {
            loadData();
        }
    }
    
    private void loadData() {
        // 1. Créer les spécialités
        Specialite informatique = specialiteRepository.save(new Specialite("Informatique"));
        Specialite mathematiques = specialiteRepository.save(new Specialite("Mathématiques"));
        Specialite gestionEntreprise = specialiteRepository.save(new Specialite("Gestion d'Entreprise"));
        
        // 2. Créer les groupes
        Groupe groupe1 = groupeRepository.save(new Groupe("Groupe A"));
        Groupe groupe2 = groupeRepository.save(new Groupe("Groupe B"));
        Groupe groupe3 = groupeRepository.save(new Groupe("Groupe C"));
        
        // 3. Créer les formateurs
        Formateur formateur1 = new Formateur();
        formateur1.setMatricule("FOR001");
        formateur1.setNom("Dupont");
        formateur1.setPrenom("Jean");
        formateur1.setEmail("dupont@centreformation.com");
        formateur1.setSpecialite(informatique);
        formateur1.setSpecialiteNom("Informatique");
        formateur1 = formateurRepository.save(formateur1);
        
        Formateur formateur2 = new Formateur();
        formateur2.setMatricule("FOR002");
        formateur2.setNom("Martin");
        formateur2.setPrenom("Sophie");
        formateur2.setEmail("martin@centreformation.com");
        formateur2.setSpecialite(mathematiques);
        formateur2.setSpecialiteNom("Mathématiques");
        formateur2 = formateurRepository.save(formateur2);
        
        Formateur formateur3 = new Formateur();
        formateur3.setMatricule("FOR003");
        formateur3.setNom("Bernard");
        formateur3.setPrenom("Luc");
        formateur3.setEmail("bernard@centreformation.com");
        formateur3.setSpecialite(gestionEntreprise);
        formateur3.setSpecialiteNom("Gestion d'Entreprise");
        formateur3 = formateurRepository.save(formateur3);
        
        // 4. Créer les cours
        Cours java = coursRepository.save(
            new Cours("JAVA101", "Programmation Java", "Introduction à la programmation Java", formateur1));
        Cours springBoot = coursRepository.save(
            new Cours("SPR101", "Spring Boot", "Développement d'applications avec Spring Boot", formateur1));
        Cours algebre = coursRepository.save(
            new Cours("ALG101", "Algèbre Linéaire", "Concepts fondamentaux de l'algèbre", formateur2));
        Cours statistiques = coursRepository.save(
            new Cours("STAT101", "Statistiques", "Introduction aux statistiques", formateur2));
        Cours management = coursRepository.save(
            new Cours("MGT101", "Management", "Principes de base du management", formateur3));
        
        // 5. Créer les étudiants
        Etudiant etudiant1 = new Etudiant("ETU001", "Durand", "Pierre", "pierre.durand@email.com", LocalDate.of(2024, 9, 1), groupe1);
        etudiant1.setDateNaissance(LocalDate.of(2005, 3, 15));
        etudiant1 = etudiantRepository.save(etudiant1);
        
        Etudiant etudiant2 = new Etudiant("ETU002", "Lefevre", "Marie", "marie.lefevre@email.com", LocalDate.of(2024, 9, 1), groupe1);
        etudiant2.setDateNaissance(LocalDate.of(2006, 7, 22));
        etudiant2 = etudiantRepository.save(etudiant2);
        
        Etudiant etudiant3 = new Etudiant("ETU003", "Moreau", "Sophie", "sophie.moreau@email.com", LocalDate.of(2024, 9, 1), groupe2);
        etudiant3.setDateNaissance(LocalDate.of(2005, 11, 8));
        etudiant3 = etudiantRepository.save(etudiant3);
        
        Etudiant etudiant4 = new Etudiant("ETU004", "Simon", "Thomas", "thomas.simon@email.com", LocalDate.of(2024, 9, 1), groupe2);
        etudiant4.setDateNaissance(LocalDate.of(2006, 1, 30));
        etudiant4 = etudiantRepository.save(etudiant4);
        
        Etudiant etudiant5 = new Etudiant("ETU005", "Laurent", "Julie", "julie.laurent@email.com", LocalDate.of(2024, 9, 1), groupe3);
        etudiant5.setDateNaissance(LocalDate.of(2005, 5, 12));
        etudiant5 = etudiantRepository.save(etudiant5);
        
        // 6. Créer les inscriptions
        Inscription ins1 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant1, java));
        Inscription ins2 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant1, springBoot));
        Inscription ins3 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant2, java));
        Inscription ins4 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant2, algebre));
        Inscription ins5 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant3, springBoot));
        Inscription ins6 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant3, statistiques));
        Inscription ins7 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant4, management));
        Inscription ins8 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant4, algebre));
        Inscription ins9 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant5, java));
        Inscription ins10 = inscriptionRepository.save(new Inscription(LocalDate.of(2024, 9, 5), etudiant5, management));
        
        // 7. Créer les notes
        noteRepository.save(new Note(15.5, etudiant1, java));
        noteRepository.save(new Note(17.0, etudiant1, springBoot));
        noteRepository.save(new Note(14.0, etudiant2, java));
        noteRepository.save(new Note(16.5, etudiant2, algebre));
        noteRepository.save(new Note(18.0, etudiant3, springBoot));
        noteRepository.save(new Note(13.5, etudiant3, statistiques));
        noteRepository.save(new Note(12.0, etudiant4, management));
        noteRepository.save(new Note(15.0, etudiant4, algebre));
        noteRepository.save(new Note(16.0, etudiant5, java));
        noteRepository.save(new Note(14.5, etudiant5, management));
        
        System.out.println("=== Données initiales chargées avec succès ===");
        System.out.println("Spécialités: " + specialiteRepository.count());
        System.out.println("Groupes: " + groupeRepository.count());
        System.out.println("Formateurs: " + formateurRepository.count());
        System.out.println("Cours: " + coursRepository.count());
        System.out.println("Étudiants: " + etudiantRepository.count());
        System.out.println("Inscriptions: " + inscriptionRepository.count());
        System.out.println("Notes: " + noteRepository.count());
    }
}
