package com.alura.challenge.literalura.repository;

public interface IConvierteDatos {
    <T> T obenerDatos(String json, Class<T> clase);
}