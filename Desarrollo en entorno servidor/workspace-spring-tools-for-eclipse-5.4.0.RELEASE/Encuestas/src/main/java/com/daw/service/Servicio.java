package com.daw.service;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.daw.dto.HtmlDTO;
import com.daw.dto.EncuestaDTO;

@Service
public class Servicio {
	
	private final JdbcTemplate jdbc;

    public Servicio(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    
    private final RowMapper<HtmlDTO> rowMapper1 = (rs, rowNum) -> {
    	HtmlDTO html = new HtmlDTO();
    	html.setId(rs.getInt("id"));
    	html.setContenido(rs.getString("contenido"));
        return html;
    };
    
    private final RowMapper<EncuestaDTO> rowMapper2 = (rs, rowNum) -> {
    	EncuestaDTO encuesta = new EncuestaDTO();
    	encuesta.setIdEncuesta(rs.getInt("idEncuesta"));
    	encuesta.setRespuesta(rs.getString("respuesta"));
    	encuesta.setValoracion(rs.getInt("valoracion"));
        return encuesta;
    };

 
    
    
    public HtmlDTO getHtmlById(Integer id) {
        return jdbc.queryForObject("SELECT * FROM html WHERE id = ?", rowMapper1, id);
    }
        
    public List<EncuestaDTO> getAllEncuestas() {
        return jdbc.query("SELECT * FROM encuestas", rowMapper2);
    }
    
    public void addEncuesta(EncuestaDTO encuestaDTO) {
        jdbc.update("INSERT INTO encuestas (respuesta, valoracion) VALUES (?, ?)",
        		encuestaDTO.getRespuesta(),
        		encuestaDTO.getValoracion()
                );
    }

    public void deleteEncuesta(int idEncuesta) {
        jdbc.update("DELETE FROM encuestas WHERE idEncuesta = ?", idEncuesta);
    }

}