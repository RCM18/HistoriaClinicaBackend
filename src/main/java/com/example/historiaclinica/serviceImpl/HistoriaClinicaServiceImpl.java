package com.example.historiaclinica.serviceImpl;

import com.example.historiaclinica.dto.HistoriaClinicaDTO;
import com.example.historiaclinica.entity.HistoriaClinica;
import com.example.historiaclinica.entity.Medico;
import com.example.historiaclinica.entity.Paciente;
import com.example.historiaclinica.exception.ResourceNotFoundException;
import com.example.historiaclinica.repository.HistoriaClinicaRepository;
import com.example.historiaclinica.repository.MedicoRepository;
import com.example.historiaclinica.repository.PacienteRepository;
import com.example.historiaclinica.service.HistoriaClinicaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {

    private final HistoriaClinicaRepository historiaRepo;
    private final PacienteRepository pacienteRepo;
    private final MedicoRepository medicoRepo;

    public HistoriaClinicaServiceImpl(HistoriaClinicaRepository historiaRepo,
                                      PacienteRepository pacienteRepo,
                                      MedicoRepository medicoRepo) {
        this.historiaRepo = historiaRepo;
        this.pacienteRepo = pacienteRepo;
        this.medicoRepo = medicoRepo;
    }

    private HistoriaClinicaDTO toDTO(HistoriaClinica h) {
        HistoriaClinicaDTO dto = new HistoriaClinicaDTO();
        dto.setId(h.getId());
        dto.setPacDni(h.getPaciente().getPacDni());
        dto.setMedCmp(h.getMedico().getMedCmp());
        dto.setFechaAtencion(LocalDateTime.from(h.getFechaAtencion()));
        dto.setDiagnostico(h.getDiagnostico());
        dto.setAnalisis(h.getAnalisis());
        dto.setTratamiento(h.getTratamiento());
        return dto;
    }

    @Override
    public List<HistoriaClinicaDTO> findAll() {
        return historiaRepo.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<HistoriaClinicaDTO> findById(Long id) {
        return historiaRepo.findById(id).map(this::toDTO);
    }

    @Override
    public HistoriaClinicaDTO create(HistoriaClinicaDTO dto) {
        Paciente paciente = pacienteRepo.findById(dto.getPacDni())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado: " + dto.getPacDni()));
        Medico medico = medicoRepo.findById(dto.getMedCmp())
                .orElseThrow(() -> new ResourceNotFoundException("Medico no encontrado: " + dto.getMedCmp()));

        HistoriaClinica h = new HistoriaClinica();
        h.setPaciente(paciente);
        h.setMedico(medico);
        h.setFechaAtencion(dto.getFechaAtencion());
        h.setDiagnostico(dto.getDiagnostico());
        h.setAnalisis(dto.getAnalisis());
        h.setTratamiento(dto.getTratamiento());

        HistoriaClinica saved = historiaRepo.save(h);
        return toDTO(saved);
    }

    @Override
    public Optional<HistoriaClinicaDTO> update(Long id, HistoriaClinicaDTO dto) {
        return historiaRepo.findById(id).map(existing -> {
            Paciente paciente = pacienteRepo.findById(dto.getPacDni())
                    .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado: " + dto.getPacDni()));
            Medico medico = medicoRepo.findById(dto.getMedCmp())
                    .orElseThrow(() -> new ResourceNotFoundException("Medico no encontrado: " + dto.getMedCmp()));

            existing.setPaciente(paciente);
            existing.setMedico(medico);
            existing.setFechaAtencion(dto.getFechaAtencion());
            existing.setDiagnostico(dto.getDiagnostico());
            existing.setAnalisis(dto.getAnalisis());
            existing.setTratamiento(dto.getTratamiento());

            HistoriaClinica updated = historiaRepo.save(existing);
            return toDTO(updated);
        });
    }

    @Override
    public void delete(Long id) {
        if (!historiaRepo.existsById(id)) {
            throw new ResourceNotFoundException("Historia no encontrada: " + id);
        }
        historiaRepo.deleteById(id);
    }
}
