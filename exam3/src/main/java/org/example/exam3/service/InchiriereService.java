package org.example.exam3.service;

import org.example.exam3.model.Echipament;
import org.example.exam3.model.Inchiriere;
import org.example.exam3.model.Utilizator;
import org.example.exam3.repository.EchipamentRepository;
import org.example.exam3.repository.InchiriereRepository;
import org.example.exam3.repository.UtilizatorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class InchiriereService {

    private final InchiriereRepository inchiriereRepository;
    private final UtilizatorRepository utilizatorRepository;
    private final EchipamentRepository echipamentRepository;

    public InchiriereService(InchiriereRepository inchiriereRepository, UtilizatorRepository utilizatorRepository, EchipamentRepository echipamentRepository) {
        this.inchiriereRepository = inchiriereRepository;
        this.utilizatorRepository = utilizatorRepository;
        this.echipamentRepository = echipamentRepository;
    }

    public List<Inchiriere> getInchirieri(String stare, String utilizator, String echipament, String dataStart, String dataFinal) {
        return inchiriereRepository.findAll()
                .stream()
                .filter(inchiriere -> stare == null || stare.isBlank() || inchiriere.getStare().equals(stare))
                .filter(inchiriere -> utilizator == null || utilizator.isBlank() || inchiriere.getUtilizator().getNume().toLowerCase().contains(utilizator.toLowerCase()))
                .filter(inchiriere -> echipament == null || echipament.isBlank() || inchiriere.getEchipament().getNume().toLowerCase().contains(echipament.toLowerCase()))
                .filter(inchiriere -> dataStart == null || dataStart.isBlank() || !inchiriere.getDataStart().isBefore(LocalDate.parse(dataStart)))
                .filter(inchiriere -> dataFinal == null || dataFinal.isBlank() || !inchiriere.getDataFinal().isAfter(LocalDate.parse(dataFinal)))
                .toList();
    }

    public List<Utilizator> getUtilizatori() {
        return utilizatorRepository.findAll();
    }

    public List<Echipament> getEchipamente() {
        return echipamentRepository.findAll();
    }

    public void adaugaInchiriere(Long utilizatorId, Long echipamentId, String dataStart, String dataFinal, String scop) {
        Utilizator utilizator = utilizatorRepository.findById(utilizatorId).orElseThrow();
        Echipament echipament = echipamentRepository.findById(echipamentId).orElseThrow();

        Inchiriere inchiriere = new Inchiriere(
                LocalDate.parse(dataStart),
                LocalDate.parse(dataFinal),
                scop,
                "ceruta",
                utilizator,
                echipament
        );

        inchiriereRepository.save(inchiriere);
    }

    public void modificaStare(Long id, String stare) {
        Inchiriere inchiriere = inchiriereRepository.findById(id).orElseThrow();
        inchiriere.setStare(stare);
        inchiriereRepository.save(inchiriere);
    }

    public void aproba(Long id) {
        modificaStare(id, "aprobata");
    }

    public void respinge(Long id) {
        modificaStare(id, "respinsa");
    }

    public void marcheazaPreluata(Long id) {
        modificaStare(id, "preluata");
    }

    public void marcheazaReturnata(Long id) {
        modificaStare(id, "returnata");
    }

    public void anuleaza(Long id) {
        Inchiriere inchiriere = inchiriereRepository.findById(id).orElseThrow();

        if (inchiriere.getStare().equals("ceruta")) {
            inchiriere.setStare("respinsa");
            inchiriereRepository.save(inchiriere);
        }
    }
}
