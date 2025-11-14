package com.example.historiaclinica.serviceImpl;

import com.example.historiaclinica.entity.Medico;
import com.example.historiaclinica.repository.MedicoRepository;
import com.example.historiaclinica.service.MedicoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository repository;

    public MedicoServiceImpl(MedicoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Medico> listar() {
        return repository.findAll();
    }

    @Override
    public Medico buscarPorCmp(String cmp) {
        return repository.findById(cmp)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
    }

    @Override
    public Medico registrar(Medico medico) {
        return repository.save(medico);
    }

    @Override
    public Medico actualizar(String cmp, Medico medico) {
        Medico existente = buscarPorCmp(cmp);

        existente.setMedNombre(medico.getMedNombre());
        existente.setMedApellidos(medico.getMedApellidos());
        existente.setEspeNombre(medico.getEspeNombre());

        return repository.save(existente);
    }

    @Override
    public void eliminar(String cmp) {
        Medico existente = buscarPorCmp(cmp);
        repository.delete(existente);
    }
}

