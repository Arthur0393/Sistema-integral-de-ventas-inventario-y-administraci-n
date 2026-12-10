package com.charly.sivia.catalogo.producto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findBySku(String sku);

    // Carga la categoría en la misma consulta para evitar el problema N+1.
    // Sale como INNER JOIN porque la relación es optional = false.
    @Override
    @EntityGraph(attributePaths = "categoria")
    List<Producto> findAll();

    // La versión paginada es otra sobrecarga: sin su propio @EntityGraph vuelve el N+1.
    // El count de la página se ejecuta aparte, sin join.
    @Override
    @EntityGraph(attributePaths = "categoria")
    Page<Producto> findAll(Pageable pageable);
}
