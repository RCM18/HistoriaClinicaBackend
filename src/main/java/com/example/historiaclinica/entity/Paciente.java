package com.example.historiaclinica.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pacientes")
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
public class Paciente {
    @Id
    @Column(name = "pac_dni", length = 20)
    private String pacDni;

    @Column(nullable = false)
    private String pacNombre;

    private String pacApellidoPaterno;
    private String pacApellidoMaterno;
    private String pacDireccion;
    private String pacTelefono;
}
