package com.example.historiaclinica.controller;

import com.example.historiaclinica.entity.Paciente;
import com.example.historiaclinica.service.PacienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin("*")
public class PacienteController {
    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Paciente> listar() {
        return service.listar();
    }

    @GetMapping("/{dni}")
    public Paciente obtenerPaciente(@PathVariable String dni) {
        return service.buscarPorDni(dni);
    }

    @PostMapping
    public Paciente registrar(@RequestBody Paciente paciente) {
        return service.registrar(paciente);
    }

    @PutMapping("/{dni}")
    public Paciente actualizar(@PathVariable String dni, @RequestBody Paciente paciente) {
        return service.actualizar(dni, paciente);
    }

    @DeleteMapping("/{dni}")
    public void eliminar(@PathVariable String dni) {
        service.eliminar(dni);
    }
}
