package com.ieselrincon.AllySafe.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Alimento_Alergeno", uniqueConstraints = { @UniqueConstraint(columnNames = {"id_alimento", "id_alergeno"}) })
@Data
@NoArgsConstructor
@AllArgsConstructor

public class AlimentoAlergeno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alimento_alergeno")
    private Integer idAlimentoAlergeno;

    @Column(name = "es_traza")
    private boolean esTraza;

    @NotNull(message = "El alimento es obligatorio")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_alimento", nullable = false)
    private Alimento alimento;

    @NotNull(message = "El alérgeno es obligatorio")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_alergeno", nullable = false)
    private Alergeno alergeno;
}
