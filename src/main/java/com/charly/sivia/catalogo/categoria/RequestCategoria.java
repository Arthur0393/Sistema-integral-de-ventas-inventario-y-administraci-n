package com.charly.sivia.catalogo.categoria;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para agregar una categoria")
public record RequestCategoria(

        @Schema(description = "Nombre de la categoría", example = "Papeleria")
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
        String nombre,

        @Schema(description = "Descripcion de la categoria", example =  "Articulos de papeleria")
        @NotBlank(message = "La descripcion es obligatoria")
        @Size(max = 100, message = "La descripcion no puede superar los 100 caracteres")
        String descripcion

){}
