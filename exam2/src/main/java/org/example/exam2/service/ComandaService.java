package org.example.exam2.service;

import org.example.exam2.model.Comanda;
import org.example.exam2.repository.ComandaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComandaService {
    private final ComandaRepository comandaRepository;
    public ComandaService(ComandaRepository comandaRepository) {
        this.comandaRepository = comandaRepository;
    }

    public List<Comanda> getComenzi(String status){
        if (status == null || status.isBlank()) {
            return comandaRepository.findAll();
        }
        return comandaRepository.findByStatus(status);
    }

    public void modificaStatus(Long id, String status) {
        Comanda comanda = comandaRepository.findById(id).orElseThrow();
        comanda.setStatus(status);
        comandaRepository.save(comanda);
    }

    public void anuleazaComanda(Long id) {
        Comanda comanda = comandaRepository.findById(id).orElseThrow();

        if (comanda.getStatus().equals("plasata")) {
            comanda.setStatus("anulata");
            comandaRepository.save(comanda);
        }
    }
}
