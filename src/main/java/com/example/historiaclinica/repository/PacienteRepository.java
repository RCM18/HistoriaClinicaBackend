package com.example.historiaclinica.repository;

import com.example.historiaclinica.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, String> {}