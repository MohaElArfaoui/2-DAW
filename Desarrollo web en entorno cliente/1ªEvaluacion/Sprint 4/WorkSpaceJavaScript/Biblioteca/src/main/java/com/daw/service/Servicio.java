package com.daw.service;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.daw.dto.LibroDTO;
import com.daw.dto.PrestamoDTO;

@Service
public class Servicio {

	private final JdbcTemplate jdbc;

	public Servicio(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	/************************* LIBROS *************************/

	private final RowMapper<LibroDTO> rowMapperLibro = (rs, rowNum) -> {
		LibroDTO libro = new LibroDTO();
		libro.setIdLibro(rs.getInt("idLibro"));
		libro.setTitulo(rs.getString("titulo"));
		libro.setAutor(rs.getString("autor"));
		libro.setGenero(rs.getString("genero"));
		libro.setEjemplares(rs.getInt("ejemplares"));
		return libro;
	};

	public List<LibroDTO> getAllLibros() {
		return jdbc.query("SELECT * FROM libros", rowMapperLibro);
	}

	public List<LibroDTO> getLibroPorId(int idLibro) {
		return jdbc.query("SELECT * FROM libros WHERE idLibro = ?", rowMapperLibro, idLibro);
	}

	public void addLibro(LibroDTO libro) {
		jdbc.update("INSERT INTO libros (titulo, autor, genero, ejemplares) VALUES (?, ?, ?, ?)",
				libro.getTitulo(), libro.getAutor(), libro.getGenero(), libro.getEjemplares());
	}

	public void updateLibro(LibroDTO libro) {
		jdbc.update("UPDATE libros SET titulo = ?, autor = ?, genero = ?, ejemplares = ? WHERE idLibro = ?",
				libro.getTitulo(), libro.getAutor(), libro.getGenero(), libro.getEjemplares(), libro.getIdLibro());
	}

	public void deleteLibro(int idLibro) {
		jdbc.update("DELETE FROM libros WHERE idLibro = ?", idLibro);
	}

	/************************* PRÉSTAMOS *************************/

	private final RowMapper<PrestamoDTO> rowMapperPrestamo = (rs, rowNum) -> {
		PrestamoDTO prestamo = new PrestamoDTO();
		prestamo.setIdPrestamo(rs.getInt("idPrestamo"));
		prestamo.setIdLibro(rs.getInt("idLibro"));
		prestamo.setNombreSocio(rs.getString("nombreSocio"));
		prestamo.setFechaPrestamo(rs.getString("fechaPrestamo"));
		prestamo.setDevuelto(rs.getBoolean("devuelto"));
		return prestamo;
	};

	public List<PrestamoDTO> getAllPrestamos() {
		return jdbc.query("SELECT * FROM prestamos", rowMapperPrestamo);
	}

	public void addPrestamo(PrestamoDTO prestamo) {
		jdbc.update("INSERT INTO prestamos (idLibro, nombreSocio, fechaPrestamo, devuelto) VALUES (?, ?, ?, 0)",
				prestamo.getIdLibro(), prestamo.getNombreSocio(), prestamo.getFechaPrestamo());
	}

	public void devolverPrestamo(int idPrestamo) {
		jdbc.update("UPDATE prestamos SET devuelto = 1 WHERE idPrestamo = ?", idPrestamo);
	}
}
