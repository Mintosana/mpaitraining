package org.example.exam1.service;

import org.example.exam1.model.Medic;
import org.example.exam1.model.Pacient;
import org.example.exam1.model.Programare;
import org.example.exam1.repository.MedicRepository;
import org.example.exam1.repository.PacientRepository;
import org.example.exam1.repository.ProgramareRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class ProgramareService {

    private final ProgramareRepository programareRepository;
    private final PacientRepository pacientRepository;
    private final MedicRepository medicRepository;

    public ProgramareService(ProgramareRepository programareRepository, PacientRepository pacientRepository, MedicRepository medicRepository) {
        this.programareRepository = programareRepository;
        this.pacientRepository = pacientRepository;
        this.medicRepository = medicRepository;
    }

    public List<Programare> getProgramari(String stare, String pacient, String medic, String dataStart, String dataEnd) {
        return programareRepository.findAll()
                .stream()
                .filter(programare -> stare == null || stare.isBlank() || programare.getStare().equals(stare))
                .filter(programare -> pacient == null || pacient.isBlank() || programare.getPacient().getNume().toLowerCase().contains(pacient.toLowerCase()))
                .filter(programare -> medic == null || medic.isBlank() || programare.getMedic().getNume().toLowerCase().contains(medic.toLowerCase()))
                .filter(programare -> dataStart == null || dataStart.isBlank() || !programare.getData().isBefore(LocalDate.parse(dataStart)))
                .filter(programare -> dataEnd == null || dataEnd.isBlank() || !programare.getData().isAfter(LocalDate.parse(dataEnd)))
                .toList();
    }

    public List<Pacient> getPacienti() {
        return pacientRepository.findAll();
    }

    public List<Medic> getMedici() {
        return medicRepository.findAll();
    }

    public void adaugaProgramare(Long pacientId, Long medicId, String data, String ora, String motiv) {
        Pacient pacient = pacientRepository.findById(pacientId).orElseThrow();
        Medic medic = medicRepository.findById(medicId).orElseThrow();

        Programare programare = new Programare(
                LocalDate.parse(data),
                LocalTime.parse(ora),
                motiv,
                "solicitata",
                pacient,
                medic
        );

        programareRepository.save(programare);
    }

    public void modificaStare(Long id, String stare) {
        Programare programare = programareRepository.findById(id).orElseThrow();
        programare.setStare(stare);
        programareRepository.save(programare);
    }

    public void confirmaProgramare(Long id) {
        modificaStare(id, "confirmata");
    }

    public void marcheazaEfectuata(Long id) {
        modificaStare(id, "efectuata");
    }

    public void anuleazaProgramare(Long id) {
        Programare programare = programareRepository.findById(id).orElseThrow();

        if (programare.getStare().equals("solicitata") || programare.getStare().equals("confirmata")) {
            programare.setStare("anulata");
            programareRepository.save(programare);
        }
    }
}
