package org.example.exam1.dto;

public class ProgramareDto {

    private Long id;
    private String pacient;
    private String medic;
    private String specializare;
    private String data;
    private String ora;
    private String motiv;
    private String stare;

    public ProgramareDto(Long id, String pacient, String medic, String specializare, String data, String ora, String motiv, String stare) {
        this.id = id;
        this.pacient = pacient;
        this.medic = medic;
        this.specializare = specializare;
        this.data = data;
        this.ora = ora;
        this.motiv = motiv;
        this.stare = stare;
    }

    public Long getId() {
        return id;
    }

    public String getPacient() {
        return pacient;
    }

    public String getMedic() {
        return medic;
    }

    public String getSpecializare() {
        return specializare;
    }

    public String getData() {
        return data;
    }

    public String getOra() {
        return ora;
    }

    public String getMotiv() {
        return motiv;
    }

    public String getStare() {
        return stare;
    }
}
