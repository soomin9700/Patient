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


INSERT INTO Patient (nom, prenom, date_naissance, sexe, adresse, etat_civil)
VALUES
('Rakoto', 'Jean', '1998-05-12', 'M', 'Antananarivo', 'Célibataire'),
('Rasoanaivo', 'Marie', '2001-09-23', 'F', 'Antsirabe', 'Célibataire'),
('Randria', 'Paul', '1985-02-14', 'M', 'Toamasina', 'Marié(e)'),
('Razafindrakoto', 'Sarah', '1995-11-30', 'F', 'Mahajanga', 'Marié(e)'),
('Andrianina', 'Michel', '1978-07-08', 'M', 'Fianarantsoa', 'Divorcé(e)'),
('Ramanantsoa', 'Julie', '2003-03-17', 'F', 'Antananarivo', 'Célibataire'),
('Rakotomalala', 'Pierre', '1990-12-05', 'M', 'Toliara', 'Marié(e)'),
('Ravelo', 'Claire', '1988-06-21', 'F', 'Antsirabe', 'Veuf(ve)'),
('Razafy', 'David', '2000-01-10', 'M', 'Antananarivo', 'Célibataire'),
('Andriamihaja', 'Nadia', '1992-08-19', 'F', 'Toamasina', 'Divorcé(e)'),
('Rajaonarison', 'Luc', '1970-04-25', 'M', 'Fianarantsoa', 'Marié(e)'),
('Rasolofoniaina', 'Emma', '1999-10-03', 'F', 'Mahajanga', 'Célibataire'),
('Randrianarisoa', 'Henri', '1965-12-11', 'M', 'Toliara', 'Veuf(ve)'),
('Rakotonirina', 'Anne', '1982-05-29', 'F', 'Antananarivo', 'Marié(e)'),
('Ratsimandresy', 'Kevin', '2005-07-16', 'M', 'Antsirabe', 'Célibataire');