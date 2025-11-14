package com.example.historiaclinica.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class HistoriaClinicaDTO {

    private Long id;
    private String pacDni;
    private String medCmp;
    private LocalDateTime fechaAtencion;
    private String diagnostico;
    private String analisis;
    private String tratamiento;

    // Constructor vacío
    public HistoriaClinicaDTO() {
    }

    // Constructor con parámetros (opcional)
    public HistoriaClinicaDTO(Long id, String pacDni, String medCmp, LocalDateTime fechaAtencion,
                              String diagnostico, String analisis, String tratamiento) {
        this.id = id;
        this.pacDni = pacDni;
        this.medCmp = medCmp;
        this.fechaAtencion = fechaAtencion;
        this.diagnostico = diagnostico;
        this.analisis = analisis;
        this.tratamiento = tratamiento;
    }

    // ===============================
    // Getters y Setters
    // ===============================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPacDni() {
        return pacDni;
    }

    public void setPacDni(String pacDni) {
        this.pacDni = pacDni;
    }

    public String getMedCmp() {
        return medCmp;
    }

    public void setMedCmp(String medCmp) {
        this.medCmp = medCmp;
    }

    public LocalDateTime getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(LocalDateTime fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    // (Opcional) Método toString() para depurar fácilmente
    @Override
    public String toString() {
        return "HistoriaClinicaDTO{" +
                "id=" + id +
                ", pacDni='" + pacDni + '\'' +
                ", medCmp='" + medCmp + '\'' +
                ", fechaAtencion=" + fechaAtencion +
                ", diagnostico='" + diagnostico + '\'' +
                ", analisis='" + analisis + '\'' +
                ", tratamiento='" + tratamiento + '\'' +
                '}';
    }
}
