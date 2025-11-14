package com.example.historiaclinica.service;

import com.example.historiaclinica.dto.HistoriaClinicaDTO;

import java.util.List;
import java.util.Optional;

public interface HistoriaClinicaService {
    List<HistoriaClinicaDTO> findAll();
    Optional<HistoriaClinicaDTO> findById(Long id);
    HistoriaClinicaDTO create(HistoriaClinicaDTO dto);
    Optional<HistoriaClinicaDTO> update(Long id, HistoriaClinicaDTO dto);
    void delete(Long id);
}

