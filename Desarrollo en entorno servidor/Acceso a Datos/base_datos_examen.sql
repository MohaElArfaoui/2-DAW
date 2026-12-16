-- phpMyAdmin SQL Dump
-- version 5.1.0
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 10-12-2024 a las 01:04:57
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
-- Base de datos: `boletin_1_ejercicio_5`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `actor`
--

CREATE TABLE `actor` (
  `id` bigint(20) NOT NULL,
  `fecha_nacimiento` date NOT NULL,
  `nombre_artistico` varchar(50) NOT NULL,
  `nombre_real` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `actor`
--

INSERT INTO `actor` (`id`, `fecha_nacimiento`, `nombre_artistico`, `nombre_real`) VALUES
(1, '1980-01-15', 'Robert Downey Jr.', 'Robert John Downey Jr.'),
(2, '1972-12-22', 'Scarlett Johansson', 'Scarlett Ingrid Johansson'),
(3, '1984-04-15', 'Carlos Areces', 'Carlos Areces'),
(4, '1976-11-11', 'Julián López', 'Julián López'),
(5, '1980-07-26', 'Timothée Chalamet', 'Timothée Hal Chalamet'),
(6, '1983-03-10', 'Jessica Chastain', 'Jessica Michelle Chastain'),
(7, '1988-11-18', 'Michael B. Jordan', 'Michael Bakari Jordan'),
(8, '1971-12-31', 'Daniel Craig', 'Daniel Wroughton Craig'),
(9, '1992-08-21', 'Zendaya', 'Zendaya Maree Stoermer Coleman'),
(10, '1969-10-25', 'Oscar Isaac', 'Óscar Isaac Hernández Estrada');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `actor_peliculas`
--

CREATE TABLE `actor_peliculas` (
  `actor` bigint(20) NOT NULL,
  `pelicula` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `actor_peliculas`
--

INSERT INTO `actor_peliculas` (`actor`, `pelicula`) VALUES
(1, 1),
(1, 11),
(1, 14),
(1, 19),
(2, 2),
(2, 11),
(2, 13),
(2, 16),
(2, 18),
(3, 3),
(3, 11),
(3, 13),
(3, 16),
(3, 17),
(3, 19),
(4, 4),
(4, 12),
(4, 14),
(4, 18),
(4, 20),
(5, 5),
(5, 12),
(5, 15),
(5, 17),
(6, 6),
(6, 12),
(6, 14),
(6, 17),
(6, 20),
(7, 7),
(7, 13),
(7, 15),
(8, 8),
(8, 15),
(8, 19),
(9, 9),
(9, 16),
(9, 20),
(10, 10),
(10, 18);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `alquiler`
--

CREATE TABLE `alquiler` (
  `id` bigint(20) NOT NULL,
  `fecha_inicio` datetime(6) NOT NULL,
  `copia` bigint(20) NOT NULL,
  `socio` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `alquiler`
--

INSERT INTO `alquiler` (`id`, `fecha_inicio`, `copia`, `socio`) VALUES
(11, '2023-12-01 00:00:00.000000', 11, 1),
(12, '1999-12-02 00:00:00.000000', 12, 2),
(13, '2023-12-01 00:00:00.000000', 13, 3),
(14, '1995-12-04 00:00:00.000000', 14, 4),
(15, '2023-12-05 00:00:00.000000', 15, 5),
(16, '2023-12-06 00:00:00.000000', 16, 6),
(17, '2023-12-01 00:00:00.000000', 17, 7),
(18, '2023-12-03 00:00:00.000000', 18, 8),
(19, '2023-12-07 00:00:00.000000', 19, 9),
(20, '2023-12-08 00:00:00.000000', 20, 10),
(21, '2023-12-10 00:00:00.000000', 23, 11);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categoria`
--

CREATE TABLE `categoria` (
  `id` bigint(20) NOT NULL,
  `descripcion` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `categoria`
--

INSERT INTO `categoria` (`id`, `descripcion`) VALUES
(1, 'Acción'),
(2, 'Comedia'),
(3, 'Drama'),
(4, 'Ciencia Ficción'),
(5, 'Romance'),
(6, 'Suspenso'),
(7, 'Documental'),
(8, 'Aventura'),
(9, 'Animación'),
(10, 'Terror');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `copia`
--

CREATE TABLE `copia` (
  `id` bigint(20) NOT NULL,
  `estado` varchar(10) NOT NULL,
  `numero` int(11) NOT NULL,
  `formato` bigint(20) NOT NULL,
  `pelicula` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `copia`
--

INSERT INTO `copia` (`id`, `estado`, `numero`, `formato`, `pelicula`) VALUES
(11, 'Disponible', 1001, 1, 1),
(12, 'Disponible', 1002, 2, 2),
(13, 'Alquilado', 1003, 3, 3),
(14, 'Alquilado', 1004, 1, 4),
(15, 'Disponible', 1005, 2, 5),
(16, 'Alquilado', 1006, 4, 6),
(17, 'Disponible', 1007, 3, 7),
(18, 'Alquilado', 1008, 2, 8),
(19, 'Disponible', 1009, 1, 9),
(20, 'Alquilado', 1010, 3, 10),
(21, 'Disponible', 1011, 1, 11),
(22, 'Disponible', 1012, 2, 12),
(23, 'Alquilado', 1013, 1, 13),
(24, 'Alquilado', 1014, 1, 14),
(25, 'Disponible', 1015, 2, 15),
(26, 'Alquilado', 1016, 4, 16),
(27, 'Disponible', 1017, 3, 17),
(28, 'Alquilado', 1018, 2, 18),
(29, 'Disponible', 1019, 1, 19),
(30, 'Alquilado', 1020, 3, 20);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `formato`
--

CREATE TABLE `formato` (
  `id` bigint(20) NOT NULL,
  `descripcion` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `formato`
--

INSERT INTO `formato` (`id`, `descripcion`) VALUES
(1, 'DVD'),
(2, 'Blu-ray'),
(3, 'Digital'),
(4, 'VHS');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pelicula`
--

CREATE TABLE `pelicula` (
  `id` bigint(20) NOT NULL,
  `codigo` varchar(10) NOT NULL,
  `duracion` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `categoria` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `pelicula`
--

INSERT INTO `pelicula` (`id`, `codigo`, `duracion`, `nombre`, `categoria`) VALUES
(1, 'A001', 120, 'Avengers: Endgame', 1),
(2, 'B002', 110, 'La La Land', 2),
(3, 'C003', 135, 'Inception', 4),
(4, 'D004', 140, 'The Grand Budapest Hotel', 2),
(5, 'E005', 150, 'Arrival', 4),
(6, 'F006', 130, 'The Shape of Water', 10),
(7, 'G007', 115, 'The Martian', 4),
(8, 'H008', 145, 'Dune', 4),
(9, 'I009', 125, 'The Batman', 1),
(10, 'J010', 155, 'Interstellar', 4),
(11, 'C011', 120, 'La Ciudad Perdida', 1),
(12, 'C012', 110, 'La Ciudad de los Ángeles', 1),
(13, 'C013', 135, 'Ciudad de México', 3),
(14, 'C014', 145, 'La Ciudad Prohibida', 2),
(15, 'C015', 130, 'Ciudad de Cristal', 2),
(16, 'C016', 150, 'La Ciudad Invisible', 10),
(17, 'C017', 125, 'Ciudad Fantástica', 4),
(18, 'C018', 140, 'La Última Ciudad', 4),
(19, 'C019', 155, 'Ciudad de los Sueños', 1),
(20, 'C020', 118, 'En la Ciudad del Tiempo', 4);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `socio`
--

CREATE TABLE `socio` (
  `id` bigint(20) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `telefono` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `socio`
--

INSERT INTO `socio` (`id`, `nombre`, `telefono`) VALUES
(1, 'Alice Johnson', 555123456),
(2, 'Bob Smith', 555234567),
(3, 'Charlie Brown', 555345678),
(4, 'Daisy Ridley', 555456789),
(5, 'Ethan Hawke', 555567890),
(6, 'Fiona Clarke', 555678901),
(7, 'George Clooney', 555789012),
(8, 'Hannah Brown', 555890123),
(9, 'Ian McKellen', 555901234),
(10, 'Julia Roberts', 555012345),
(11, 'Carlos Mendoza', 555234567);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `actor`
--
ALTER TABLE `actor`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `actor_peliculas`
--
ALTER TABLE `actor_peliculas`
  ADD PRIMARY KEY (`actor`,`pelicula`),
  ADD KEY `FK9dt2035i1onkds2wybr9l76n6` (`pelicula`);

--
-- Indices de la tabla `alquiler`
--
ALTER TABLE `alquiler`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK9uc1wwk27o7m3uicfvchvhpl9` (`copia`),
  ADD KEY `FKigdbysh4nfdduxtdaiy1xelqt` (`socio`);

--
-- Indices de la tabla `categoria`
--
ALTER TABLE `categoria`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `copia`
--
ALTER TABLE `copia`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKm1d3ucq7ui5mevabhdljgixm` (`formato`),
  ADD KEY `FK7hhuldvkej3lmsmyij34lngy` (`pelicula`);

--
-- Indices de la tabla `formato`
--
ALTER TABLE `formato`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `pelicula`
--
ALTER TABLE `pelicula`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKiveyh08ba99f2vtf055flcy9x` (`codigo`),
  ADD KEY `FK7gfmsev2ufgaqofykb957tn1v` (`categoria`);

--
-- Indices de la tabla `socio`
--
ALTER TABLE `socio`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `actor`
--
ALTER TABLE `actor`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT de la tabla `alquiler`
--
ALTER TABLE `alquiler`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT de la tabla `categoria`
--
ALTER TABLE `categoria`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT de la tabla `copia`
--
ALTER TABLE `copia`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=31;

--
-- AUTO_INCREMENT de la tabla `formato`
--
ALTER TABLE `formato`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `pelicula`
--
ALTER TABLE `pelicula`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT de la tabla `socio`
--
ALTER TABLE `socio`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `actor_peliculas`
--
ALTER TABLE `actor_peliculas`
  ADD CONSTRAINT `FK9dt2035i1onkds2wybr9l76n6` FOREIGN KEY (`pelicula`) REFERENCES `pelicula` (`id`),
  ADD CONSTRAINT `FKoo3tfmxgyv38ttxc6we9uauaq` FOREIGN KEY (`actor`) REFERENCES `actor` (`id`);

--
-- Filtros para la tabla `alquiler`
--
ALTER TABLE `alquiler`
  ADD CONSTRAINT `FK9uc1wwk27o7m3uicfvchvhpl9` FOREIGN KEY (`copia`) REFERENCES `copia` (`id`),
  ADD CONSTRAINT `FKigdbysh4nfdduxtdaiy1xelqt` FOREIGN KEY (`socio`) REFERENCES `socio` (`id`);

--
-- Filtros para la tabla `copia`
--
ALTER TABLE `copia`
  ADD CONSTRAINT `FK7hhuldvkej3lmsmyij34lngy` FOREIGN KEY (`pelicula`) REFERENCES `pelicula` (`id`),
  ADD CONSTRAINT `FKm1d3ucq7ui5mevabhdljgixm` FOREIGN KEY (`formato`) REFERENCES `formato` (`id`);

--
-- Filtros para la tabla `pelicula`
--
ALTER TABLE `pelicula`
  ADD CONSTRAINT `FK7gfmsev2ufgaqofykb957tn1v` FOREIGN KEY (`categoria`) REFERENCES `categoria` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
