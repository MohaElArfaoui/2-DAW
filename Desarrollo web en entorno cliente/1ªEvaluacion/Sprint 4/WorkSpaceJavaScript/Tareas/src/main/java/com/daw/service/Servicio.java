package com.daw.service;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.daw.dto.TareaDTO;

@Service
public class Servicio {

	private final JdbcTemplate jdbc;

	public Servicio(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	private final RowMapper<TareaDTO> rowMapper = (rs, rowNum) -> {
		TareaDTO tarea = new TareaDTO();
		tarea.setIdTarea(rs.getInt("idTarea"));
		tarea.setTitulo(rs.getString("titulo"));
		tarea.setPrioridad(rs.getString("prioridad"));
		tarea.setFechaLimite(rs.getString("fechaLimite"));
		tarea.setCompletada(rs.getBoolean("completada"));
		return tarea;
	};

	public List<TareaDTO> getAllTareas() {
		return jdbc.query("SELECT * FROM tareas", rowMapper);
	}

	public void addTarea(TareaDTO tarea) {
		jdbc.update("INSERT INTO tareas (titulo, prioridad, fechaLimite, completada) VALUES (?, ?, ?, 0)",
				tarea.getTitulo(), tarea.getPrioridad(), tarea.getFechaLimite());
	}

	public void completarTarea(int idTarea) {
		jdbc.update("UPDATE tareas SET completada = 1 WHERE idTarea = ?", idTarea);
	}

	public void deleteTarea(int idTarea) {
		jdbc.update("DELETE FROM tareas WHERE idTarea = ?", idTarea);
	}
}
