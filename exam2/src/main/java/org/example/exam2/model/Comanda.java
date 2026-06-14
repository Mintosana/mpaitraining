package org.example.exam2.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Comanda {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String produs;
    private int cantitate;
    private LocalDate data;
    private String status;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Comanda(String produs, int cantitate, LocalDate data, String status,Client client) {
        this.produs = produs;
        this.cantitate = cantitate;
        this.data = data;
        this.status = status;
        this.client = client;
    }

    public Comanda(){}

    public Long getId() {
        return id;
    }

    public String getProdus() {
        return produs;
    }

    public int getCantitate() {
        return cantitate;
    }

    public LocalDate getData() {
        return data;
    }

    public String getStatus() {
        return status;
    }

    public void setProdus(String produs) {
        this.produs = produs;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
