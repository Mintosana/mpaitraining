package org.example.exam3.dto;

public class InchiriereDto {

    private Long id;
    private String utilizator;
    private String echipament;
    private String descriereEchipament;
    private String disponibil;
    private String dataStart;
    private String dataFinal;
    private String scop;
    private String stare;

    public InchiriereDto(Long id, String utilizator, String echipament, String descriereEchipament, String disponibil, String dataStart, String dataFinal, String scop, String stare) {
        this.id = id;
        this.utilizator = utilizator;
        this.echipament = echipament;
        this.descriereEchipament = descriereEchipament;
        this.disponibil = disponibil;
        this.dataStart = dataStart;
        this.dataFinal = dataFinal;
        this.scop = scop;
        this.stare = stare;
    }

    public Long getId() {
        return id;
    }

    public String getUtilizator() {
        return utilizator;
    }

    public String getEchipament() {
        return echipament;
    }

    public String getDescriereEchipament() {
        return descriereEchipament;
    }

    public String getDisponibil() {
        return disponibil;
    }

    public String getDataStart() {
        return dataStart;
    }

    public String getDataFinal() {
        return dataFinal;
    }

    public String getScop() {
        return scop;
    }

    public String getStare() {
        return stare;
    }
}
