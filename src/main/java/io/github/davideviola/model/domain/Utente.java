package io.github.davideviola.model.domain;

import java.time.LocalDate;

public class Utente {

    private String username;
    private String nome;
    private String cognome;
    private LocalDate dataNascita;

    private String viaResidenza;
    private String numResidenza;
    private String cittaResidenza;
    private String capResidenza;

    private String viaFatturazione;
    private String numFatturazione;
    private String cittaFatturazione;
    private String capFatturazione;

    public Utente() {
    }

    public Utente(String username, String nome, String cognome, LocalDate dataNascita,
                  String viaResidenza, String numResidenza, String cittaResidenza, String capResidenza,
                  String viaFatturazione, String numFatturazione, String cittaFatturazione, String capFatturazione) {
        this.username = username;
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
        this.viaResidenza = viaResidenza;
        this.numResidenza = numResidenza;
        this.cittaResidenza = cittaResidenza;
        this.capResidenza = capResidenza;
        this.viaFatturazione = viaFatturazione;
        this.numFatturazione = numFatturazione;
        this.cittaFatturazione = cittaFatturazione;
        this.capFatturazione = capFatturazione;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(LocalDate dataNascita) {
        this.dataNascita = dataNascita;
    }

    public String getViaResidenza() {
        return viaResidenza;
    }

    public void setViaResidenza(String viaResidenza) {
        this.viaResidenza = viaResidenza;
    }

    public String getNumResidenza() {
        return numResidenza;
    }

    public void setNumResidenza(String numResidenza) {
        this.numResidenza = numResidenza;
    }

    public String getCittaResidenza() {
        return cittaResidenza;
    }

    public void setCittaResidenza(String cittaResidenza) {
        this.cittaResidenza = cittaResidenza;
    }

    public String getCapResidenza() {
        return capResidenza;
    }

    public void setCapResidenza(String capResidenza) {
        this.capResidenza = capResidenza;
    }

    public String getViaFatturazione() {
        return viaFatturazione;
    }

    public void setViaFatturazione(String viaFatturazione) {
        this.viaFatturazione = viaFatturazione;
    }

    public String getNumFatturazione() {
        return numFatturazione;
    }

    public void setNumFatturazione(String numFatturazione) {
        this.numFatturazione = numFatturazione;
    }

    public String getCittaFatturazione() {
        return cittaFatturazione;
    }

    public void setCittaFatturazione(String cittaFatturazione) {
        this.cittaFatturazione = cittaFatturazione;
    }

    public String getCapFatturazione() {
        return capFatturazione;
    }

    public void setCapFatturazione(String capFatturazione) {
        this.capFatturazione = capFatturazione;
    }
}