package io.github.davideviola.model.domain;

public enum TipoRecapito {
    NUMERO_DI_TELEFONO("numero di telefono"),
    EMAIL("email");

    private final String dbValue;

    TipoRecapito(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    public static TipoRecapito fromDbValue(String value) {
        for (TipoRecapito tipo : values()) {
            if (tipo.dbValue.equalsIgnoreCase(value)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo recapito non valido: " + value);
    }
}