package com.ieselrincon.AllySafe.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Alimento")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Alimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alimento")
    private Integer idAlimento;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 50)
    private String nombre;

    @Column(name = "marca", length = 50)
    private String marca;

    @PositiveOrZero(message = "Las calorías no pueden ser negativas")
    @Column(name = "calorias")
    private Integer calorias;

    @Column(name = "codigo_barras", length = 50)
    private String codigoBarras;

    @Column(columnDefinition = "TEXT")
    private String ingredientes;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_categoria", nullable = false)
    private Categoria categoria;
}
