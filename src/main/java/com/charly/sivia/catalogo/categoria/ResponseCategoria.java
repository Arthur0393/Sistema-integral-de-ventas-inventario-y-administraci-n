package com.charly.sivia.catalogo.categoria;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Datos de una categoria registrada")
public record ResponseCategoria(

        @Schema(description = "Identificador de la categoria", example = "1")
        Long id,

        @Schema(description =  "Nombre de la categoria", example = "Papeleria")
        String nombre,

        @Schema(description =  "Descripcion de la categoria", example = "Articulos de papeleria")
        String descripcion,

        @Schema(description = "Estado de la categoria", example = "ACTIVO")
        EstadoCategoria estado,

        @Schema(description = "Fecha de registro", example = "2026-12-14T10:30:00")
        LocalDateTime fechaRegistro
) {

    public static ResponseCategoria fromEntity (Categoria categoria){
        return new ResponseCategoria(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion(),
                categoria.getEstado(),
                categoria.getFechaRegistro()
        );
    }
}
