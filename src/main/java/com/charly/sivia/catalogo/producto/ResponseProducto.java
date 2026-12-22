package com.charly.sivia.catalogo.producto;


import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Datos de un producto registrado")
public record ResponseProducto(

        @Schema(description = "Identificador del producto", example = "1")
        Long id,

        @Schema(description = "Unidad de Mantenimiento de Existencia", example = "ABC123")
        String sku,

        @Schema(description = "Nombre del producto", example = "Lapicero BIC")
        String nombre,

        @Schema(description = "Descripcion del producto", example = "Punto fino - Negro")
        String descripcion,

        @Schema(description = "Precio de compra del producto", example = "4.00")
        BigDecimal precioCompra,

        @Schema(description = "Precio de venta del producto", example = "8.50")
        BigDecimal precioVenta,

        @Schema(description = "Stock total del producto", example = "1000")
        Integer stock,

        @Schema(description = "Stock minimo del producto", example = "100")
        Integer stockMinimo,

        @Schema(description = "Estado del producto", example = "ACTIVO")
        EstadoProducto estado,

        @Schema(description = "Fecha de registro", example = "2026-12-14T10:30:00")
        LocalDateTime fechaRegistro,

        @Schema(description = "Identificador de la categoria", example = "1")
        Long idCategoria,

        @Schema(description = "Nombre de la categoria", example = "Papeleria")
        String nombreCategoria
) {
        public static ResponseProducto fromEntity (Producto producto){
                return new ResponseProducto(
                        producto.getId(),
                        producto.getSku(),
                        producto.getNombre(),
                        producto.getDescripcion(),
                        producto.getPrecioCompra(),
                        producto.getPrecioVenta(),
                        producto.getStock(),
                        producto.getStockMinimo(),
                        producto.getEstado(),
                        producto.getFechaRegistro(),
                        producto.getCategoria().getId(),
                        producto.getCategoria().getNombre()
                );
        }
}
