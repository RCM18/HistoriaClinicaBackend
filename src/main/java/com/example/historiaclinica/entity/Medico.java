package com.example.historiaclinica.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medicos")
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
public class Medico {
    @Id
    @Column(name = "med_cmp", length = 50)
    private String medCmp;

    @Column(nullable = false)
    private String medNombre;

    private String medApellidos;

    @Column(name = "espe_nombre")
    private String espeNombre;
}
