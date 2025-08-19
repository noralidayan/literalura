package com.alura.challenge.literalura.DTO;

import java.util.List;

public class DatosRespuestaDTO {
    private List<LibroDTO> results;

    public DatosRespuestaDTO() {}

    public DatosRespuestaDTO(List<LibroDTO> results) {
        this.results = results;
    }

    public List<LibroDTO> getResults() {
        return results;
    }

    public void setResults(List<LibroDTO> results) {
        this.results = results;
    }
}