package io.github.davideviola.model.domain;

public class CommentoPubblico {

    private int idCommento;
    private String testo;
    private String autore;
    private int annuncio;

    public CommentoPubblico() {
    }

    public CommentoPubblico(String testo, String autore, int annuncio) {
        this.testo = testo;
        this.autore = autore;
        this.annuncio = annuncio;
    }

    public CommentoPubblico(int idCommento, String testo, String autore, int annuncio) {
        this.idCommento = idCommento;
        this.testo = testo;
        this.autore = autore;
        this.annuncio = annuncio;
    }

    public int getIdCommento() {
        return idCommento;
    }

    public void setIdCommento(int idCommento) {
        this.idCommento = idCommento;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public int getAnnuncio() {
        return annuncio;
    }

    public void setAnnuncio(int annuncio) {
        this.annuncio = annuncio;
    }
}