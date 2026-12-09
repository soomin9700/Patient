CREATE database Patient;

CREATE USER patient WITH PASSWORD 'patient';

GRANT CONNECT ON DATABASE Patient TO patient;

GRANT USAGE ON SCHEMA public TO patient;

CREATE TABLE Patient (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50),
    date_naissance DATE ,
    sexe ENUM('M', 'F'),
    adresse VARCHAR(50),
    etat_civil VARCHAR(50)

);
