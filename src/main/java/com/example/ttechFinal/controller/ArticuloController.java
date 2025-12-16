package com.example.ttechFinal.controller;

import com.example.ttechFinal.model.Articulo;
import com.example.ttechFinal.model.Categoria;
import com.example.ttechFinal.repository.ArticuloRepository;
import com.example.ttechFinal.repository.CategoriaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articulos")
@CrossOrigin(origins = "*")
public class ArticuloController {

    private final ArticuloRepository articuloRepository;
    private final CategoriaRepository categoriaRepository;

    public ArticuloController(ArticuloRepository articuloRepository,
                              CategoriaRepository categoriaRepository) {
        this.articuloRepository = articuloRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public List<Articulo> listarArticulos() {
        return articuloRepository.findAll();
    }

    @PostMapping
    public Articulo crearArticulo(@RequestBody Articulo articulo) {
        Categoria categoria = categoriaRepository
                .findById(articulo.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

        articulo.setCategoria(categoria);
        return articuloRepository.save(articulo);
    }
}
