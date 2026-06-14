package org.example.exam2.config;

import org.example.exam2.model.Client;
import org.example.exam2.model.Comanda;
import org.example.exam2.repository.ClientRepository;
import org.example.exam2.repository.ComandaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(ClientRepository clientRepository, ComandaRepository comandaRepository) {
        return args -> {
            BufferedReader br = new BufferedReader(new FileReader("clienti.txt"));
            String linie;

            while ((linie = br.readLine()) != null) {
                String[] split = linie.split(",");

                String numeClient = split[0];
                String emailClient = split[1];
                String produs = split[2];
                int cantitate = Integer.parseInt(split[3]);
                LocalDate data = LocalDate.parse(split[4]);
                String status = split[5];

                Client client = new Client(numeClient, emailClient);
                clientRepository.save(client);

                Comanda comanda = new Comanda(produs, cantitate, data, status, client);
                comandaRepository.save(comanda);
            }

            br.close();
        };
    }
}
