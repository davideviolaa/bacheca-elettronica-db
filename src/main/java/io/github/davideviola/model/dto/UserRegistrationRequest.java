package io.github.davideviola.model.dto;

import io.github.davideviola.model.domain.TipoRecapito;

import java.sql.Date;
import java.util.List;

public record UserRegistrationRequest(
        String username,
        String password,
        String nome,
        String cognome,
        Date dataNascita,
        String viaResidenza,
        String numResidenza,
        String cittaResidenza,
        String capResidenza,
        String viaFatturazione,
        String numFatturazione,
        String cittaFatturazione,
        String capFatturazione,
        TipoRecapito tipoRecapitoPreferito,
        String valoreRecapitoPreferito,
        List<RecapitoItem> recapitiAggiuntivi
) {
    public UserRegistrationRequest {
        recapitiAggiuntivi = (recapitiAggiuntivi == null) ? List.of() : List.copyOf(recapitiAggiuntivi);
    }
}