DROP TABLE IF EXISTS auto;
CREATE TABLE IF NOT EXISTS auto (
    idAuto BIGINT AUTO_INCREMENT PRIMARY KEY,
    targa VARCHAR(10),
    marca VARCHAR(50),
    modello VARCHAR(50),
    data_immatricolazione DATE,
    data_inserimento DATE
    );