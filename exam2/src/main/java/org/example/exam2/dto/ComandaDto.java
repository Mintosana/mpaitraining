package org.example.exam2.dto;

public class ComandaDto {
    private Long id;
    private String produs;
    private int cantitate;
    private String data;
    private String status;
    private String numeClient;

    public ComandaDto(Long id, String produs, int cantitate, String data, String status, String numeClient) {
        this.id = id;
        this.produs = produs;
        this.cantitate = cantitate;
        this.data = data;
        this.status = status;
        this.numeClient = numeClient;
    }

    public Long getId() {
        return id;
    }

    public String getProdus() {
        return produs;
    }

    public int getCantitate() {
        return cantitate;
    }

    public String getData() {
        return data;
    }

    public String getStatus() {
        return status;
    }

    public String getNumeClient() {
        return numeClient;
    }
}
