-- Base de datos para la práctica "Biblioteca DAW"
-- Importar en phpMyAdmin (pestaña Importar) o pegar en la pestaña SQL.

CREATE DATABASE IF NOT EXISTS `biblioteca` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `biblioteca`;

DROP TABLE IF EXISTS `prestamos`;
DROP TABLE IF EXISTS `libros`;

CREATE TABLE `libros` (
  `idLibro` int(11) NOT NULL AUTO_INCREMENT,
  `titulo` varchar(150) NOT NULL,
  `autor` varchar(100) NOT NULL,
  `genero` varchar(50) NOT NULL,
  `ejemplares` int(11) NOT NULL DEFAULT 0,
  PRIMARY KEY (`idLibro`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `prestamos` (
  `idPrestamo` int(11) NOT NULL AUTO_INCREMENT,
  `idLibro` int(11) NOT NULL,
  `nombreSocio` varchar(100) NOT NULL,
  `fechaPrestamo` date NOT NULL,
  `devuelto` tinyint(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (`idPrestamo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

INSERT INTO `libros` (`titulo`, `autor`, `genero`, `ejemplares`) VALUES
('Cien años de soledad',        'Gabriel García Márquez', 'Novela',     3),
('El Quijote',                  'Miguel de Cervantes',    'Clásico',    2),
('La sombra del viento',        'Carlos Ruiz Zafón',      'Novela',     0),
('Sapiens',                     'Yuval Noah Harari',      'Ensayo',     4),
('Harry Potter y la piedra filosofal', 'J. K. Rowling',   'Fantasía',   1),
('El nombre del viento',        'Patrick Rothfuss',       'Fantasía',   2),
('Clean Code',                  'Robert C. Martin',       'Informática',1),
('Patria',                      'Fernando Aramburu',      'Novela',     0);

INSERT INTO `prestamos` (`idLibro`, `nombreSocio`, `fechaPrestamo`, `devuelto`) VALUES
(1, 'Lucía Romero',  '2026-11-10', 1),
(3, 'Javier Martín', '2026-11-15', 0),
(5, 'Ana Torres',    '2026-11-20', 0),
(8, 'Pedro Gil',     '2026-11-22', 0),
(2, 'Lucía Romero',  '2026-11-25', 1);
