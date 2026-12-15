package io.github.davideviola.model.dto;

import io.github.davideviola.model.domain.TipoRecapito;

public record NotificationTarget(String utente, TipoRecapito tipoRecapito, String valoreRecapito) {
}
