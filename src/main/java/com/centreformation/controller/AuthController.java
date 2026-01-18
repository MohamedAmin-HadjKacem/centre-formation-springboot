package com.centreformation.controller;

import com.centreformation.dto.AuthResponse;
import com.centreformation.dto.LoginRequest;
import com.centreformation.dto.RegisterRequest;
import com.centreformation.entity.Etudiant;
import com.centreformation.entity.Formateur;
import com.centreformation.entity.Specialite;
import com.centreformation.entity.User;
import com.centreformation.repository.EtudiantRepository;
import com.centreformation.repository.FormateurRepository;
import com.centreformation.repository.SpecialiteRepository;
import com.centreformation.repository.UserRepository;
import com.centreformation.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private EtudiantRepository etudiantRepository;
    
    @Autowired
    private FormateurRepository formateurRepository;

    @Autowired
    private SpecialiteRepository specialiteRepository;
    
    @Autowired
    private JwtService jwtService;
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(loginRequest.getUsername());
            
            if (userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createErrorResponse("Nom d'utilisateur ou mot de passe incorrect"));
            }
            
            User user = userOpt.get();
            
            if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createErrorResponse("Nom d'utilisateur ou mot de passe incorrect"));
            }
            
            String token = jwtService.generateToken(user.getUsername(), user.getRole(), user.getId());
            
            // Récupérer les informations complètes
            String nom = "";
            String prenom = "";
            Long etudiantId = null;
            Long formateurId = null;
            
            if ("ETUDIANT".equals(user.getRole())) {
                Optional<Etudiant> etudiant = etudiantRepository.findById(user.getEntityId());
                if (etudiant.isPresent()) {
                    nom = etudiant.get().getNom();
                    prenom = etudiant.get().getPrenom();
                    etudiantId = etudiant.get().getId();
                }
            } else if ("FORMATEUR".equals(user.getRole())) {
                Optional<Formateur> formateur = formateurRepository.findById(user.getEntityId());
                if (formateur.isPresent()) {
                    nom = formateur.get().getNom();
                    prenom = formateur.get().getPrenom();
                    formateurId = formateur.get().getId();
                }
            }
            
            AuthResponse response = new AuthResponse(
                token,
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                nom,
                prenom,
                formateurId,
                etudiantId
            );
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("Erreur lors de la connexion: " + e.getMessage()));
        }
    }
    
    @PostMapping("/register")
    @Transactional
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        System.out.println("=== REGISTER REQUEST RECEIVED ===");
        System.out.println("Username: " + registerRequest.getUsername());
        System.out.println("Email: " + registerRequest.getEmail());
        System.out.println("Role: " + registerRequest.getRole());
        
        try {
            if (registerRequest.getConfirmPassword() != null
                && !registerRequest.getConfirmPassword().equals(registerRequest.getPassword())) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("Les mots de passe ne correspondent pas"));
            }
            // Validation du rôle
            if (!"ETUDIANT".equals(registerRequest.getRole()) && !"FORMATEUR".equals(registerRequest.getRole())) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("Le rôle doit être ETUDIANT ou FORMATEUR"));
            }
            
            // Vérifier si l'utilisateur existe déjà
            if (userRepository.existsByUsername(registerRequest.getUsername())) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("Ce nom d'utilisateur est déjà utilisé"));
            }
            
            if (userRepository.existsByEmail(registerRequest.getEmail())) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("Cet email est déjà utilisé"));
            }
            
            String hashedPassword = passwordEncoder.encode(registerRequest.getPassword());
            Long entityId = null;
            
            if ("ETUDIANT".equals(registerRequest.getRole())) {
                // Validation spécifique étudiant
                if (registerRequest.getDateNaissance() == null) {
                    return ResponseEntity.badRequest()
                        .body(createErrorResponse("La date de naissance est obligatoire pour un étudiant"));
                }
                
                // Vérifier l'âge minimum (16 ans)
                LocalDate now = LocalDate.now();
                int age = Period.between(registerRequest.getDateNaissance(), now).getYears();
                if (age < 16) {
                    return ResponseEntity.badRequest()
                        .body(createErrorResponse("Vous devez avoir au moins 16 ans pour vous inscrire"));
                }
                
                // Créer l'étudiant
                System.out.println("Creating ETUDIANT...");
                Etudiant etudiant = new Etudiant();
                etudiant.setMatricule(generateMatricule("ETU"));
                etudiant.setNom(registerRequest.getNom());
                etudiant.setPrenom(registerRequest.getPrenom());
                etudiant.setEmail(registerRequest.getEmail());
                etudiant.setDateNaissance(registerRequest.getDateNaissance());
                etudiant.setDateInscription(LocalDate.now());
                etudiant.setPassword(hashedPassword);
                
                etudiant = etudiantRepository.save(etudiant);
                entityId = etudiant.getId();
                System.out.println("ETUDIANT created with ID: " + entityId);
                
            } else if ("FORMATEUR".equals(registerRequest.getRole())) {
                // Validation spécifique formateur
                if (registerRequest.getSpecialite() == null || registerRequest.getSpecialite().trim().isEmpty()) {
                    return ResponseEntity.badRequest()
                        .body(createErrorResponse("La spécialité est obligatoire pour un formateur"));
                }
                
                // Créer le formateur
                System.out.println("Creating FORMATEUR...");
                Formateur formateur = new Formateur();
                formateur.setMatricule(generateMatricule("FOR"));
                formateur.setNom(registerRequest.getNom());
                formateur.setPrenom(registerRequest.getPrenom());
                formateur.setEmail(registerRequest.getEmail());
                String specialiteNom = registerRequest.getSpecialite().trim();
                formateur.setSpecialiteNom(specialiteNom);
                Specialite specialite = specialiteRepository.findByNom(specialiteNom).orElse(null);
                if (specialite == null) {
                    return ResponseEntity.badRequest()
                        .body(createErrorResponse("Spécialité inconnue"));
                }
                formateur.setSpecialite(specialite);
                formateur.setPassword(hashedPassword);
                
                formateur = formateurRepository.save(formateur);
                entityId = formateur.getId();
                System.out.println("FORMATEUR created with ID: " + entityId);
            }
            
            // Créer l'utilisateur
            System.out.println("Creating USER with entityId: " + entityId);
            User user = new User(
                registerRequest.getUsername(),
                hashedPassword,
                registerRequest.getEmail(),
                registerRequest.getRole(),
                entityId
            );
            
            user = userRepository.save(user);
            System.out.println("USER created with ID: " + user.getId());
            
            // Générer le token
            String token = jwtService.generateToken(user.getUsername(), user.getRole(), user.getId());
            System.out.println("JWT token generated");
            
            Long etudiantId = "ETUDIANT".equals(registerRequest.getRole()) ? entityId : null;
            Long formateurId = "FORMATEUR".equals(registerRequest.getRole()) ? entityId : null;

            AuthResponse response = new AuthResponse(
                token,
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                registerRequest.getNom(),
                registerRequest.getPrenom(),
                formateurId,
                etudiantId
            );
            
            System.out.println("=== REGISTRATION SUCCESS ===");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            System.err.println("=== REGISTRATION ERROR ===");
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("Erreur lors de l'inscription: " + e.getMessage()));
        }
    }
    
    private String generateMatricule(String prefix) {
        return prefix + System.currentTimeMillis();
    }
    
    private Map<String, String> createErrorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return error;
    }
}
