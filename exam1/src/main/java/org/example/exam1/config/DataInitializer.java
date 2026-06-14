package org.example.exam1.config;

import org.example.exam1.model.Medic;
import org.example.exam1.model.Pacient;
import org.example.exam1.model.Programare;
import org.example.exam1.repository.MedicRepository;
import org.example.exam1.repository.PacientRepository;
import org.example.exam1.repository.ProgramareRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(PacientRepository pacientRepository, MedicRepository medicRepository, ProgramareRepository programareRepository) {
        return args -> {
            BufferedReader br = new BufferedReader(new FileReader("programari.txt"));
            String linie;

            while ((linie = br.readLine()) != null) {
                String[] split = linie.split(",");

                String numePacient = split[0];
                String emailPacient = split[1];
                String numeMedic = split[2];
                String specializare = split[3];
                LocalDate data = LocalDate.parse(split[4]);
                LocalTime ora = LocalTime.parse(split[5]);
                String motiv = split[6];
                String stare = split[7];

                Pacient pacient = new Pacient(numePacient, emailPacient);
                Medic medic = new Medic(numeMedic, specializare);

                pacientRepository.save(pacient);
                medicRepository.save(medic);

                Programare programare = new Programare(data, ora, motiv, stare, pacient, medic);
                programareRepository.save(programare);
            }

            br.close();
        };
    }
}
