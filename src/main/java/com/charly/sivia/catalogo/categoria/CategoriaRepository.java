package com.charly.sivia.catalogo.categoria;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    boolean existsByNombreIgnoreCaseAndEstado(String nombre, EstadoCategoria estado);
}
