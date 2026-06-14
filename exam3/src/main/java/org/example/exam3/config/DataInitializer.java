package org.example.exam3.config;

import org.example.exam3.model.Echipament;
import org.example.exam3.model.Inchiriere;
import org.example.exam3.model.Utilizator;
import org.example.exam3.repository.EchipamentRepository;
import org.example.exam3.repository.InchiriereRepository;
import org.example.exam3.repository.UtilizatorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UtilizatorRepository utilizatorRepository, EchipamentRepository echipamentRepository, InchiriereRepository inchiriereRepository) {
        return args -> {
            BufferedReader br = new BufferedReader(new FileReader("inchirieri.txt"));
            String linie;

            while ((linie = br.readLine()) != null) {
                String[] split = linie.split(",");

                String numeUtilizator = split[0];
                String emailUtilizator = split[1];
                String numeEchipament = split[2];
                String descriere = split[3];
                boolean disponibil = Boolean.parseBoolean(split[4]);
                LocalDate dataStart = LocalDate.parse(split[5]);
                LocalDate dataFinal = LocalDate.parse(split[6]);
                String scop = split[7];
                String stare = split[8];

                Utilizator utilizator = new Utilizator(numeUtilizator, emailUtilizator);
                Echipament echipament = new Echipament(numeEchipament, descriere, disponibil);

                utilizatorRepository.save(utilizator);
                echipamentRepository.save(echipament);

                Inchiriere inchiriere = new Inchiriere(dataStart, dataFinal, scop, stare, utilizator, echipament);
                inchiriereRepository.save(inchiriere);
            }

            br.close();
        };
    }
}
