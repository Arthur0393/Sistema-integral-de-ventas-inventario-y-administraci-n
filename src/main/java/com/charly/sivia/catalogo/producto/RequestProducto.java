package com.charly.sivia.catalogo.producto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Schema(description = "Datos para agregar un producto")
public record RequestProducto(

        @Schema(description = "ID de la categoria a la que pertenece el producto", example = "1")
        @NotNull(message = "La categoria es obligatoria")
        @Positive(message = "El ID de la categoria debe ser mayor a 0")
        Long idCategoria,

        @Schema(description = "SKU del producto", example = "123-ABC")
        @NotBlank(message = "El SKU es obligatorio")
        @Size(max = 50, message = "El SKU no puede superar los 50 caracteres")
        String sku,

        @Schema(description = "El nombre del producto", example = "Libreta Scribe Francesa")
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message =  "El nombre no puede superar los 100 caracteres")
        String nombre,

        @Schema(description = "La descripcion del producto", example = "Libreta tipo francesa rayada, 100 hojas")
        @NotBlank(message = "La descripcion es obligatoria")
        @Size(max =  150, message = "La descripcion no puede superar los 150 caracteres")
        String descripcion,

        @Schema(description = "El precio de compra del producto", example = "25.00")
        @NotNull(message = "El precio de compra es obligatorio")
        @Positive(message = "El precio de compra debe ser mayor a 0")
        @Digits(integer = 10, fraction = 2, message = "El precio de compra admite 10 enteros y 2 decimales")
        BigDecimal precioCompra,

        @Schema(description =  "El precio de venta del producto", example = "30.00")
        @NotNull(message = "El precio de venta es obligatorio")
        @Positive(message = "El precio de venta debe ser mayor que 0")
        @Digits(integer = 10, fraction = 2, message = "El precio de venta admite 10 enteros y 2 decimales")
        BigDecimal precioVenta,

        @Schema(description = "Stock minimo antes de reabastecer", example = "10")
        @NotNull(message = "El stock minimo es obligatorio")
        @PositiveOrZero(message = "El stock minimo no puede ser negativo")
        Integer stockMinimo
) {}
