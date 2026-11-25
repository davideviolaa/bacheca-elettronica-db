package io.github.davideviola.model.domain;

public enum Ruolo {
    GESTORE(1, "gestore"),
    UTENTE(2, "utente");

    private final int code;
    private final String dbValue;

    Ruolo(int code, String dbValue) {
        this.code = code;
        this.dbValue = dbValue;
    }

    public int getCode() {
        return code;
    }

    public String getDbValue() {
        return dbValue;
    }

    public static Ruolo fromCode(int code) {
        for (Ruolo ruolo : values()) {
            if (ruolo.code == code) {
                return ruolo;
            }
        }
        return null;
    }
}