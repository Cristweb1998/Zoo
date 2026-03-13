create database Zoo;

use zoo;

--  Creazione tabella animali
CREATE TABLE animali (
    id_animale INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    peso DOUBLE,
    data_di_nascita DATE,
    id_specie INT,
    FOREIGN KEY (id_specie) REFERENCES specie(id_specie)
);

--  Creazione tabella specie
CREATE TABLE specie (
    id_specie INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    habitat VARCHAR(100)
);
-- Popolare la tabella specie 
INSERT INTO specie (id_specie, nome, habitat) VALUES
(1, 'Leone', 'Savana'),
(2, 'Elefante', 'Savana'),
(3, 'Coccodrillo', 'Fiume'),
(4, 'pantera', 'Giungla');

-- Popolare la tabella animali 
INSERT INTO animali (id_animale, nome, peso, data_di_nascita, id_specie)
VALUES 
(1, 'Simba', 23.53, '1992-03-12', 1),
(2, 'Dumbo', 100.80, '1815-11-01', 2),
(3, 'fraligator', 15.60, '2001-09-22', 3),
(4, 'Baghera' , 10.70, '2003-02-15',4)


