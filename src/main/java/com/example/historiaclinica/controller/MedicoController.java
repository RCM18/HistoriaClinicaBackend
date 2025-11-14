package com.example.historiaclinica.controller;

import com.example.historiaclinica.entity.Medico;
import com.example.historiaclinica.service.MedicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
@CrossOrigin("*")
public class MedicoController {
    private final MedicoService service;

    public MedicoController(MedicoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Medico> listar() {
        return service.listar();
    }

    @GetMapping("/{cmp}")
    public Medico obtenerMedico(@PathVariable String cmp) {
        return service.buscarPorCmp(cmp);
    }

    @PostMapping
    public Medico registrar(@RequestBody Medico medico) {
        return service.registrar(medico);
    }

    @PutMapping("/{cmp}")
    public Medico actualizar(@PathVariable String cmp, @RequestBody Medico medico) {
        return service.actualizar(cmp, medico);
    }

    @DeleteMapping("/{cmp}")
    public void eliminar(@PathVariable String cmp) {
        service.eliminar(cmp);
    }
}

