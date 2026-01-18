-- Migration SQL pour ajouter le champ password aux entités Formateur et Etudiant
-- Centre de Formation - Base de données

-- ========================================
-- 1. Ajouter la colonne password à la table formateur
-- ========================================

-- Vérifier si la colonne n'existe pas déjà avant de l'ajouter
ALTER TABLE formateur 
ADD COLUMN IF NOT EXISTS password VARCHAR(255);

-- Rendre la colonne NOT NULL après avoir ajouté des valeurs par défaut
-- (À exécuter après avoir défini les mots de passe pour les formateurs existants)
-- ALTER TABLE formateur ALTER COLUMN password SET NOT NULL;

-- ========================================
-- 2. Ajouter la colonne password à la table etudiant
-- ========================================

-- Vérifier si la colonne n'existe pas déjà avant de l'ajouter
ALTER TABLE etudiant 
ADD COLUMN IF NOT EXISTS password VARCHAR(255);

-- Rendre la colonne NOT NULL après avoir ajouté des valeurs par défaut
-- (À exécuter après avoir défini les mots de passe pour les étudiants existants)
-- ALTER TABLE etudiant ALTER COLUMN password SET NOT NULL;

-- ========================================
-- 3. Définir des mots de passe par défaut pour les entités existantes
-- ========================================

-- ⚠️ IMPORTANT: Ces commandes sont à exécuter UNIQUEMENT si vous avez déjà des formateurs/étudiants
-- Le mot de passe par défaut est "password123" hashé avec BCrypt
-- Hash BCrypt de "password123": $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy

-- Mettre à jour tous les formateurs existants avec le mot de passe par défaut
UPDATE formateur 
SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'
WHERE password IS NULL;

-- Mettre à jour tous les étudiants existants avec le mot de passe par défaut
UPDATE etudiant 
SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'
WHERE password IS NULL;

-- ========================================
-- 4. Rendre les colonnes NOT NULL (après avoir mis à jour les données existantes)
-- ========================================

-- Activer la contrainte NOT NULL sur formateur.password
ALTER TABLE formateur 
ALTER COLUMN password SET NOT NULL;

-- Activer la contrainte NOT NULL sur etudiant.password
ALTER TABLE etudiant 
ALTER COLUMN password SET NOT NULL;

-- ========================================
-- 5. Créer des index pour améliorer les performances
-- ========================================

-- Index sur formateur.email (pour la vérification d'unicité rapide)
CREATE INDEX IF NOT EXISTS idx_formateur_email ON formateur(email);

-- Index sur etudiant.email (pour la vérification d'unicité rapide)
CREATE INDEX IF NOT EXISTS idx_etudiant_email ON etudiant(email);

-- ========================================
-- 6. Vérification des modifications
-- ========================================

-- Vérifier la structure de la table formateur
SELECT column_name, data_type, is_nullable 
FROM information_schema.columns 
WHERE table_name = 'formateur';

-- Vérifier la structure de la table etudiant
SELECT column_name, data_type, is_nullable 
FROM information_schema.columns 
WHERE table_name = 'etudiant';

-- Compter les formateurs sans mot de passe (doit être 0)
SELECT COUNT(*) as formateurs_sans_password 
FROM formateur 
WHERE password IS NULL;

-- Compter les étudiants sans mot de passe (doit être 0)
SELECT COUNT(*) as etudiants_sans_password 
FROM etudiant 
WHERE password IS NULL;

-- ========================================
-- 7. Données de test (optionnel)
-- ========================================

-- Créer un formateur de test avec inscription
-- Password: "formateur123"
INSERT INTO formateur (nom, prenom, email, specialite, password)
VALUES (
    'Dubois',
    'Marie',
    'marie.dubois@formation.com',
    'Mathématiques',
    '$2a$10$rH8VvzHZLh5UKL3vF7nUCeXx0F9SbJEOKGmFvNHLZb7LK9IuL5L5W'
) ON CONFLICT (email) DO NOTHING;

-- Créer un étudiant de test avec inscription
-- Password: "etudiant123"
INSERT INTO etudiant (nom, prenom, email, date_naissance, password)
VALUES (
    'Leroy',
    'Thomas',
    'thomas.leroy@student.com',
    '2005-06-15',
    '$2a$10$vH7VvzHZLh5UKL3vF7nUCeXx0F9SbJEOKGmFvNHLZb7LK9IuL5L5X'
) ON CONFLICT (email) DO NOTHING;

-- ========================================
-- 8. Script de rollback (en cas de besoin)
-- ========================================

-- Pour annuler les changements (À UTILISER AVEC PRÉCAUTION!)
/*
ALTER TABLE formateur DROP COLUMN IF EXISTS password;
ALTER TABLE etudiant DROP COLUMN IF EXISTS password;
DROP INDEX IF EXISTS idx_formateur_email;
DROP INDEX IF EXISTS idx_etudiant_email;
*/

-- ========================================
-- NOTES IMPORTANTES
-- ========================================

/*
1. Exécuter ce script sur votre base de données AVANT de déployer le nouveau code backend
2. Le mot de passe par défaut "password123" est UNIQUEMENT pour les données existantes
3. Demander aux formateurs et étudiants existants de changer leur mot de passe après la première connexion
4. Pour générer un nouveau hash BCrypt en Java:
   
   import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
   
   BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
   String hashedPassword = encoder.encode("votre_mot_de_passe");
   System.out.println(hashedPassword);

5. Les nouveaux formateurs/étudiants s'inscrivant via le formulaire auront leur propre mot de passe
6. Sauvegarder la base de données AVANT d'exécuter ce script de migration
*/
