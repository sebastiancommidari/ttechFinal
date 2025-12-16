package com.example.ttechFinal.service;

import com.example.ttechFinal.model.Articulo;
import com.example.ttechFinal.repository.ArticuloRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticuloServiceImpl implements ArticuloService {

    private final ArticuloRepository articuloRepository;

    public ArticuloServiceImpl(ArticuloRepository articuloRepository) {
        this.articuloRepository = articuloRepository;
    }

    @Override
    public List<Articulo> listar() {
        return articuloRepository.findAll();
    }

    @Override
    public Optional<Articulo> obtenerPorId(Long id) {
        return articuloRepository.findById(id);
    }

    @Override
    public Articulo guardar(Articulo articulo) {
        return articuloRepository.save(articulo);
    }

    @Override
    public Articulo actualizar(Long id, Articulo articulo) {
        articulo.setId(id);
        return articuloRepository.save(articulo);
    }

    @Override
    public void eliminar(Long id) {
        articuloRepository.deleteById(id);
    }

    @Override
    public List<Articulo> buscarPorNombre(String nombre) {
        return articuloRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public List<Articulo> listarPorCategoria(Long categoriaId) {
        return articuloRepository.findByCategoria_Id(categoriaId);
    }
}
