package com.example.historiaclinica.serviceImpl;

import com.example.historiaclinica.entity.Paciente;
import com.example.historiaclinica.repository.PacienteRepository;
import com.example.historiaclinica.service.PacienteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository repository;

    public PacienteServiceImpl(PacienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Paciente> listar() {
        return repository.findAll();
    }

    @Override
    public Paciente buscarPorDni(String dni) {
        return repository.findById(dni)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
    }

    @Override
    public Paciente registrar(Paciente paciente) {
        return repository.save(paciente);
    }

    @Override
    public Paciente actualizar(String dni, Paciente paciente) {
        Paciente existente = buscarPorDni(dni);

        existente.setPacNombre(paciente.getPacNombre());
        existente.setPacApellidoPaterno(paciente.getPacApellidoPaterno());
        existente.setPacApellidoMaterno(paciente.getPacApellidoMaterno());
        existente.setPacDireccion(paciente.getPacDireccion());
        existente.setPacTelefono(paciente.getPacTelefono());

        return repository.save(existente);
    }

    @Override
    public void eliminar(String dni) {
        Paciente existente = buscarPorDni(dni);
        repository.delete(existente);
    }
}
