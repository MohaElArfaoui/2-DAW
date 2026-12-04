-- Base de datos para la práctica "Tareas DAW"
-- Importar en phpMyAdmin (pestaña Importar) o pegar en la pestaña SQL.

CREATE DATABASE IF NOT EXISTS `tareas` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `tareas`;

DROP TABLE IF EXISTS `tareas`;
CREATE TABLE `tareas` (
  `idTarea` int(11) NOT NULL AUTO_INCREMENT,
  `titulo` varchar(150) NOT NULL,
  `prioridad` varchar(10) NOT NULL,
  `fechaLimite` date NOT NULL,
  `completada` tinyint(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (`idTarea`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

INSERT INTO `tareas` (`titulo`, `prioridad`, `fechaLimite`, `completada`) VALUES
('Entregar la práctica de DWEC',      'Alta',  '2026-12-05', 0),
('Estudiar para el Sprint Review 5',  'Alta',  '2026-12-10', 0),
('Repasar la chuleta de fetch',       'Media', '2026-12-03', 1),
('Pasar el seguro del coche',         'Media', '2027-01-20', 0),
('Comprar folios para la impresora',  'Baja',  '2026-12-01', 1),
('Ordenar la carpeta de 2º DAW',      'Baja',  '2026-12-15', 0);
