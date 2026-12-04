-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 01-12-2026 a las 10:27:55
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `encuestas`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `encuestas`
--

CREATE TABLE `encuestas` (
  `idEncuesta` int(10) NOT NULL,
  `respuesta` varchar(500) NOT NULL,
  `valoracion` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `html`
--

CREATE TABLE `html` (
  `id` int(10) NOT NULL,
  `contenido` varchar(10000) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `html`
--

INSERT INTO `html` (`id`, `contenido`) VALUES
(1, '<form id=\"form-encuesta\">\n<div class=\"form-group\">\n<div class=\"label-row\">\n<label class=\"form-label\">\nValoración general \n<span class=\"required-mark\">*</span>\n</label>\n</div>\n<div id=\"grupo-radios\" class=\"radio-grid\" role=\"radiogroup\" aria-label=\"Puntuación de 0 a 10\">\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"0\"> 0</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"1\"> 1</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"2\"> 2</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"3\"> 3</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"4\"> 4</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"5\"> 5</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"6\"> 6</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"7\"> 7</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"8\"> 8</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"9\"> 9</label>\n<label><input type=\"radio\" name=\"radioEncuesta\" value=\"10\"> 10</label>\n</div>\n<div class=\"scale-hints\">\n<span>0 - Muy insatisfecho</span>\n<span>10 - Excelente</span>\n</div>\n<p id=\"error-valoracion\" class=\"error-text hidden\">Por favor, selecciona una puntuación entre 0 y 10.\n</p>\n</div>\n<div class=\"form-group\">\n<label for=\"comentario-encuesta\" class=\"form-label\">\nComentarios o sugerencias <span class=\"required-mark\">*</span>\n</label>\n<textarea id=\"comentario-encuesta\" rows=\"4\" required placeholder=\"Escribe aquí tu opinión sobre el servicio, producto o experiencia...\" class=\"textarea-field\"></textarea>\n<div class=\"field-footer\">\n<p id=\"error-comentario\" class=\"error-text hidden\" style=\"margin-top:0;\">Por favor, escribe un comentario antes de registrar.\n</p>\n<span id=\"contador-caracteres\" class=\"char-counter\">0 caracteres</span>\n</div>\n</div>\n<div class=\"form-actions\">\n<button type=\"button\" class=\"btn btn-secondary\" id=\"btn-limpiar\" value=\"btn-limpiar\">\nLimpiar\n</button>\n<button type=\"button\" class=\"btn btn-primary\" id=\"btn-registrar\" value=\"btn-registrar\">\nRegistrar\n</button>\n</div>\n</form>'),
(2, '<form id=\"deleteForm\" action=\"/ruta-de-eliminacion\" method=\"POST\">\r\n        \r\n        <!-- Campo oculto por si tu backend usa método DELETE (ej. Laravel, Express) -->\r\n        <input type=\"hidden\" name=\"_method\" value=\"DELETE\">\r\n\r\n        <div class=\"form-group\">\r\n            <label for=\"item_id\">ID o Nombre del elemento a eliminar:</label>\r\n            <input type=\"text\" id=\"item_id\" name=\"id\" placeholder=\"Ej. 1045\" required>\r\n        </div>\r\n\r\n        <div class=\"checkbox-group\">\r\n            <input type=\"checkbox\" id=\"confirm_check\" required>\r\n            <label for=\"confirm_check\" style=\"margin:0; font-weight:normal;\">\r\n                Entiendo que esta acción es irreversible.\r\n            </label>\r\n        </div>\r\n\r\n        <div class=\"buttons\">\r\n            <button type=\"button\" class=\"btn-cancel\" onclick=\"window.history.back()\">Cancelar</button>\r\n            <button type=\"submit\" class=\"btn-delete\">Eliminar</button>\r\n        </div>\r\n    </form>');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `encuestas`
--
ALTER TABLE `encuestas`
  ADD PRIMARY KEY (`idEncuesta`);

--
-- Indices de la tabla `html`
--
ALTER TABLE `html`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `encuestas`
--
ALTER TABLE `encuestas`
  MODIFY `idEncuesta` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
