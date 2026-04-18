CREATE DATABASE "calendariofestivos"

CREATE Table tipo(
    Id SERIAL PRIMARY KEY,
    tipo VARCHAR(50) NOT NULL
)

CREATE calendario(
    id SERIAl PRIMARY KEY,
    fecha DATE NOT NULL,
    descripcion VARCHAR(50) NOT NULL ,
    tipo INT NOT NULL, 
    CONSTRAINT fkCalendario_Tipo FOREIGN KEY (idtipo) REFERENCES tipo(Id)
)

INSERT INTO tipo(Id, tipo) VALUES
(1, 'Día laboral'),
(2, 'Fin de Semana'),
(3, 'Diá festivo');