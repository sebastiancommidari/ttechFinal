package com.example.ttechFinal.repository;

import com.example.ttechFinal.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {

    List<Articulo> findByNombreContainingIgnoreCase(String nombre);

    List<Articulo> findByPrecioBetween(Double min, Double max);

    List<Articulo> findByCategoria_Id(Long categoriaId);
}
