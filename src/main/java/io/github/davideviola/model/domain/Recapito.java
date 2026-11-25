package io.github.davideviola.model.domain;

public class Recapito {

    private String utente;
    private TipoRecapito tipo;
    private String valore;
    private boolean preferito;

    public Recapito() {
    }

    public Recapito(String utente, TipoRecapito tipo, String valore, boolean preferito) {
        this.utente = utente;
        this.tipo = tipo;
        this.valore = valore;
        this.preferito = preferito;
    }

    public String getUtente() {
        return utente;
    }

    public void setUtente(String utente) {
        this.utente = utente;
    }

    public TipoRecapito getTipo() {
        return tipo;
    }

    public void setTipo(TipoRecapito tipo) {
        this.tipo = tipo;
    }

    public String getValore() {
        return valore;
    }

    public void setValore(String valore) {
        this.valore = valore;
    }

    public boolean isPreferito() {
        return preferito;
    }

    public void setPreferito(boolean preferito) {
        this.preferito = preferito;
    }
}