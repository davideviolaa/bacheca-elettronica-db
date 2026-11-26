package io.github.davideviola.model.domain;

import java.util.ArrayList;
import java.util.List;

public class Annuncio {

    private int codiceAnnuncio;
    private String descrizione;
    private boolean venduto;
    private String autore;
    private String categoria;
    private List<CommentoPubblico> commenti = new ArrayList<>();

    public Annuncio() {
    }

    public Annuncio(String descrizione, String autore, String categoria) {
        this.descrizione = descrizione;
        this.venduto = false;
        this.autore = autore;
        this.categoria = categoria;
    }

    public Annuncio(int codiceAnnuncio, String descrizione, boolean venduto, String autore, String categoria) {
        this.codiceAnnuncio = codiceAnnuncio;
        this.descrizione = descrizione;
        this.venduto = venduto;
        this.autore = autore;
        this.categoria = categoria;
    }

    public int getCodiceAnnuncio() {
        return codiceAnnuncio;
    }

    public void setCodiceAnnuncio(int codiceAnnuncio) {
        this.codiceAnnuncio = codiceAnnuncio;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public boolean isVenduto() {
        return venduto;
    }

    public void setVenduto(boolean venduto) {
        this.venduto = venduto;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public List<CommentoPubblico> getCommenti() {
        return commenti;
    }

    public void setCommenti(List<CommentoPubblico> commenti) {
        this.commenti = (commenti != null) ? commenti : new ArrayList<>();
    }

    public void addCommento(CommentoPubblico commento) {
        if (commento != null) {
            this.commenti.add(commento);
        }
    }
}