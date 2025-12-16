package com.example.ttechFinal.service;

import com.example.ttechFinal.model.Articulo;

import java.util.List;
import java.util.Optional;

public interface ArticuloService {

    List<Articulo> listar();

    Optional<Articulo> obtenerPorId(Long id);

    Articulo guardar(Articulo articulo);

    Articulo actualizar(Long id, Articulo articulo);

    void eliminar(Long id);

    List<Articulo> buscarPorNombre(String nombre);

    List<Articulo> listarPorCategoria(Long categoriaId);
}
