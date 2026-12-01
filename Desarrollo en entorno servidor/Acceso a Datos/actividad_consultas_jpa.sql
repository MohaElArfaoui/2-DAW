-- phpMyAdmin SQL Dump
-- version 5.1.0
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 24-10-2023 a las 23:29:48
-- Versión del servidor: 10.4.19-MariaDB
-- Versión de PHP: 7.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `actividad_consultas_jpa`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `ciudad`
--

CREATE TABLE `ciudad` (
  `id` bigint(20) NOT NULL,
  `codigo` varchar(255) DEFAULT NULL,
  `descripcion` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `ciudad`
--

INSERT INTO `ciudad` (`id`, `codigo`, `descripcion`) VALUES
(1, 'CAD', 'Cádiz'),
(2, 'SEV', 'Sevilla'),
(3, 'COR', 'Córdoba'),
(4, 'ALM', 'Almería'),
(5, 'JAE', 'Jaén'),
(6, 'GRA', 'Granada'),
(7, 'MAL', 'Málaga'),
(8, 'HUE', 'Huelva');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cuenta`
--

CREATE TABLE `cuenta` (
  `id` bigint(20) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `persona` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `direccion`
--

CREATE TABLE `direccion` (
  `id` bigint(20) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `persona` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `direccion`
--

INSERT INTO `direccion` (`id`, `descripcion`, `persona`) VALUES
(37, 'AVD UTRERA 68', 5),
(38, 'CALLE MELANCOLÍA 3', 6),
(39, 'CALLE IGLESIA 2', 7),
(40, 'PLAZA AYUNTAMIENTO 1', 8),
(41, 'CALLE MARTINITO 87', 9),
(42, 'CALLE LUNERA 56', 10),
(43, 'CALLE LIMÓN 21', 10),
(44, 'CALLE PERDIDA 22', 11);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `hobby`
--

CREATE TABLE `hobby` (
  `id` bigint(20) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `hobby`
--

INSERT INTO `hobby` (`id`, `descripcion`) VALUES
(1, 'FÚTBOL'),
(2, 'BALONCESTO'),
(3, 'VIDEOJUEGOS'),
(4, 'DORMIR'),
(5, 'COMER'),
(6, 'DESCANSAR'),
(7, 'CORRER'),
(8, 'CINE');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `operador`
--

CREATE TABLE `operador` (
  `id` bigint(20) NOT NULL,
  `clave` varchar(255) DEFAULT NULL,
  `usuario` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `operador`
--

INSERT INTO `operador` (`id`, `clave`, `usuario`) VALUES
(1, 'usuario', 'usuario'),
(2, 'usuario2', 'usuario2'),
(3, 'usuario3', 'usuario3'),
(4, 'usuario4', 'usuario4'),
(5, 'usuario5', 'usuario5');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `persona`
--

CREATE TABLE `persona` (
  `id` bigint(20) NOT NULL,
  `altura` double DEFAULT NULL,
  `apellido1` varchar(255) DEFAULT NULL,
  `apellido2` varchar(255) DEFAULT NULL,
  `expediente` text DEFAULT NULL,
  `fecha_nacimiento` datetime(6) DEFAULT NULL,
  `foto` longblob DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  `peso` float DEFAULT NULL,
  `ciudad` bigint(20) NOT NULL,
  `operador` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `persona`
--

INSERT INTO `persona` (`id`, `altura`, `apellido1`, `apellido2`, `expediente`, `fecha_nacimiento`, `foto`, `nombre`, `peso`, `ciudad`, `operador`) VALUES
(5, 187, 'ROMERO', 'MORENO', NULL, '2003-10-17 23:02:53.000000', NULL, 'PEDRO', 87, 4, 1),
(6, 162, 'MARTINEZ', 'PEREZ', NULL, '1993-12-08 23:03:42.000000', NULL, 'SANTIAGO', 89, 1, 2),
(7, 156, 'MARTOS', 'GARCIA', NULL, '1976-10-08 00:00:00.000000', NULL, 'ROCIO', 56, 3, 3),
(8, 187, 'SANTOS', 'PADILLA', NULL, '2003-10-11 23:05:24.000000', NULL, 'ALEJANDRO', 76, 6, 4),
(9, 197, 'ANCIO', 'JARA', NULL, '2000-02-05 23:06:09.000000', NULL, 'LEOPOLDO', 116, 8, 5),
(10, 170, 'LUNA', 'VERMUDO', NULL, '1982-08-14 23:07:03.000000', NULL, 'ANA MARÍA', 70, 8, NULL),
(11, 150, 'MIRINDA', 'PARDO', NULL, '2016-04-12 23:07:50.000000', NULL, 'JUAN CARLOS', 30, 5, NULL),
(12, 165, 'PEREZ', 'OREJUELA', NULL, '1997-06-07 23:08:32.000000', NULL, 'MARTIN', 56, 7, NULL),
(13, 145, 'BARBAS', 'CORNEJO', NULL, '2015-11-02 23:09:19.000000', NULL, 'DIANA', 39, 2, NULL),
(14, 178, 'CAMPOS', 'VIDAL', NULL, '1992-05-24 23:10:05.000000', NULL, 'JACINTO', 89, 2, NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `rel_persona_hobby`
--

CREATE TABLE `rel_persona_hobby` (
  `persona` bigint(20) NOT NULL,
  `hobby` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `rel_persona_hobby`
--

INSERT INTO `rel_persona_hobby` (`persona`, `hobby`) VALUES
(5, 1),
(5, 2),
(6, 1),
(7, 2),
(7, 4),
(8, 4),
(8, 5),
(9, 1),
(9, 6),
(10, 3),
(10, 8),
(10, 7),
(11, 8),
(11, 1),
(12, 1);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `ciudad`
--
ALTER TABLE `ciudad`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `cuenta`
--
ALTER TABLE `cuenta`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKag1cahlodskwvvctkm8c7jxym` (`persona`);

--
-- Indices de la tabla `direccion`
--
ALTER TABLE `direccion`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKn0ylc54alpj8qgnpgtl5pf9b9` (`persona`);

--
-- Indices de la tabla `hobby`
--
ALTER TABLE `hobby`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `operador`
--
ALTER TABLE `operador`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `persona`
--
ALTER TABLE `persona`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK_2itkt7tk54iu952xts4pp5wdv` (`operador`),
  ADD KEY `FK2c9b7v6f77tlhn1gib6f60lew` (`ciudad`);

--
-- Indices de la tabla `rel_persona_hobby`
--
ALTER TABLE `rel_persona_hobby`
  ADD KEY `FKropul5q75ofktbmjo6vqckg3e` (`hobby`),
  ADD KEY `FKlk6auqgh0u2v0b37wswk30726` (`persona`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `ciudad`
--
ALTER TABLE `ciudad`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `cuenta`
--
ALTER TABLE `cuenta`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `direccion`
--
ALTER TABLE `direccion`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=45;

--
-- AUTO_INCREMENT de la tabla `hobby`
--
ALTER TABLE `hobby`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `operador`
--
ALTER TABLE `operador`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `persona`
--
ALTER TABLE `persona`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `cuenta`
--
ALTER TABLE `cuenta`
  ADD CONSTRAINT `FKag1cahlodskwvvctkm8c7jxym` FOREIGN KEY (`persona`) REFERENCES `persona` (`id`);

--
-- Filtros para la tabla `direccion`
--
ALTER TABLE `direccion`
  ADD CONSTRAINT `FKn0ylc54alpj8qgnpgtl5pf9b9` FOREIGN KEY (`persona`) REFERENCES `persona` (`id`);

--
-- Filtros para la tabla `persona`
--
ALTER TABLE `persona`
  ADD CONSTRAINT `FK2c9b7v6f77tlhn1gib6f60lew` FOREIGN KEY (`ciudad`) REFERENCES `ciudad` (`id`),
  ADD CONSTRAINT `FK6syp8bc9dw896usf4mj5wplyi` FOREIGN KEY (`operador`) REFERENCES `operador` (`id`);

--
-- Filtros para la tabla `rel_persona_hobby`
--
ALTER TABLE `rel_persona_hobby`
  ADD CONSTRAINT `FKlk6auqgh0u2v0b37wswk30726` FOREIGN KEY (`persona`) REFERENCES `persona` (`id`),
  ADD CONSTRAINT `FKropul5q75ofktbmjo6vqckg3e` FOREIGN KEY (`hobby`) REFERENCES `hobby` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
