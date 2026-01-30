package com.stage.myProject.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.NotBlank;
import java.time.LocalDate;

public class Auto {

    private long idAuto;

    @NotBlank(message = "La targa è obbligatoria")
    private String targa;

    @NotBlank(message = "La marca è obbligatoria")
    private String marca;

    @NotBlank(message = "Il modello è obbligatorio")
    private String modello;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate dataImmatricolazione;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate dataInserimento;

    public Auto() {}

    public Auto(String targa, String marca, String modello, LocalDate dataImmatricolazione, LocalDate dataInserimento) {
        this.targa = targa;
        this.marca = marca;
        this.modello = modello;
        this.dataImmatricolazione = dataImmatricolazione;
        this.dataInserimento = dataInserimento;
    }

    public void setIdAuto(long id) {
        this.idAuto = id;
    }

    public long getIdAuto() {
        return idAuto;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public void setDataImmatricolazione(LocalDate dataImmatricolazione) {
        this.dataImmatricolazione = dataImmatricolazione;
    }

    public LocalDate getDataImmatricolazione() {
        return dataImmatricolazione;
    }

    public void setDataInserimento(LocalDate dataInserimento) {
        this.dataInserimento = dataInserimento;
    }

    public LocalDate getDataInserimento() {
        return dataInserimento;
    }

}
