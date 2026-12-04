-- Base de datos para la práctica "Inmobiliaria DAW"
-- Importar en phpMyAdmin (pestaña Importar) o pegar en la pestaña SQL.

CREATE DATABASE IF NOT EXISTS `inmobiliaria` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `inmobiliaria`;

DROP TABLE IF EXISTS `viviendas`;
CREATE TABLE `viviendas` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `tipo` varchar(100) NOT NULL,
  `direccion` varchar(250) NOT NULL,
  `cp` varchar(5) NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

INSERT INTO `viviendas` (`tipo`, `direccion`, `cp`, `precio`) VALUES
('Piso',  'C/ Feria 12, 3ºB',            '41003', 125000.50),
('Piso',  'Avda. de la Constitución 8',  '41004', 210000.00),
('Casa',  'C/ Betis 45',                 '41010', 340000.00),
('Ático', 'C/ Sierpes 20, 5º',           '41004', 289900.00),
('Local', 'C/ San Jacinto 101',          '41010',  95000.00),
('Piso',  'C/ Luis Montoto 66, 1ºA',     '41018',  99500.75),
('Casa',  'C/ Real 3, Camas',            '41900', 178000.00),
('Local', 'Avda. Kansas City 15',        '41007', 150000.00),
('Ático', 'C/ Asunción 30, 7º',          '41011', 199000.00),
('Piso',  'C/ Torneo 2, 2ºC',            '41002', 230500.00);
