package com.example.historiaclinica.repository;

import com.example.historiaclinica.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, String> {}
