package com.example.historiaclinica.service;

import com.example.historiaclinica.entity.Medico;
import java.util.List;

public interface MedicoService {
    List<Medico> listar();
    Medico buscarPorCmp(String cmp);
    Medico registrar(Medico medico);
    Medico actualizar(String cmp, Medico medico);
    void eliminar(String cmp);
}
