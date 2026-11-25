package io.github.davideviola.model.domain;

public class MessaggioPrivato {

    private int idMessaggio;
    private String testo;
    private String mittente;
    private String destinatario;
    private int annuncio;

    public MessaggioPrivato() {
    }

    public MessaggioPrivato(String testo, String mittente, String destinatario, int annuncio) {
        this.testo = testo;
        this.mittente = mittente;
        this.destinatario = destinatario;
        this.annuncio = annuncio;
    }

    public MessaggioPrivato(int idMessaggio, String testo, String mittente, String destinatario, int annuncio) {
        this.idMessaggio = idMessaggio;
        this.testo = testo;
        this.mittente = mittente;
        this.destinatario = destinatario;
        this.annuncio = annuncio;
    }

    public int getIdMessaggio() {
        return idMessaggio;
    }

    public void setIdMessaggio(int idMessaggio) {
        this.idMessaggio = idMessaggio;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }

    public String getMittente() {
        return mittente;
    }

    public void setMittente(String mittente) {
        this.mittente = mittente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public int getAnnuncio() {
        return annuncio;
    }

    public void setAnnuncio(int annuncio) {
        this.annuncio = annuncio;
    }
}