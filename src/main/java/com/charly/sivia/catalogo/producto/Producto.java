package com.charly.sivia.catalogo.producto;

import com.charly.sivia.catalogo.categoria.Categoria;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "productos")
@Getter
@NoArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Long id;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_categoria", nullable = false)
    private Categoria categoria;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Setter
    @Column(name = "sku_producto", nullable = false, length = 50, unique = true)
    private String sku;

    @Setter
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Setter
    @Column(name = "descripcion", nullable = false, length = 150)
    private String descripcion;

    @Setter
    @Column(name = "precio_compra", nullable = false, precision = 12, scale = 2)
    private BigDecimal precioCompra;

    @Setter
    @Column(name = "precio_venta", nullable = false, precision = 12, scale = 2)
    private BigDecimal precioVenta;

    @Column(name = "stock", nullable = false)
    private int stock;

    @Setter
    @Column(name = "stock_minimo", nullable = false)
    private int stockMinimo;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_producto", nullable = false, length = 50)
    private EstadoProducto estado = EstadoProducto.ACTIVO;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(name = "fecha_actualizacion", nullable = false)
    private LocalDateTime fechaActualizacion;

    @PrePersist
    void alCrear() {
        this.fechaRegistro = this.fechaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    void alActualizar() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}

