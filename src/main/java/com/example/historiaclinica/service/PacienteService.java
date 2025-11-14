package com.example.historiaclinica.service;

import com.example.historiaclinica.entity.Paciente;
import java.util.List;

public interface PacienteService {

    List<Paciente> listar();
    Paciente buscarPorDni(String dni);
    Paciente registrar(Paciente paciente);
    Paciente actualizar(String dni, Paciente paciente);
    void eliminar(String dni);
}
