package com.charly.sivia.catalogo.categoria;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "categorias")
@Getter
@NoArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Long id;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Setter
    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Setter
    @Column(name = "descripcion", nullable = false, length = 100)
    private String descripcion;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_categoria", nullable = false, length = 50)
    private EstadoCategoria estado = EstadoCategoria.ACTIVO;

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