package com.example.historiaclinica.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historias")
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
public class HistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // FK to Patient
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pac_dni", nullable = false)
    private Paciente paciente;

    // FK to Medico
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "med_cmp", nullable = false)
    private Medico medico;

    @Column(name = "fecha_atencion")
    private LocalDateTime fechaAtencion;

    private String diagnostico;
    private String analisis;
    private String tratamiento;
}
