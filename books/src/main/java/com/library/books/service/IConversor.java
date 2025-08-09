package com.library.books.service;

public interface IConversor {
    <T> T obtenerDatos(String json, Class<T> clase);
}
