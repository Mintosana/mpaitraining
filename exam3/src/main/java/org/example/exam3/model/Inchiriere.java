package org.example.exam3.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

@Entity
public class Inchiriere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataStart;
    private LocalDate dataFinal;
    private String scop;
    private String stare;

    @ManyToOne
    @JoinColumn(name = "utilizator_id")
    private Utilizator utilizator;

    @ManyToOne
    @JoinColumn(name = "echipament_id")
    private Echipament echipament;

    public Inchiriere() {
    }

    public Inchiriere(LocalDate dataStart, LocalDate dataFinal, String scop, String stare, Utilizator utilizator, Echipament echipament) {
        this.dataStart = dataStart;
        this.dataFinal = dataFinal;
        this.scop = scop;
        this.stare = stare;
        this.utilizator = utilizator;
        this.echipament = echipament;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDataStart() {
        return dataStart;
    }

    public void setDataStart(LocalDate dataStart) {
        this.dataStart = dataStart;
    }

    public LocalDate getDataFinal() {
        return dataFinal;
    }

    public void setDataFinal(LocalDate dataFinal) {
        this.dataFinal = dataFinal;
    }

    public String getScop() {
        return scop;
    }

    public void setScop(String scop) {
        this.scop = scop;
    }

    public String getStare() {
        return stare;
    }

    public void setStare(String stare) {
        this.stare = stare;
    }

    public Utilizator getUtilizator() {
        return utilizator;
    }

    public void setUtilizator(Utilizator utilizator) {
        this.utilizator = utilizator;
    }

    public Echipament getEchipament() {
        return echipament;
    }

    public void setEchipament(Echipament echipament) {
        this.echipament = echipament;
    }
}
