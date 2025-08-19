package com.alura.challenge.literalura.DTO;

import java.util.List;

public class LibroDTO {
    private Long id_libro;
    private String titulo;
    private List<String> idiomas;
    private Integer numeroDescargas;
    private List<AutorDTO> autores;

    public LibroDTO() {}

    public LibroDTO(Long id_libro, String titulo, List<String> idiomas, Integer numeroDescargas, List<AutorDTO> autores) {
        this.id_libro = id_libro;
        this.titulo = titulo;
        this.idiomas = idiomas;
        this.numeroDescargas = numeroDescargas;
        this.autores = autores;
    }

    public Long getId_libro() {
        return id_libro;
    }

    public String getTitulo() {
        return titulo;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public Integer getNumeroDescargas() {
        return numeroDescargas;
    }

    public List<AutorDTO> getAutores() {
        return autores;
    }

    public void setId_libro(Long id_libro) {
        this.id_libro = id_libro;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }

    public void setNumeroDescargas(Integer numeroDescargas) {
        this.numeroDescargas = numeroDescargas;
    }

    public void setAutores(List<AutorDTO> autores) {
        this.autores = autores;
    }
}