package com.example.historiaclinica.controller;

import com.example.historiaclinica.dto.HistoriaClinicaDTO;
import com.example.historiaclinica.service.HistoriaClinicaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historias")
public class HistoriaClinicaController {

    private final HistoriaClinicaService service;

    public HistoriaClinicaController(HistoriaClinicaService service) {
        this.service = service;
    }

    @GetMapping
    public List<HistoriaClinicaDTO> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoriaClinicaDTO> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HistoriaClinicaDTO> create(@Valid @RequestBody HistoriaClinicaDTO dto) {
        HistoriaClinicaDTO created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistoriaClinicaDTO> update(@PathVariable Long id, @Valid @RequestBody HistoriaClinicaDTO dto) {
        return service.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
