-- Enable the crypto extension if you are on an older Postgres version (optional for Postgres 13+)
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- 1. Table Filiere
CREATE TABLE IF NOT EXISTS filiere(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code VARCHAR(50) NOT NULL UNIQUE,
    nom VARCHAR(100) NOT NULL,
    description TEXT
);

-- 2. Table Cours
CREATE TABLE IF NOT EXISTS cours (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code VARCHAR(50) NOT NULL UNIQUE,
    intitule VARCHAR(100) NOT NULL,
    description TEXT
);

-- 3. Table Eleve (Etudiant)
CREATE TABLE IF NOT EXISTS eleve (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    matricule VARCHAR(50) NOT NULL UNIQUE,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    email VARCHAR(100),
    filiere_id UUID NOT NULL,
    CONSTRAINT fk_eleve_filiere FOREIGN KEY (filiere_id) REFERENCES filiere(id)
);

-- 4. Table DossierAdministratif
-- One-to-One relation with Eleve (eleve_id must be UNIQUE)
CREATE TABLE IF NOT EXISTS dossier_administratif (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    numero_inscription VARCHAR(50) NOT NULL UNIQUE,
    date_creation DATE DEFAULT CURRENT_DATE,
    eleve_id UUID NOT NULL UNIQUE,
    CONSTRAINT fk_dossier_eleve FOREIGN KEY (eleve_id) REFERENCES eleve(id) ON DELETE CASCADE
);

-- 5. Association: Filiere - Cours (Many-to-Many)
CREATE TABLE IF NOT EXISTS filiere_cours (
    filiere_id UUID NOT NULL,
    cours_id UUID NOT NULL,
    PRIMARY KEY (filiere_id, cours_id),
    CONSTRAINT fk_fc_filiere FOREIGN KEY (filiere_id) REFERENCES filiere(id) ON DELETE CASCADE,
    CONSTRAINT fk_fc_cours FOREIGN KEY (cours_id) REFERENCES cours(id) ON DELETE CASCADE
);

-- 6. Association: Eleve - Cours (Many-to-Many)
-- Represents student enrollment
CREATE TABLE IF NOT EXISTS eleve_cours (
    eleve_id UUID NOT NULL,
    cours_id UUID NOT NULL,
    PRIMARY KEY (eleve_id, cours_id),
    CONSTRAINT fk_ec_eleve FOREIGN KEY (eleve_id) REFERENCES eleve(id) ON DELETE CASCADE,
    CONSTRAINT fk_ec_cours FOREIGN KEY (cours_id) REFERENCES cours(id) ON DELETE CASCADE
);