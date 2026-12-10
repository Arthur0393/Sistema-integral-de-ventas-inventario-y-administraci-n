package com.charly.sivia.catalogo.producto;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findBySku(String sku);

    // Carga la categoría en la misma consulta (LEFT JOIN) para evitar el problema N+1.
    @Override
    @EntityGraph(attributePaths = "categoria")
    List<Producto> findAll();
}
